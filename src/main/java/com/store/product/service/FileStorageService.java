package com.store.product.service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@Service
public class FileStorageService {
    
    private final Path root =
            Paths.get("uploads");
    
    public String upload(
            MultipartFile file) {
        
        try {
            
            Files.createDirectories(root);
            
            String filename =
                    UUID.randomUUID()
                            + "_"
                            + file.getOriginalFilename();
            
            Files.copy(
                    file.getInputStream(),
                    root.resolve(filename));
            
            return "/uploads/" + filename;
            
        } catch (Exception ex) {
            throw new RuntimeException(ex);
        }
    }
}
