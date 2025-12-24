package com.npep.mediaclient.mapper;

import com.npep.mediaclient.dto.CreatorDto;
import org.springframework.stereotype.Component;
import org.xproce.lab.Creator;

@Component
public class CreatorMapper {
    public CreatorDto fromProto(Creator creator) {
        CreatorDto dto = new CreatorDto();
        dto.setId(creator.getId());
        dto.setName(creator.getName());
        dto.setEmail(creator.getEmail());
        return dto;
    }
}

