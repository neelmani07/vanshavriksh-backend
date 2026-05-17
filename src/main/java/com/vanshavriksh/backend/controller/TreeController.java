package com.vanshavriksh.backend.controller;

import com.vanshavriksh.backend.dto.TreeNodeDto;
import com.vanshavriksh.backend.service.TreeService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/tree")
@RequiredArgsConstructor
public class TreeController {

    private final TreeService treeService;

    @GetMapping("/root/{id}")
    public TreeNodeDto getTreeByRoot(@PathVariable Long id, @RequestParam(required = false) Integer depth) {
        return treeService.getTreeByRoot(id, depth);
    }

    @GetMapping("/children/{parentId}")
    public List<TreeNodeDto> getChildren(@PathVariable Long parentId, @RequestParam(defaultValue = "1") Integer depth) {
        return treeService.getChildren(parentId, depth);
    }
}
