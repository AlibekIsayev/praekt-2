package org.example.kunuz1.repository;

import org.example.kunuz1.model.EmailHistory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmailHistoryRepo extends JpaRepository<EmailHistory, Integer> {
}
