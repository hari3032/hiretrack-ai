package com.hari.hiretrack.service;

import com.hari.hiretrack.dto.DashboardDto;
import com.hari.hiretrack.dto.WalkInDto;
import com.hari.hiretrack.entity.WalkInDrive;
import com.hari.hiretrack.exception.ResourceNotFoundException;
import com.hari.hiretrack.repository.WalkInDriveRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class WalkInService {
    private final WalkInDriveRepository drives;
    private final AuditService audit;

    public WalkInService(WalkInDriveRepository drives, AuditService audit) {
        this.drives = drives; this.audit = audit;
    }

    public DashboardDto.PageResponse<WalkInDto.WalkInResponse> list(String city, int page, int size) {
        Page<WalkInDrive> result = (city == null || city.isBlank())
                ? drives.findAll(PageRequest.of(page, size, Sort.by("driveDate").ascending()))
                : drives.findByCity(city, PageRequest.of(page, size, Sort.by("driveDate").ascending()));
        return new DashboardDto.PageResponse<>(result.getContent().stream().map(this::toDto).toList(),
                result.getTotalElements(), result.getTotalPages(), page, size);
    }

    public List<WalkInDto.WalkInResponse> upcoming() {
        return drives.findByDriveDateGreaterThanEqualOrderByDriveDateAsc(LocalDate.now())
                .stream().map(this::toDto).toList();
    }

    public WalkInDto.WalkInResponse create(WalkInDto.WalkInRequest r, String actor) {
        WalkInDrive d = drives.save(new WalkInDrive(r.company(), r.role(), r.driveDate(),
                r.reportingTime(), r.city(), r.venue(), r.eligibility(), r.documents(),
                r.status() == null ? "UPCOMING" : r.status()));
        audit.log(actor, "CREATED", "WalkInDrive", d.getId(), d.getCompany() + " " + d.getCity());
        return toDto(d);
    }

    public WalkInDto.WalkInResponse update(Long id, WalkInDto.WalkInRequest r, String actor) {
        WalkInDrive d = find(id);
        d.setCompany(r.company()); d.setRole(r.role()); d.setDriveDate(r.driveDate());
        d.setReportingTime(r.reportingTime()); d.setCity(r.city()); d.setVenue(r.venue());
        d.setEligibility(r.eligibility()); d.setDocuments(r.documents()); d.setStatus(r.status());
        audit.log(actor, "UPDATED", "WalkInDrive", id, d.getCompany());
        return toDto(drives.save(d));
    }

    public void delete(Long id, String actor) {
        drives.delete(find(id));
        audit.log(actor, "DELETED", "WalkInDrive", id, "");
    }

    private WalkInDrive find(Long id) {
        return drives.findById(id).orElseThrow(() -> new ResourceNotFoundException("Walk-in drive not found: " + id));
    }

    public WalkInDto.WalkInResponse toDto(WalkInDrive d) {
        return new WalkInDto.WalkInResponse(d.getId(), d.getCompany(), d.getRole(), d.getDriveDate(),
                d.getReportingTime(), d.getCity(), d.getVenue(), d.getEligibility(),
                d.getDocuments(), d.getStatus());
    }
}

