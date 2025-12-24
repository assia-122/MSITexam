package com.npep.mediaclient.service;

import com.npep.mediaclient.dto.VideoDto;
import com.npep.mediaclient.mapper.VideoMapper;
import net.devh.boot.grpc.client.inject.GrpcClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.xproce.lab.UploadVideoRequest;
import org.xproce.lab.Video;
import org.xproce.lab.VideoIdRequest;
import org.xproce.lab.VideoServiceGrpc;
@Service
public class VideoServiceClient {

    @GrpcClient("mediaserver")
    private VideoServiceGrpc.VideoServiceBlockingStub videoStub;

    @Autowired
    private VideoMapper mapper;

    public VideoDto uploadVideo(UploadVideoRequest request) {
        return mapper.fromProto(videoStub.uploadVideo(request));
    }

    public VideoDto getVideo(String id) {
        VideoIdRequest req = VideoIdRequest.newBuilder().setId(id).build();
        return mapper.fromProto(videoStub.getVideo(req));
    }
}
