package com.fime.solid;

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
