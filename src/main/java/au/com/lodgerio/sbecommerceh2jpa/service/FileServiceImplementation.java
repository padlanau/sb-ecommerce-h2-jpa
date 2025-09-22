package au.com.lodgerio.sbecommerceh2jpa.service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.UUID;

@Service
public class FileServiceImplementation implements FileService {

    @Override
    public String uploadImage(String path, MultipartFile file) throws IOException {

        // File names of current/original file.  getOriginalFilename() will give you the original file name and its path
        String originalFileName = file.getOriginalFilename();

        // generate a unique file name
        String randomId = UUID.randomUUID().toString();
        String fileName = randomId.concat(originalFileName.substring(originalFileName.lastIndexOf('.'))); // jojo.jpg --> 1234 --> 1234.jpg
        String filePath = path + File.separator + fileName;  // OR path + "/" + filePath; <--- for doing this, you will run some issues with different OS. So don't hardcode
                                                             // dont use FileSeparator as it will append "/" into the filename

        // Check if path exist and create
        File folder = new File(path);
        if (!folder.exists())
            folder.mkdir();

        // Upload to server
        Files.copy(file.getInputStream(), Paths.get(filePath));

        // returning file name
        return fileName;
    }
}
