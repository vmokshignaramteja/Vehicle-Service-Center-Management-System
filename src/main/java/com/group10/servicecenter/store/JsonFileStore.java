package com.group10.servicecenter.store;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import jakarta.annotation.PostConstruct;
import java.io.IOException;
import java.nio.file.*;

@Component
public class JsonFileStore {
    private final ObjectMapper mapper;
    private final Path path;
    private DataStore data = new DataStore();

    public JsonFileStore(ObjectMapper mapper, @Value("${app.storage.file:data/store.json}") String file) {
        this.mapper = mapper.copy().enable(SerializationFeature.INDENT_OUTPUT);
        this.path = Paths.get(file);
    }
    @PostConstruct
    public synchronized void load() {
        try {
            Path parent = path.toAbsolutePath().getParent();
            if (parent != null) Files.createDirectories(parent);
            if (Files.exists(path) && Files.size(path) > 0) data = mapper.readValue(path.toFile(), DataStore.class);
            else save();
        } catch (IOException e) { throw new IllegalStateException("Unable to load data store: " + e.getMessage(), e); }
    }
    public synchronized DataStore get() { return data; }
    public synchronized void save() {
        try {
            Path temp = path.resolveSibling(path.getFileName() + ".tmp");
            mapper.writeValue(temp.toFile(), data);
            try { Files.move(temp, path, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE); }
            catch (AtomicMoveNotSupportedException ex) { Files.move(temp, path, StandardCopyOption.REPLACE_EXISTING); }
        } catch (IOException e) { throw new IllegalStateException("Unable to save data: " + e.getMessage(), e); }
    }
}
