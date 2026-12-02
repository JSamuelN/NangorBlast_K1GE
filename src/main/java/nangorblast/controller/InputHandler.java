/*
 * NIM  : 18225097
 * Nama : Fayza Kamilia
 */
package nangorblast.controller;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.Objects;
import java.util.function.Consumer;
import nangorblast.core.GameAction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Membaca input keyboard real-time pada thread terpisah (F09.3 User Input) dan
 * mengirim aksi hasil terjemahan {@link PlayerController} ke penerima (GameEngine).
 *
 * <p>Sumber tombol dipisahkan lewat {@link KeySource} agar bisa diuji tanpa terminal;
 * implementasi JLine ada di {@link JLineKeySource}.
 */
public class InputHandler implements AutoCloseable {
    private static final Logger LOG = LoggerFactory.getLogger(InputHandler.class);
    private static final int ESC = 27;

    /** Sumber karakter mentah. */
    public interface KeySource extends AutoCloseable {
        /** @return karakter berikutnya, -1 jika tidak ada input dalam {@code timeoutMs}, -2 jika sumber berakhir. */
        int read(long timeoutMs) throws IOException;

        @Override
        void close() throws IOException;
    }

    static final int TIMEOUT = -1;
    static final int EOF = -2;
    private static final long POLL_MS = 100;

    private final KeySource source;
    private final PlayerController controller;
    private final Consumer<GameAction> sink;
    private volatile boolean running;
    private Thread thread;

    public InputHandler(KeySource source, PlayerController controller, Consumer<GameAction> sink) {
        this.source = Objects.requireNonNull(source);
        this.controller = Objects.requireNonNull(controller);
        this.sink = Objects.requireNonNull(sink);
    }

    /** Memulai pembacaan input di thread daemon. */
    public synchronized void start() {
        if (running) {
            return;
        }
        running = true;
        thread = new Thread(this::loop, "input-handler");
        thread.setDaemon(true);
        thread.start();
    }

    private void loop() {
        try {
            while (running) {
                int key = source.read(POLL_MS);
                if (key == EOF) {
                    break;
                }
                if (key != TIMEOUT) {
                    handle(key);
                }
            }
        } catch (IOException error) {
            LOG.error("Gagal membaca input", error);
        } finally {
            running = false;
        }
    }

    /** Memproses satu karakter; panah (ESC [ A-D) dipetakan ke WASD. */
    void handle(int key) throws IOException {
        int effective = key == ESC ? decodeArrow() : key;
        controller.toAction(effective).ifPresent(sink);
    }

    private int decodeArrow() throws IOException {
        if (source.read(POLL_MS) != '[') {
            return ESC;
        }
        return switch (source.read(POLL_MS)) {
            case 'A' -> 'w';
            case 'B' -> 's';
            case 'C' -> 'd';
            case 'D' -> 'a';
            default -> ESC;
        };
    }

    public boolean isRunning() {
        return running;
    }

    @Override
    public synchronized void close() {
        running = false;
        if (thread != null) {
            thread.interrupt();
        }
        try {
            source.close();
        } catch (IOException error) {
            throw new UncheckedIOException(error);
        }
    }
}
