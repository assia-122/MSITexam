package com.npep.mediaserver.dao.repositories;


import com.npep.mediaserver.dao.entities.CreatorEntity;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Map;

@Repository
public class CreatorRepository {

    private Map<String, CreatorEntity> creators = new HashMap<>();

    public CreatorEntity save(CreatorEntity creator) {
        creators.put(creator.getId(), creator);
        return creator;
    }

    public CreatorEntity findById(String id) {
        return creators.get(id);
    }
}