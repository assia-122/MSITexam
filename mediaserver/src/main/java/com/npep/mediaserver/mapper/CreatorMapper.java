package com.npep.mediaserver.mapper;

import com.npep.mediaserver.dao.entities.CreatorEntity;
import org.springframework.stereotype.Component;
import org.xproce.lab.Creator;

@Component
public class CreatorMapper {

    public Creator fromEntity(CreatorEntity entity) {
        return Creator.newBuilder()
                .setId(entity.getId())
                .setName(entity.getName())
                .setEmail(entity.getEmail())
                .build();
    }

    public CreatorEntity toEntity(Creator proto) {
        return new CreatorEntity(
                proto.getId(),
                proto.getName(),
                proto.getEmail()
        );
    }
}

