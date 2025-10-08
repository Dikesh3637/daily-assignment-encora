package com.example.borrowing_service.repository;

import com.example.borrowing_service.entity.Borrow;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/** BorrowRepository */
@Repository
public interface BorrowRepository extends JpaRepository<Borrow, UUID> {}
