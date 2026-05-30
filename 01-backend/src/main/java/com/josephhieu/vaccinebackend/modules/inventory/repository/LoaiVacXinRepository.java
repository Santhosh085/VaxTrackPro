package com.Santhoshkumar.vaccinebackend.modules.inventory.repository;

import com.Santhoshkumar.vaccinebackend.modules.inventory.entity.LoaiVacXin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface LoaiVacXinRepository extends JpaRepository<LoaiVacXin, UUID> {


}
