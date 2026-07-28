package dev.pridankish.studybuddyapigateway.service;

import dev.pridankish.grpc.interfaces.CreateGroupDto;
import dev.pridankish.grpc.interfaces.GroupServiceGrpc.GroupServiceBlockingStub;
import dev.pridankish.grpc.interfaces.ResponseGroupDto;
import lombok.extern.slf4j.Slf4j;
import net.devh.boot.grpc.client.inject.GrpcClient;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class GroupService {

    @GrpcClient("myGrpcService")
    private GroupServiceBlockingStub groupServiceBlockingStub;

    public ResponseGroupDto createGroup(CreateGroupDto grpcProto) {

        log.info("Creating request to university service {}", grpcProto);

        ResponseGroupDto group = groupServiceBlockingStub.createGroup(grpcProto);
        return group;
    }
}
