package com.tshirtsearchhibernate.watcher;

import com.tshirtsearchhibernate.loader.CSVLoader;

import java.io.File;
import java.nio.file.Paths;
import java.util.HashSet;
import java.util.Set;

public class FileWatcher implements Runnable {

    private final String dir;
    private final CSVLoader loader = new CSVLoader();
    private final Set<String> loaded = new HashSet<>();

    public FileWatcher(String dir) {
        this.dir = dir;
    }

    @Override
    public void run() {
        try {
            File folder = Paths.get(dir).toFile();
            if (!folder.exists()) return;
            File[] files = folder.listFiles((d, n) -> n.toLowerCase().endsWith(".csv"));
            if (files == null) return;
            for (File f : files) {
                if (!loaded.contains(f.getName())) {
                    try {
                        loader.load(f);
                        loaded.add(f.getName());
                        System.out.println("Loaded " + f.getName());
                    } catch (Exception e) {
                        System.err.println("Failed to load " + f.getName() + ": " + e.getMessage());
                    }
                }
            }
        } catch (Exception e) {
            System.err.println("FileWatcher exception: " + e.getMessage());
        }
    }
}