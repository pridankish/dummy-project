package dev.pridankish.universityservicemock.service;

import dev.pridankish.grpc.interfaces.UniversityId;
import dev.pridankish.universityservicemock.dto.CreateGroupDto;
import dev.pridankish.universityservicemock.dto.ResponseGroupDto;
import dev.pridankish.universityservicemock.mapper.GroupMapper;
import dev.pridankish.universityservicemock.repository.GroupRepository;
import dev.pridankish.universityservicemock.repository.UniversityRepository;
import io.grpc.stub.StreamObserver;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.devh.boot.grpc.server.service.GrpcService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
@GrpcService
@RequiredArgsConstructor
public class GroupService extends dev.pridankish.grpc.interfaces.GroupServiceGrpc.GroupServiceImplBase {

    private final GroupRepository groupRepository;
    private final UniversityRepository universityRepository;
    private final GroupMapper groupMapper;

    @Transactional
    public ResponseGroupDto createGroup1(CreateGroupDto createGroupDto) {
        var university = universityRepository.findById(createGroupDto.universityId())
                .orElseThrow(
                        () -> new EntityNotFoundException("University not found with id: " + createGroupDto.universityId())
                );
        var group = groupMapper.toEntity(createGroupDto);
        group.setUniversity(university);
        university.addGroup(group);

        var savedGroup = groupRepository.save(group);

        return groupMapper.toDto(savedGroup);
    }

    @Transactional(readOnly = true)
    public List<ResponseGroupDto> getGroupsByUniversityId(Long universityId) {
        return groupRepository.getGroupsByUniversityId(universityId)
                .stream().map(groupMapper::toDto)
                .toList();
    }

    @Override
    @Transactional
    public void createGroup(dev.pridankish.grpc.interfaces.CreateGroupDto createGroupDto,
                            StreamObserver<dev.pridankish.grpc.interfaces.ResponseGroupDto> responseObserver) {

        log.info("[gRPC] Handling request to create group {}", createGroupDto);

        var university = universityRepository.findById(createGroupDto.getUniversityId())
                .orElseThrow(
                        () -> new EntityNotFoundException("University not found with id: " + createGroupDto.getUniversityId())
                );
        var group = groupMapper.fromGrpcProtoToEntity(createGroupDto);
        group.setUniversity(university);
        university.addGroup(group);

        var savedGroup = groupRepository.save(group);

        var responseGroupDto = groupMapper.fromEntityToGrpcProto(savedGroup);

        responseObserver.onNext(responseGroupDto);
        responseObserver.onCompleted();
    }

    @Override
    @Transactional(readOnly = true)
    public void getGroupsByUniversityId(UniversityId universityId,
                                        StreamObserver<dev.pridankish.grpc.interfaces.ResponseGroupDto> responseObserver) {

        log.info("[gRPC] Handling request to get groups by universityId {}", universityId);

        groupRepository.getGroupsByUniversityId(universityId.getUniversityId()).stream()
                .map(groupMapper::fromEntityToGrpcProto)
                .forEach(responseObserver::onNext);

        responseObserver.onCompleted();
    }
}
