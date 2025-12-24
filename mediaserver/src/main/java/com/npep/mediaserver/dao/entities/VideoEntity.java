package com.npep.mediaserver.dao.entities;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class VideoEntity {
    private String id;
    private String title;
    private String description;
    private String url;
    private int durationSeconds;
    private String creatorId;

}
