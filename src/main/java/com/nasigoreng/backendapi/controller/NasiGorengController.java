package com.nasigoreng.backendapi.controller;

import com.nasigoreng.backendapi.model.NasiGoreng;
import com.nasigoreng.backendapi.service.NasiGorengService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/nasigoreng")
@CrossOrigin(origins = "*", maxAge = 3600)
public class NasiGorengController {

    @Autowired
    private NasiGorengService nasiGorengService;

    // CREATE: POST /api/nasigoreng
    @PostMapping
    public ResponseEntity<NasiGoreng> createNasiGoreng(@RequestBody NasiGoreng nasiGoreng) {
        try {
            NasiGoreng created = nasiGorengService.createNasiGoreng(nasiGoreng);
            return new ResponseEntity<>(created, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>((HttpHeaders) null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // READ ALL: GET /api/nasigoreng
    @GetMapping
    public ResponseEntity<List<NasiGoreng>> getAllNasiGoreng() {
        try {
            List<NasiGoreng> list = nasiGorengService.getAllNasiGoreng();
            if (list.isEmpty()) {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }
            return new ResponseEntity<>(list, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>((HttpHeaders) null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // READ BY ID: GET /api/nasigoreng/{id}
    @GetMapping("/{id}")
    public ResponseEntity<NasiGoreng> getNasiGorengById(@PathVariable Long id) {
        Optional<NasiGoreng> nasiGoreng = nasiGorengService.getNasiGorengById(id);
        return nasiGoreng.map(value -> new ResponseEntity<>(value, HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    // UPDATE: PUT /api/nasigoreng/{id}
    @PutMapping("/{id}")
    public ResponseEntity<NasiGoreng> updateNasiGoreng(@PathVariable Long id, @RequestBody NasiGoreng nasiGoreng) {
        try {
            NasiGoreng updated = nasiGorengService.updateNasiGoreng(id, nasiGoreng);
            return new ResponseEntity<>(updated, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // DELETE: DELETE /api/nasigoreng/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<HttpStatus> deleteNasiGoreng(@PathVariable Long id) {
        try {
            nasiGorengService.deleteNasiGoreng(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // CUSTOM ENDPOINTS

    // GET BY LEVEL PEDAS: GET /api/nasigoreng/level/{level}
    @GetMapping("/level/{level}")
    public ResponseEntity<List<NasiGoreng>> getByLevelPedas(@PathVariable String level) {
        try {
            List<NasiGoreng> list = nasiGorengService.getByLevelPedas(level);
            return new ResponseEntity<>(list, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // GET BY HARGA KURANG DARI: GET /api/nasigoreng/harga?max={harga}
    @GetMapping("/harga")
    public ResponseEntity<List<NasiGoreng>> getByHargaLessThan(@RequestParam Double max) {
        try {
            List<NasiGoreng> list = nasiGorengService.getByHargaLessThan(max);
            return new ResponseEntity<>(list, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // SEARCH BY NAMA: GET /api/nasigoreng/search?keyword={keyword}
    @GetMapping("/search")
    public ResponseEntity<List<NasiGoreng>> searchByNama(@RequestParam String keyword) {
        try {
            List<NasiGoreng> list = nasiGorengService.searchNamaMenu(keyword);
            return new ResponseEntity<>(list, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // GET TERSEDIA: GET /api/nasigoreng/tersedia
    @GetMapping("/tersedia")
    public ResponseEntity<List<NasiGoreng>> getTersedia() {
        try {
            List<NasiGoreng> list = nasiGorengService.getTersedia();
            return new ResponseEntity<>(list, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}