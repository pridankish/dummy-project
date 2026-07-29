package dev.pridankish.studybuddyapigateway.service;

import dev.pridankish.grpc.interfaces.CreateGroupDto;
import dev.pridankish.grpc.interfaces.GroupServiceGrpc.GroupServiceBlockingStub;
import dev.pridankish.grpc.interfaces.ResponseGroupDto;
import dev.pridankish.grpc.interfaces.UniversityId;
import lombok.extern.slf4j.Slf4j;
import net.devh.boot.grpc.client.inject.GrpcClient;
import org.springframework.stereotype.Service;

import java.util.Iterator;
import java.util.List;

import static dev.pridankish.studybuddyapigateway.utils.Utils.convertIteratorToList;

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

    public List<ResponseGroupDto> getGroupsByUniversityId(Long universityId) {
        log.info("Getting groups by university id {}", universityId);

        Iterator<ResponseGroupDto> groupByUniversityId = groupServiceBlockingStub.getGroupsByUniversityId(
                UniversityId.newBuilder()
                        .setUniversityId(universityId)
                        .build());

        return convertIteratorToList(groupByUniversityId);
    }
}