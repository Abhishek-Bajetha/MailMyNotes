package com.mailmynotes.service;

import org.springframework.web.multipart.MultipartFile;
import java.util.List;

public interface EmailService {
    void sendEmail(String to, String notes, String url, List<MultipartFile> files) throws Exception;
}
