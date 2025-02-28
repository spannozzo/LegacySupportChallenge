package com.fime.solid;

/**
 * This class processes a file by reading, transforming, and saving its content.
 * 
 * ❌ Currently the desing is not following SOLID principles.
 * ✅ Consider applying design principles to improve maintainability and flexibility.
 */
public class FileProcessor {

    /**
     * Processes the file from input to storage.
     * TODO: How can we reduce coupling between different steps?
     */
    public void processFile(String filePath) {
        String content = readFile(filePath);
        String processedData = processData(content);
        saveToDatabase(processedData);
    }

    /**
     * Reads file content.
     * TODO: Can this be abstracted for different file sources?
     */
    private String readFile(String filePath) {
        return "File content"; // Simulating file read operation
    }

    /**
     * Processes the content of the file.
     * TODO: How can we allow different types of data transformations?
     */
    private String processData(String content) {
        return content.toUpperCase(); // Simulating transformation logic
    }

    /**
     * Saves the processed data to the database.
     * TODO: What if we want to save to a different storage type?
     */
    private void saveToDatabase(String data) {
        System.out.println("Saving: " + data);
    }
}
