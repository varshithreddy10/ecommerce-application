package com.ecom.service;

import com.ecom.entity.Address;
import com.ecom.entity.UserEntity;
import com.ecom.exceptions.ApiGenericException;
import com.ecom.exceptions.ResourceNotFoundException;
import com.ecom.payload.AddressDto;
import com.ecom.repositories.AddressRepository;
import com.ecom.repositories.UserRepository;
import org.apache.catalina.User;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AddressServiceImpl implements AddressService
{
    @Autowired
    private ModelMapper modelmapper;

    @Autowired
    private AddressRepository addressrepo;

    @Autowired
    private UserRepository userrepo;


    @Override
    public AddressDto createAdress(UserEntity user, AddressDto addressdto)
    {
        Address address = modelmapper.map(addressdto , Address.class);

        address.setUsers(user);

        AddressDto savedadress = modelmapper.map(addressrepo.save(address),AddressDto.class);

        List<Address> alladdresses = user.getAddresses();
        alladdresses.add(address);

        user.setAddresses(alladdresses);
        userrepo.save(user);

        return savedadress;
    }

    @Override
    public List<AddressDto> getAllAddresses()
    {
        List<Address> alladdresses = addressrepo.findAll();
        List<AddressDto> addresses = alladdresses.stream()
                .map(address -> modelmapper.map(address,AddressDto.class))
                .toList();
        return addresses;
    }

    @Override
    public AddressDto getAddressByAddressId(Long addressid)
    {
        Address address = addressrepo.findById(addressid)
                .orElseThrow(()-> new ResourceNotFoundException("adress","addressid",""+addressid));

        AddressDto addressdto = modelmapper.map(address , AddressDto.class);
        return addressdto;
    }

    @Override
    public AddressDto findByUser(UserEntity user)
    {
        Address address = addressrepo.findByUsers(user);
        AddressDto addressdto = modelmapper.map(address , AddressDto.class);
        return addressdto;
    }

   /* @Override
    public AddressDto findByUserId(Long userId)
    {
        Address address = addressrepo.findByUserId(userId);
        AddressDto addressdto = modelmapper.map(address , AddressDto.class);
        return addressdto;
    }*/

    @Override
    public AddressDto updateAddress(Long addressId, AddressDto addressdto)
    {
        /*
              steps
              1.get address by addressid
              2.update all the address details
              3.get userid from updated address
              4.fetch user using the userid
              5.fetch all the address of the user
              6.from all the addresses remove the address which matches to the addressId which user gave
              7.add new updated address to alladdresses
              8.add alladdresses to user
              9.save user in the user repo
              10.return addressdto

         */

        Address address = addressrepo.findById(addressId)
                .orElseThrow(()-> new ResourceNotFoundException("address","addressId",""+addressId));

        address.setCity(addressdto.getCity());
        address.setPincode(addressdto.getPincode());
        address.setCountry(addressdto.getCountry());
        address.setStreet(addressdto.getStreet());
        address.setBuildingName(addressdto.getBuildingName());
        address.setState(addressdto.getState());

        Address updatedAddress = addressrepo.save(address);

        Long userId = updatedAddress.getUsers().getUserId();

        UserEntity user = userrepo.findById(userId)
                .orElseThrow(()-> new ResourceNotFoundException("user","userId",""+userId));

        List<Address> allAddressesInUser = user.getAddresses();
        allAddressesInUser.removeIf(individialAddress -> individialAddress.getAddressId().equals(addressId));

        allAddressesInUser.add(updatedAddress);

        userrepo.save(user);

        return modelmapper.map(updatedAddress , AddressDto.class);
    }

    @Override
    public String deleteAddressByAddressid(Long addressId)
    {
        /*
             steps
             1.check if the address is available with the addressid or not
             2.extract userid from the fetched address
             3.fetch user using userid
             4.extract alladdresses in the user
             5. remove the address in alladdresses which matches the addressId which user gave
             6. save alladdresses in user
             7.save user in userrepo
             8.delete address from addressrepo
             9. return status deleted
         */
        Address existingAddress = addressrepo.findById(addressId)
                .orElseThrow(()-> new ResourceNotFoundException("address","addressId",""+addressId));

        Long userId = existingAddress.getAddressId();

        UserEntity user = userrepo.findById(userId)
                .orElseThrow(() -> new ApiGenericException("there is no user with the userid "+userId));

        List<Address> allAddresses = user.getAddresses();
         allAddresses.removeIf(inividualAddress -> inividualAddress.getAddressId().equals(addressId) );

         user.setAddresses(allAddresses);

         userrepo.save(user);

         addressrepo.delete(existingAddress);


        return "DELETED";
    }
}
