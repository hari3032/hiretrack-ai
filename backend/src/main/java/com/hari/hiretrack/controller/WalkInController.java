package com.hari.hiretrack.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.hari.hiretrack.dto.DashboardDto;
import com.hari.hiretrack.dto.WalkInDto;
import com.hari.hiretrack.service.WalkInService;
import java.util.List;

@RestController
@RequestMapping("/api/walkins")
public class WalkInController {
    private final WalkInService drives;
    public WalkInController(WalkInService drives) { this.drives = drives; }

    @GetMapping
    public DashboardDto.PageResponse<WalkInDto.WalkInResponse> list(
            @RequestParam(required = false) String city,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        return drives.list(city, page, size);
    }

    @GetMapping("/upcoming")
    public List<WalkInDto.WalkInResponse> upcoming() { return drives.upcoming(); }

    @PostMapping
    public ResponseEntity<WalkInDto.WalkInResponse> create(@Valid @RequestBody WalkInDto.WalkInRequest request,
                                                           HttpServletRequest http) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(drives.create(request, (String) http.getAttribute("userEmail")));
    }

    @PutMapping("/{id}")
    public WalkInDto.WalkInResponse update(@PathVariable Long id,
            @Valid @RequestBody WalkInDto.WalkInRequest request, HttpServletRequest http) {
        return drives.update(id, request, (String) http.getAttribute("userEmail"));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id, HttpServletRequest http) {
        drives.delete(id, (String) http.getAttribute("userEmail"));
        return ResponseEntity.noContent().build();
    }
}

