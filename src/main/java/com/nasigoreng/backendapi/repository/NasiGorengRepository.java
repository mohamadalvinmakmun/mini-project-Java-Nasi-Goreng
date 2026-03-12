package com.nasigoreng.backendapi.repository;

import com.nasigoreng.backendapi.model.NasiGoreng;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface NasiGorengRepository extends JpaRepository <NasiGoreng, Long> {

    List<NasiGoreng> findByLevelPedas(String levelPedas);

    List<NasiGoreng> findByHargaLessThan(Double harga);

    @Query("SELECT n FROM NasiGoreng n WHERE n.namaMenu LIKE %:keyword%")
    List<NasiGoreng> searchByNamaMenu(@Param("keyword")String keyword);

    @Query("SELECT n FROM NasiGoreng n WHERE n.tersedia = true")
    List<NasiGoreng> findTersedia();



}
