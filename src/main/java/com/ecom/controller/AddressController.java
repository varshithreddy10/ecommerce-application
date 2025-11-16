package com.ecom.controller;

import com.ecom.entity.Address;
import com.ecom.entity.UserEntity;
import com.ecom.payload.AddressDto;
import com.ecom.service.AddressService;
import com.ecom.util.AuthUtil;
import jakarta.validation.Valid;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.parameters.P;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class AddressController
{
    @Autowired
    private AuthUtil authutil;

    @Autowired
    private ModelMapper modelmapper;

    @Autowired
    private AddressService addressservice;

    @PostMapping("/createadress")
    public ResponseEntity<AddressDto> createAdress(@Valid @RequestBody AddressDto addressdto)
    {
        UserEntity user = authutil.loggedInUser();

        Address address = modelmapper.map(addressdto,Address.class);

        AddressDto createdadressdto = addressservice.createAdress(user , addressdto);

        return new ResponseEntity<>(createdadressdto ,HttpStatus.CREATED);
    }

    @GetMapping("/getAlladresses")
    public ResponseEntity<List<AddressDto>> getAllAdresses()
    {
        List<AddressDto> addresses = addressservice.getAllAddresses();
        return new ResponseEntity<>(addresses , HttpStatus.OK);
    }

    @GetMapping("/getAdressByAddressid/{addressid}")
    public ResponseEntity<AddressDto> getAddressByAddressId(Long addressid)
    {
        AddressDto addressdto = addressservice.getAddressByAddressId(addressid);
        return new ResponseEntity<>(addressdto , HttpStatus.FOUND);
    }

    /*@GetMapping("/getAddressByUserid/{userId")
    public ResponseEntity<AddressDto> getAddressByUserid(Long userId)
    {
        AddressDto addressdto = addressservice.findByUserId(userId);
        return new ResponseEntity<>(addressdto , HttpStatus.FOUND);
    }*/

    @GetMapping("/getAddressByLoggedInuser/{userId}")
    public ResponseEntity<AddressDto> getAddressByLoggedInUser()
    {
       UserEntity user = authutil.loggedInUser();
       AddressDto addressdto = addressservice.findByUser(user);
       return new ResponseEntity<>(addressdto , HttpStatus.FOUND);
    }

    @PutMapping("/updateAddress/{addressId}")
    public ResponseEntity<AddressDto> updateAddress(Long addressId , @Valid @RequestBody AddressDto addressdto)
    {
        AddressDto updatedAddressDto = addressservice.updateAddress(addressId , addressdto);
        return new ResponseEntity<>(updatedAddressDto , HttpStatus.OK);
    }

    @DeleteMapping("/deleteAddressbyid/{addressId}")
    public  ResponseEntity<String> deleteAddressByAddressId(Long addressId)
    {
        String status = addressservice.deleteAddressByAddressid(addressId);
        return new ResponseEntity<>(status , HttpStatus.OK);
    }
}
