package com.npep.mediaclient.controller;

import com.npep.mediaclient.dto.VideoDto;
import com.npep.mediaclient.service.VideoServiceClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.xproce.lab.Creator;
import org.xproce.lab.UploadVideoRequest;


@RestController
@RequestMapping("/api/videos")
public class VideoController {

    @Autowired
    private VideoServiceClient service;

    @PostMapping("/upload")
    public VideoDto upload() {

        Creator creator = Creator.newBuilder()
                .setId("1")
                .setName("Assia")
                .setEmail("assia@gmail.com")
                .build();

        UploadVideoRequest request = UploadVideoRequest.newBuilder()
                .setTitle("My Video")
                .setDescription("Description")
                .setUrl("https://example.com")
                .setDurationSeconds(90)
                .setCreator(creator)
                .build();

        return service.uploadVideo(request);
    }

    @GetMapping("/{id}")
    public VideoDto getVideo(@PathVariable String id) {
        return service.getVideo(id);
    }
}
