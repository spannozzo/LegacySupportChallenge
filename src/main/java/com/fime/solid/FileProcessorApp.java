package com.fime.solid;

// Interfaces to enforce clean architecture
interface FileReader {
    String readFile(String filePath);
}

interface DataProcessor {
    String processData(String content);
}

interface DataStorage {
    void saveData(String data);
}

// Concrete implementation for reading files
class LocalFileReader implements FileReader {
    @Override
    public String readFile(String filePath) {
        // Simulating file reading
        return "File content from " + filePath;
    }
}

// Different ways to process data
class UppercaseProcessor implements DataProcessor {
    @Override
    public String processData(String content) {
        return content.toUpperCase();
    }
}

class ReverseTextProcessor implements DataProcessor {
    @Override
    public String processData(String content) {
        return new StringBuilder(content).reverse().toString();
    }
}

// Concrete implementation for saving data
class DatabaseStorage implements DataStorage {
    @Override
    public void saveData(String data) {
        System.out.println("Saving to database: " + data);
    }
}

class CloudStorage implements DataStorage {
    @Override
    public void saveData(String data) {
        System.out.println("Saving to cloud storage: " + data);
    }
}

// High-level class that depends on abstractions (DIP applied)
class FileProcessor {
    private final FileReader fileReader;
    private final DataProcessor dataProcessor;
    private final DataStorage dataStorage;

    public FileProcessor(FileReader fileReader, DataProcessor dataProcessor, DataStorage dataStorage) {
        this.fileReader = fileReader;
        this.dataProcessor = dataProcessor;
        this.dataStorage = dataStorage;
    }

    public void processFile(String filePath) {
        String content = fileReader.readFile(filePath);
        String processedData = dataProcessor.processData(content);
        dataStorage.saveData(processedData);
    }
}

// Main method to demonstrate the implementation
public class FileProcessorApp {
    public static void main(String[] args) {
        // Configurable components
        FileReader reader = new LocalFileReader();
        DataProcessor processor = new UppercaseProcessor(); // Can swap with ReverseTextProcessor
        DataStorage storage = new DatabaseStorage(); // Can swap with CloudStorage

        FileProcessor fileProcessor = new FileProcessor(reader, processor, storage);
        fileProcessor.processFile("example.txt");
    }
}
