package com.example.demo.repository;

import com.example.demo.entity.BanBe;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface BanBeRepository extends JpaRepository<BanBe, Long> {
    @Query("SELECT bb FROM BanBe bb WHERE bb.maBB=?1")
    BanBe findByMaBB(String maBB);
}
