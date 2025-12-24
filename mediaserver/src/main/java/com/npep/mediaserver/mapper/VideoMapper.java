package com.npep.mediaserver.mapper;

import com.npep.mediaserver.dao.entities.VideoEntity;
import org.springframework.stereotype.Component;
import org.xproce.lab.Creator;
import org.xproce.lab.UploadVideoRequest;
import org.xproce.lab.Video;

import java.util.UUID;

@Component
public class VideoMapper {

    public Video fromEntity(VideoEntity entity, Creator creator) {
        return Video.newBuilder()
                .setId(entity.getId())
                .setTitle(entity.getTitle())
                .setDescription(entity.getDescription())
                .setUrl(entity.getUrl())
                .setDurationSeconds(entity.getDurationSeconds())
                .setCreator(creator)
                .build();
    }

    public VideoEntity toEntity(UploadVideoRequest req) {
        return new VideoEntity(
                UUID.randomUUID().toString(),
                req.getTitle(),
                req.getDescription(),
                req.getUrl(),
                req.getDurationSeconds(),
                req.getCreator().getId()
        );
    }
}


