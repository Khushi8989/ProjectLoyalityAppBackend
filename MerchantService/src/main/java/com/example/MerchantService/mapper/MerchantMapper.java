package com.example.MerchantService.mapper;

import com.example.MerchantService.dto.*;
import com.example.MerchantService.model.Merchant;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import java.util.List;

@Mapper(componentModel = "spring") // Enables Spring to detect this as a bean
public interface MerchantMapper {

    MerchantMapper INSTANCE = Mappers.getMapper(MerchantMapper.class);

    MerchantDTO toDTO(Merchant merchant);
    Merchant toEntity(MerchantDTO dto);

    List<MerchantDTO> toDTOList(List<Merchant> merchantList);
    List<Merchant> toEntityList(List<MerchantDTO> dtoList);
}
