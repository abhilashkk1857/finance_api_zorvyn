package com.kk.financeapi.service;

import com.kk.financeapi.domain.entities.FinancialRecord;
import com.kk.financeapi.domain.entities.User;
import com.kk.financeapi.domain.entities.RecordType;
import com.kk.financeapi.dto.RecordRequest;
import com.kk.financeapi.dto.RecordResponse;
import com.kk.financeapi.repository.FinancialRecordRepository;
import com.kk.financeapi.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RecordService {

    private final FinancialRecordRepository recordRepository;
    private final UserRepository userRepository;

    private User getCurrentUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String email = auth.getName();
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    public Page<RecordResponse> getRecords(RecordType type, String category, LocalDate startDate, LocalDate endDate, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("recordDate").descending());
        Page<FinancialRecord> records = recordRepository.findByFilters(type, category, startDate, endDate, pageable);
        return records.map(this::convertToResponse);
    }

    public RecordResponse getRecordById(UUID id) {
        FinancialRecord record = recordRepository.findByIdAndNotDeleted(id);
        if (record == null) {
            throw new RuntimeException("Record not found with id: " + id);
        }
        return convertToResponse(record);
    }

    @Transactional
    public RecordResponse createRecord(RecordRequest request) {
        User currentUser = getCurrentUser();

        FinancialRecord record = new FinancialRecord();
        record.setAmount(request.getAmount());
        record.setType(request.getType());
        record.setCategory(request.getCategory());
        record.setDescription(request.getDescription());
        record.setRecordDate(request.getRecordDate());
        record.setUser(currentUser);

        record = recordRepository.save(record);
        return convertToResponse(record);
    }

    @Transactional
    public RecordResponse updateRecord(UUID id, RecordRequest request) {
        FinancialRecord record = recordRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Record not found with id: " + id));

        if (record.getIsDeleted()) {
            throw new RuntimeException("Record has been deleted");
        }

        record.setAmount(request.getAmount());
        record.setType(request.getType());
        record.setCategory(request.getCategory());
        record.setDescription(request.getDescription());
        record.setRecordDate(request.getRecordDate());

        record = recordRepository.save(record);
        return convertToResponse(record);
    }

    @Transactional
    public void deleteRecord(UUID id) {
        FinancialRecord record = recordRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Record not found with id: " + id));

        record.setIsDeleted(true);
        recordRepository.save(record);
    }

    private RecordResponse convertToResponse(FinancialRecord record) {
        RecordResponse response = new RecordResponse();
        response.setId(record.getId());
        response.setAmount(record.getAmount());
        response.setType(record.getType());
        response.setCategory(record.getCategory());
        response.setDescription(record.getDescription());
        response.setRecordDate(record.getRecordDate());
        response.setUserId(record.getUser().getId());
        response.setUserEmail(record.getUser().getEmail());
        response.setCreatedAt(record.getCreatedAt());
        response.setUpdatedAt(record.getUpdatedAt());
        response.setIsDeleted(record.getIsDeleted());
        return response;
    }
}
