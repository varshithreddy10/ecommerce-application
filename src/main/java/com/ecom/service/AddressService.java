package com.ecom.service;

import com.ecom.entity.UserEntity;
import com.ecom.payload.AddressDto;
import jakarta.validation.Valid;

import java.util.List;

public interface AddressService
{
    AddressDto createAdress(UserEntity user, AddressDto addressdto);

    List<AddressDto> getAllAddresses();

    AddressDto getAddressByAddressId(Long addressid);

    AddressDto findByUser(UserEntity user);

    //AddressDto findByUserId(Long userId);

    AddressDto updateAddress(Long addressId, @Valid AddressDto addressdto);

    String deleteAddressByAddressid(Long addressId);
}
