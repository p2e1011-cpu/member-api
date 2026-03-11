package com.example.memberapi.controller;

import com.example.memberapi.service.ProfileImageService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDateTime;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/members")
public class ProfileImageController {

    private final ProfileImageService profileImageService;

    @PostMapping("/{id}/profile-image")
    public ResponseEntity<String> uploadProfileImage(
            @PathVariable Long id,
            @RequestPart("file") MultipartFile file
    ) throws IOException {
        profileImageService.uploadProfileImage(id, file);
        return ResponseEntity.ok("프로필 이미지 업로드 완료");
    }

    @GetMapping("/{id}/profile-image")
    public ResponseEntity<ProfileImageUrlResponse> getProfileImage(@PathVariable Long id) {
        String presignedUrl = profileImageService.getProfileImagePresignedUrl(id);
        return ResponseEntity.ok(new ProfileImageUrlResponse(
                presignedUrl,
                LocalDateTime.now().plusDays(7)
        ));
    }

    public record ProfileImageUrlResponse(
            String presignedUrl,
            LocalDateTime expiresAt
    ) {
    }
}
