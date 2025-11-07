package com.nickson2511.mamboleohotel.service;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import com.nickson2511.mamboleohotel.exception.OurException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Map;

/**
 * ☁️ CloudinaryService
 * --------------------------------------------------------------------
 * This service handles all Cloudinary image upload and deletion logic.

 */
@Service
public class CloudinaryService {

    // Cloudinary client instance
    private final Cloudinary cloudinary;

    /**
     * Constructor initializes the Cloudinary client using credentials
     * stored in application.properties.
     */
    public CloudinaryService(
            @Value("${cloudinary.cloud_name}") String cloudName,
            @Value("${cloudinary.api_key}") String apiKey,
            @Value("${cloudinary.api_secret}") String apiSecret
    ) {
        // Create Cloudinary client configuration
        this.cloudinary = new Cloudinary(ObjectUtils.asMap(
                "cloud_name", cloudName,
                "api_key", apiKey,
                "api_secret", apiSecret
        ));
    }

    // --------------------------------------------------------------------
    // 📤 Upload Image to Cloudinary
    // --------------------------------------------------------------------
    /**
     * Uploads an image file to Cloudinary and returns the uploaded file URL.
     *
     * @param photo MultipartFile uploaded from frontend (e.g., room image)
     * @return A public URL of the uploaded image
     */
    public String saveImageToCloudinary(MultipartFile photo) {
        try {
            // Get the original file name (can be used as reference)
            String originalFilename = photo.getOriginalFilename();

            // Upload the image bytes to Cloudinary
            Map uploadResult = cloudinary.uploader().upload(photo.getBytes(), ObjectUtils.emptyMap());

            // Extract the public URL from the upload result
            String imageUrl = uploadResult.get("secure_url").toString();

            return imageUrl;

        } catch (IOException e) {
            e.printStackTrace();
            // Custom exception just like your instructor's AWS service
            throw new OurException("Unable to upload image to Cloudinary: " + e.getMessage());
        }
    }

    // --------------------------------------------------------------------
    //  Delete Image from Cloudinary
    // --------------------------------------------------------------------
    /**
     * Deletes an image from Cloudinary using its public ID.
     *
     * @param publicId The Cloudinary public ID of the image to delete
     * @return true if the deletion was successful, otherwise false
     */
    public boolean deleteImageFromCloudinary(String publicId) {
        try {
            Map result = cloudinary.uploader().destroy(publicId, ObjectUtils.emptyMap());
            return "ok".equals(result.get("result"));
        } catch (IOException e) {
            e.printStackTrace();
            throw new OurException("Unable to delete image from Cloudinary: " + e.getMessage());
        }
    }
}
