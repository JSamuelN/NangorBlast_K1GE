/*
 * NIM  : 18225045
 * Nama : Tristan Anthony Wijaya
 */
package nangorblast.config;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import nangorblast.exception.InvalidMapException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class MapLoader {
    private static final Logger LOG = LoggerFactory.getLogger(MapLoader.class);
    private final MapValidator validator;

    public MapLoader() {
        this(new MapValidator());
    }

    public MapLoader(MapValidator validator) {
        this.validator = Objects.requireNonNull(validator);
    }

    public MapData load(Path path) throws InvalidMapException {
        Objects.requireNonNull(path);
        List<String> rows;
        try {
            rows = new ArrayList<>(Files.readAllLines(path, StandardCharsets.UTF_8));
        } catch (IOException | SecurityException error) {
            throw new InvalidMapException("Map tidak dapat dibaca: " + path, error);
        }

        if (!rows.isEmpty() && rows.get(0).startsWith("\uFEFF")) {
            rows.set(0, rows.get(0).substring(1));
        }

        MapData data = new MapData(rows);
        validator.validate(data);
        LOG.info("Map White Glacier dimuat dari {}", path);
        return data;
    }
}
