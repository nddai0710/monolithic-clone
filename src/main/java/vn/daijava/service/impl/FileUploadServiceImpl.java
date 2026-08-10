package vn.daijava.service.impl;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import vn.daijava.service.FileUploadService;

import java.io.IOException;
import java.util.Map;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class FileUploadServiceImpl implements FileUploadService {
    private final Cloudinary cloudinary;


    @Override
    public String uploadFile(MultipartFile multipartFile) throws IOException {
        String fileName = UUID.randomUUID().toString() + "." + multipartFile.getOriginalFilename();

        Map<String, Object> params = ObjectUtils.asMap(
                "public_id", fileName,
                "folder", "monolithic_products"
        );

        Map uploadResult = cloudinary.uploader().upload(multipartFile.getBytes(), params);

        return uploadResult.get("secure_url").toString();
    }
}
