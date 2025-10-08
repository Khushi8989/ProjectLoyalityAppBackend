package com.example.MerchantService.service;

import com.example.MerchantService.dto.MerchantDTO;
import com.example.MerchantService.mapper.MerchantMapper;
import com.example.MerchantService.model.Merchant;
import com.example.MerchantService.repository.MerchantsRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class MerchantsService {

    @Autowired
    private MerchantsRepository repo;

    @Autowired
    private MerchantMapper mapper;

    public MerchantDTO getMerchantById(UUID merchantId) {

        return mapper.toDTO(repo.getMerchantById(merchantId));
    }

    public List<MerchantDTO> getMerchant() {

        return mapper.toDTOList(repo.getMerchants());
    }

    public String deleteMerchant(UUID merchantId) {

        return repo.deleteMerchant(merchantId);
    }

    public MerchantDTO addMerchant(MerchantDTO merchantDTO) {
        Merchant entity = mapper.toEntity(merchantDTO);
        return mapper.toDTO(repo.addMerchant(entity));
    }

    public MerchantDTO updateMerchant(UUID merchantID, MerchantDTO merchantDTO) {
        Merchant updatedEntity = mapper.toEntity(merchantDTO);
        return mapper.toDTO(repo.updateMerchant(merchantID, updatedEntity));
    }

    public UUID getMerchantIdByEmail(String email) {
        return repo.getMerchantIdByEmail(email);
    }

}

