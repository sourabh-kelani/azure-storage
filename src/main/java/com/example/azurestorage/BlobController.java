package com.example.azurestorage;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/blobs")
public class BlobController {
    @Autowired
    private BlobService blobService;



    @PostMapping(
            value = "/{blobName}",
            consumes = MediaType.APPLICATION_OCTET_STREAM_VALUE
    )
    public ResponseEntity<String> uploadBlob(
            @PathVariable String blobName,
            @RequestBody byte[] data) {

        if (data.length == 0) {
            return ResponseEntity.badRequest().body("Empty body");
        }

        blobService.uploadBlob(blobName, data);
        return ResponseEntity.status(HttpStatus.CREATED).body("Blob uploaded successfully.");
    }

    @GetMapping("/{blobName}")
    public ResponseEntity<byte[]> downloadBlob(@PathVariable String blobName) {
        byte[] data = blobService.downloadBlob(blobName);
        return ResponseEntity.ok(data);
    }

    @GetMapping
    public ResponseEntity<List<String>> listBlobs() {
        List<String> blobs = blobService.listBlobs();
        return ResponseEntity.ok(blobs);
    }

    @DeleteMapping("/{blobName}")
    public ResponseEntity<String> deleteBlob(@PathVariable String blobName) {
        blobService.deleteBlob(blobName);
        return ResponseEntity.ok("Blob deleted successfully.");
    }
}
