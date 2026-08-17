package com.stringexception;


import java.io.File;

public class SubfolderCount {
    public static void main(String[] args) {
        String folderPath = "D:\\"; // Change this path

        File folder = new File(folderPath);

        if (folder.exists() && folder.isDirectory()) {
            File[] subFiles = folder.listFiles(File::isDirectory); // Filter only directories
            if (subFiles != null) {
                System.out.println("Number of subfolders: " + subFiles.length);
            } else {
                System.out.println("No subfolders found.");
            }
        } else {
            System.out.println("Invalid folder path or not a directory.");
        }
    }
}


