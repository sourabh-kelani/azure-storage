package com.example.azurestorage;

import com.azure.storage.blob.BlobContainerClient;
import com.azure.storage.blob.BlobContainerClientBuilder;
import com.azure.storage.blob.BlobClient;
import com.azure.storage.blob.models.BlobItem;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
@Service
public class BlobService {
    private final BlobContainerClient blobContainerClient;
    public BlobService(@Value("${azure.storage.connection-string}") String connectionString,
                       @Value("${azure.storage.blob-container-name}") String containerName) {
        this.blobContainerClient = new BlobContainerClientBuilder()
                .connectionString(connectionString)
                .containerName(containerName)
                .buildClient();
    }
    // Create or Update Blob
    public void uploadBlob(String blobName, byte[] data) {
        InputStream dataStream = new ByteArrayInputStream(data);
        blobContainerClient.getBlobClient(blobName).upload(dataStream, data.length, true);
    }
    // Read Blob
    public byte[] downloadBlob(String blobName) {
        return blobContainerClient.getBlobClient(blobName).downloadContent().toBytes();
    }
    // List Blobs
    public List<String> listBlobs() {
        List<String> blobNames = new ArrayList<>();
        for (BlobItem blobItem : blobContainerClient.listBlobs()) {
            blobNames.add(blobItem.getName());
        }
        return blobNames;
    }
    // Delete Blob
    public void deleteBlob(String blobName) {
        blobContainerClient.getBlobClient(blobName).delete();
    }
}
