package com.npep.mediaserver.service;

import com.npep.mediaserver.dao.repositories.CreatorRepository;
import com.npep.mediaserver.dao.repositories.VideoRepository;
import com.npep.mediaserver.dao.entities.CreatorEntity;
import com.npep.mediaserver.dao.entities.VideoEntity;
import com.npep.mediaserver.mapper.CreatorMapper;
import com.npep.mediaserver.mapper.VideoMapper;
import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;
import org.springframework.beans.factory.annotation.Autowired;
import org.xproce.lab.UploadVideoRequest;
import org.xproce.lab.Video;
import org.xproce.lab.VideoIdRequest;
import org.xproce.lab.VideoServiceGrpc;

@GrpcService
public class VideoService extends VideoServiceGrpc.VideoServiceImplBase {

    @Autowired
    private VideoRepository videoRepo;

    @Autowired
    private CreatorRepository creatorRepo;

    @Autowired
    private VideoMapper videoMapper;

    @Autowired
    private CreatorMapper creatorMapper;

    @Override
    public void uploadVideo(UploadVideoRequest request,
                            StreamObserver<Video> responseObserver) {

        VideoEntity saved = videoRepo.save(videoMapper.toEntity(request));
        CreatorEntity creator = creatorRepo.findById(saved.getCreatorId());

        Video videoProto = videoMapper.fromEntity(saved, creatorMapper.fromEntity(creator));

        responseObserver.onNext(videoProto);
        responseObserver.onCompleted();
    }

    @Override
    public void getVideo(VideoIdRequest request,
                         StreamObserver<Video> responseObserver) {

        VideoEntity video = videoRepo.findById(request.getId());
        CreatorEntity creator = creatorRepo.findById(video.getCreatorId());

        responseObserver.onNext(
                videoMapper.fromEntity(video, creatorMapper.fromEntity(creator))
        );
        responseObserver.onCompleted();
    }
}
