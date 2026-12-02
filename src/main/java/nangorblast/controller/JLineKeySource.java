/*
 * NIM  : 18225097
 * Nama : Fayza Kamilia
 */
package nangorblast.controller;

import java.io.IOException;
import org.jline.terminal.Terminal;
import org.jline.utils.NonBlockingReader;

/** {@link InputHandler.KeySource} berbasis JLine; terminal harus sudah dalam raw mode. */
public class JLineKeySource implements InputHandler.KeySource {
    private final NonBlockingReader reader;

    public JLineKeySource(Terminal terminal) {
        this.reader = terminal.reader();
    }

    @Override
    public int read(long timeoutMs) throws IOException {
        int ch = reader.read(timeoutMs);
        if (ch == NonBlockingReader.READ_EXPIRED) {
            return InputHandler.TIMEOUT;
        }
        return ch == NonBlockingReader.EOF ? InputHandler.EOF : ch;
    }

    @Override
    public void close() throws IOException {
        reader.close();
    }
}
