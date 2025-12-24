package com.npep.mediaclient.mapper;

import com.npep.mediaclient.dto.VideoDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.xproce.lab.Video;

@Component
public class VideoMapper {

    @Autowired
    private CreatorMapper creatorMapper;

    public VideoDto fromProto(Video video) {
        VideoDto dto = new VideoDto();
        dto.setId(video.getId());
        dto.setTitle(video.getTitle());
        dto.setDescription(video.getDescription());
        dto.setUrl(video.getUrl());
        dto.setDurationSeconds(video.getDurationSeconds());
        dto.setCreator(creatorMapper.fromProto(video.getCreator()));
        return dto;
    }
}

