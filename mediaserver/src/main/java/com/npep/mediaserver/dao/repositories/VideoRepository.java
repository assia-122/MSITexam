package com.npep.mediaserver.dao.repositories;

import com.npep.mediaserver.dao.entities.VideoEntity;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Repository
public class VideoRepository {
    private Map<String, VideoEntity> videos = new HashMap<>();

    public VideoEntity save(VideoEntity video) {
        videos.put(video.getId(), video);
        return video;
    }

    public VideoEntity findById(String id) {
        return videos.get(id);
    }

    public List<VideoEntity> findByCreatorId(String creatorId) {
        return videos.values().stream()
                .filter(v -> v.getCreatorId().equals(creatorId))
                .collect(Collectors.toList());
    }
}
