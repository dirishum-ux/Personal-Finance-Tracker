package com.pft.repository;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;

public class JsonStorage {

    private static final Gson gson = new GsonBuilder()
            .setPrettyPrinting()
            .registerTypeAdapter(LocalDate.class,
                    new TypeAdapter<LocalDate>() {

                        @Override
                        public void write(JsonWriter out, LocalDate date)
                                throws IOException {

                            if (date == null) {
                                out.nullValue();
                                return;
                            }

                            out.value(date.toString());
                        }

                        @Override
                        public LocalDate read(JsonReader in)
                                throws IOException {

                            if (in.peek() == JsonToken.NULL) {
                                in.nextNull();
                                return null;
                            }

                            return LocalDate.parse(in.nextString());
                        }
                    })
            .create();

    /**
     * Reads data from a JSON file.
     */
    public static <T> T read(String filePath, Type type, T defaultValue) {

        try {
            Path path = Path.of(filePath);

            if (!Files.exists(path) || Files.size(path) == 0) {
                return defaultValue;
            }

            try (Reader reader = Files.newBufferedReader(path)) {

                T result = gson.fromJson(reader, type);

                return result == null ? defaultValue : result;
            }

        } catch (IOException e) {
            throw new RuntimeException(
                    "Error reading JSON file: " + filePath, e);
        }
    }

    /**
     * Writes data to a JSON file.
     */
    public static void write(String filePath, Object data) {

        try {
            Path path = Path.of(filePath);

            if (path.getParent() != null) {
                Files.createDirectories(path.getParent());
            }

            try (Writer writer = Files.newBufferedWriter(path)) {
                gson.toJson(data, writer);
            }

        } catch (IOException e) {
            throw new RuntimeException(
                    "Error writing JSON file: " + filePath, e);
        }
    }
}