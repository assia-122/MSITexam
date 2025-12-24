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
import org.xproce.lab.Creator;
import org.xproce.lab.CreatorIdRequest;
import org.xproce.lab.CreatorServiceGrpc;
import org.xproce.lab.VideoStream;

import java.util.List;

@GrpcService
public class CreatorService extends CreatorServiceGrpc.CreatorServiceImplBase {

    @Autowired
    private CreatorRepository creatorRepo;

    @Autowired
    private VideoRepository videoRepo;

    @Autowired
    private CreatorMapper creatorMapper;

    @Autowired
    private VideoMapper videoMapper;

    @Override
    public void getCreator(CreatorIdRequest request,
                           StreamObserver<Creator> responseObserver) {

        CreatorEntity entity = creatorRepo.findById(request.getId());

        responseObserver.onNext(creatorMapper.fromEntity(entity));
        responseObserver.onCompleted();
    }

    @Override
    public void getCreatorVideos(CreatorIdRequest request,
                                 StreamObserver<VideoStream> responseObserver) {

        List<VideoEntity> videos = videoRepo.findByCreatorId(request.getId());
        CreatorEntity creator = creatorRepo.findById(request.getId());

        VideoStream.Builder builder = VideoStream.newBuilder();

        for (VideoEntity v : videos) {
            builder.addVideos(
                    videoMapper.fromEntity(v, creatorMapper.fromEntity(creator))
            );
        }

        responseObserver.onNext(builder.build());
        responseObserver.onCompleted();
    }
}
