package com.example.file.payload;

public class FileResponse {
    private String fileName;
    private String message;

    public FileResponse() {
    }

    public FileResponse(String fileName, String message) {
        this.fileName = fileName;
        this.message = message;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    @Override
    public String toString() {
        return "FileResponse{" +
                "fileNamel='" + fileName + '\'' +
                ", message='" + message + '\'' +
                '}';
    }
}
