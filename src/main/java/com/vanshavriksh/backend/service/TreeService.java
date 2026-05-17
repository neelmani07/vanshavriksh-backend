package com.vanshavriksh.backend.service;

import com.vanshavriksh.backend.dto.TreeNodeDto;

public interface TreeService {
    TreeNodeDto getTreeByRoot(Long rootId, Integer depth);
    java.util.List<TreeNodeDto> getChildren(Long parentId, Integer depth);
}
