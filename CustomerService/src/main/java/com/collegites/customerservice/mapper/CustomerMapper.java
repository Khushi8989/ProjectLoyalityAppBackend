package com.collegites.customerservice.mapper;

import com.collegites.customerservice.dto.CustomerDTO;
import com.collegites.customerservice.model.Customer;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import java.util.List;

@Mapper(componentModel = "spring") // Enables Spring to detect this as a bean
public interface CustomerMapper {

    CustomerMapper INSTANCE = Mappers.getMapper(CustomerMapper.class);

    CustomerDTO toDTO(Customer customer);
    Customer toEntity(CustomerDTO dto);

    List<CustomerDTO> toDTOList(List<Customer> customerList);
    List<Customer> toEntityList(List<CustomerDTO> dtoList);
}