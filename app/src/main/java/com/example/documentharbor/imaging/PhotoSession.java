package com.example.documentharbor.imaging;

import com.example.documentharbor.enums.ProcessingMethod;
import com.example.documentharbor.interfaces.EndSignalCallback;
import com.example.documentharbor.interfaces.ImageUploadCallback;
import com.example.documentharbor.servercommunication.ServerCommunication;

import java.util.UUID;

public class PhotoSession {
    private final String sessionName;
    private final String unique_id;
    private int nextPhotoIndex;
    private final String folderPath;
    private ProcessingMethod processingMethod;
    private final ServerCommunication serverCommunication;

    public PhotoSession(String sessionName, String folderPath, ServerCommunication serverCommunication) {
        this.sessionName = sessionName;
        this.unique_id = UUID.randomUUID().toString().replace("-", "");
        this.nextPhotoIndex = 1;
        this.folderPath = folderPath;
        this.processingMethod = ProcessingMethod.LEAVE_AS_IMAGES; // Default method
        this.serverCommunication = serverCommunication;
    }

    public String getSessionName() {
        return sessionName;
    }
    public int numberOfPhotos() {
        return nextPhotoIndex - 1;
    }

    public String getFolderPath() {
        return folderPath;
    }

    public void setProcessingMethod(ProcessingMethod method) {
        this.processingMethod = method;
    }

    public ProcessingMethod getProcessingMethod() {
        return this.processingMethod;
    }

    public void addPhotoToSession(byte[] photoData, ImageUploadCallback callback) {
        String photoName = folderPath + "/" + sessionName + "_" + Integer.toString(nextPhotoIndex) + ".jpg";
        serverCommunication.uploadFile(photoName, this.unique_id, photoData, callback);
    }

    public void incrementPhotoIndex() {
        nextPhotoIndex++;
    }

    public void endSession(EndSignalCallback callback) {
        String identifier = folderPath + "/" + sessionName;
        serverCommunication.sendEndSignal(identifier, this.unique_id, processingMethod, callback);
    }

}
