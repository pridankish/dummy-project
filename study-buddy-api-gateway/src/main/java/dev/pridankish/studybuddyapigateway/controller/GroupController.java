package dev.pridankish.studybuddyapigateway.controller;

import dev.pridankish.studybuddyapigateway.mapper.GroupMapper;
import dev.pridankish.studybuddyapigateway.service.GroupService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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

        return ResponseEntity.ok(groupMapper.toSwag(responseGroup));
    }
}
