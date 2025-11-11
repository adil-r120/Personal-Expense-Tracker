package com.expenseTracker.backend.fileExporters;


import com.expenseTracker.backend.data.User;

public class PDFExporter extends FileExporter {
    public PDFExporter(String filePath, User user) {
        super(filePath, user);
    }

    @Override
    public void exportFile() {
        // PDF export functionality requires iText PDF libraries which are not included in this project
        // To enable PDF export, please add the required iText dependencies to the lib/other directory
        throw new RuntimeException("PDF export functionality is not available. " +
            "Required iText PDF libraries are missing from the project. " +
            "Please add iText dependencies to enable PDF export.");
    }
    
    // Note: All the PDF-specific methods have been removed since the required libraries are not available
    // The functionality can be restored by adding the iText PDF libraries to the project
}