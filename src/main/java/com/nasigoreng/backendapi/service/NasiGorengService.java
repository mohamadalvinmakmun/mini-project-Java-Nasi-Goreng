package com.nasigoreng.backendapi.service;

import com.nasigoreng.backendapi.model.NasiGoreng;
import com.nasigoreng.backendapi.repository.NasiGorengRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class NasiGorengService {

    @Autowired
    private NasiGorengRepository nasiGorengRepository;

    public NasiGoreng createNasiGoreng(NasiGoreng nasiGoreng)
    {
        return nasiGorengRepository.save(nasiGoreng);
    }

    public List<NasiGoreng> getAllNasiGoreng() {
        return nasiGorengRepository.findAll();
    }

    public Optional<NasiGoreng> getNasiGorengById(Long id) {
        return nasiGorengRepository.findById(id);
    }

    public NasiGoreng updateNasiGoreng(Long id, NasiGoreng nasiGorengDetails) {
        NasiGoreng nasiGoreng = nasiGorengRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Nasi Goreng tidak ditemukan dnegan id: " + id));

        nasiGoreng.setNamaMenu(nasiGorengDetails.getNamaMenu());
        nasiGoreng.setHarga(nasiGorengDetails.getHarga());
        nasiGoreng.setLevelPedas(nasiGorengDetails.getLevelPedas());
        nasiGoreng.setTopping(nasiGorengDetails.getTopping());
        nasiGoreng.setDeskripsi(nasiGorengDetails.getDeskripsi());
        nasiGoreng.setTersedia(nasiGorengDetails.getTersedia());

        return nasiGorengRepository.save(nasiGoreng);
    }

    public void deleteNasiGoreng(Long id) {
        nasiGorengRepository.deleteById(id);
    }

    public List<NasiGoreng> getByLevelPedas(String levelPedas) {
        return nasiGorengRepository.findByLevelPedas(levelPedas);
    }
    public List<NasiGoreng> getByHargaLessThan(Double harga)
    {
        return nasiGorengRepository.findByHargaLessThan(harga);
    }

    public List<NasiGoreng> searchNamaMenu(String keyword) {
        return nasiGorengRepository.searchByNamaMenu(keyword);
    }

    public List<NasiGoreng> getTersedia() {
        return nasiGorengRepository.findTersedia();
    }
}
