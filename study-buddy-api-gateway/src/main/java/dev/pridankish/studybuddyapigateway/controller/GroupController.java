package dev.pridankish.studybuddyapigateway.controller;

import dev.pridankish.studybuddyapigateway.controller.dto.CreateGroupDto;
import dev.pridankish.studybuddyapigateway.controller.dto.ResponseGroupDto;
import dev.pridankish.studybuddyapigateway.mapper.GroupMapper;
import dev.pridankish.studybuddyapigateway.service.GroupService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/groups")
@RequiredArgsConstructor
public class GroupController {

    private final GroupService groupService;
    private final GroupMapper groupMapper;

    @PostMapping
    public ResponseEntity<ResponseGroupDto> createGroup(
            @Valid @RequestBody CreateGroupDto request) {

        log.info("Received request to create group {}", request);

        dev.pridankish.grpc.interfaces.ResponseGroupDto responseGroup =
                groupService.createGroup(groupMapper.toGrpcProto(request));

        ResponseGroupDto response = groupMapper.toSwag(responseGroup);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{universityId}")
    public ResponseEntity<List<ResponseGroupDto>> getGroupsByUniversityId(
            @PathVariable Long universityId
    ) {
        log.info("Received request to get groups by universityId {}", universityId);

        List<dev.pridankish.grpc.interfaces.ResponseGroupDto> groupsByUniversityId =
                groupService.getGroupsByUniversityId(universityId);

        List<ResponseGroupDto> response = groupsByUniversityId.stream()
                .map(groupMapper::toSwag)
                .toList();

        return ResponseEntity.ok(response);
    }
}
