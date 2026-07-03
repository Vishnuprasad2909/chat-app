package com.chatapp.controller;

import com.chatapp.model.Group;
import com.chatapp.model.User;
import com.chatapp.repository.GroupRepository;
import com.chatapp.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/groups")
public class GroupController {

    private final GroupRepository groupRepository;
    private final UserRepository userRepository;

    public GroupController(GroupRepository groupRepository, UserRepository userRepository) {
        this.groupRepository = groupRepository;
        this.userRepository = userRepository;
    }

    @PostMapping
    public ResponseEntity<Group> createGroup(@RequestBody Map<String, Object> body) {
        String name = (String) body.get("name");
        Long createdById = Long.valueOf(body.get("createdBy").toString());
        List<Long> memberIds = ((List<?>) body.get("members"))
                .stream().map(id -> Long.valueOf(id.toString())).collect(Collectors.toList());

        User creator = userRepository.findById(createdById).orElseThrow();
        Set<User> members = memberIds.stream()
                .map(id -> userRepository.findById(id).orElseThrow())
                .collect(Collectors.toSet());
        members.add(creator);

        Group group = Group.builder().name(name).createdBy(creator).members(members).build();
        return ResponseEntity.ok(groupRepository.save(group));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Group>> getUserGroups(@PathVariable Long userId) {
        return ResponseEntity.ok(groupRepository.findGroupsByUserId(userId));
    }
}
