package au.com.lodgerio.sbecommerceh2jpa.service;

import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

public interface FileService {

    String uploadImage(String path, MultipartFile file) throws IOException;
}
