package com.nasigoreng.backendapi.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.security.PrivateKey;


@Entity
@Table(name = "nasi_goreng")
@Data
@NoArgsConstructor
@AllArgsConstructor

public class NasiGoreng {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nama_menu", nullable = false, length = 100)
    private String namaMenu;

    @Column(name = "harga", nullable = false)
    private Double harga;

    @Column(name = "level_pedas", length = 50)
    private String levelPedas;

    @Column(name = "topping", length = 200)
    private String topping;

    @Column(name = "deskripsi", length = 500)
    private String deskripsi;

    @Column(name = "is_tersedia")
    private Boolean tersedia = true;

}
