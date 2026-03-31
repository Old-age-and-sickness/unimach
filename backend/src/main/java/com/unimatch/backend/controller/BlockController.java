package com.unimatch.backend.controller;

import com.unimatch.backend.domain.Block;
import com.unimatch.backend.dto.BlockRequest;
import com.unimatch.backend.dto.BlockResponse;
import com.unimatch.backend.exception.UnauthorizedException;
import com.unimatch.backend.service.BlockService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/blocks")
public class BlockController {

    private final BlockService blockService;

    public BlockController(BlockService blockService) {
        this.blockService = blockService;
    }

    @PostMapping("/me")
    public BlockResponse blockUser(@RequestBody BlockRequest request,
                                   HttpServletRequest httpServletRequest) {
        Object userIdObj = httpServletRequest.getAttribute("userId");

        if (userIdObj == null) {
            throw new UnauthorizedException("로그인이 필요합니다.");
        }

        Long userId = (Long) userIdObj;
        return blockService.blockUser(userId, request.getBlockedUserId());
    }

    @GetMapping("/me")
    public List<Block> getMyBlocks(HttpServletRequest httpServletRequest) {
        Object userIdObj = httpServletRequest.getAttribute("userId");

        if (userIdObj == null) {
            throw new UnauthorizedException("로그인이 필요합니다.");
        }

        Long userId = (Long) userIdObj;
        return blockService.getMyBlocks(userId);
    }
}