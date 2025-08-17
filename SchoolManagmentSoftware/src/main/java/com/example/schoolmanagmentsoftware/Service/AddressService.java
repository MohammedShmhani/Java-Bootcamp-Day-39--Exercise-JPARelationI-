package com.example.schoolmanagmentsoftware.Service;

import com.example.schoolmanagmentsoftware.Api.ApiException;
import com.example.schoolmanagmentsoftware.DTO.AddressDTO;
import com.example.schoolmanagmentsoftware.Model.Address;
import com.example.schoolmanagmentsoftware.Model.Teacher;
import com.example.schoolmanagmentsoftware.Repository.AddressRepository;
import com.example.schoolmanagmentsoftware.Repository.TeacherRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AddressService {

    private final AddressRepository addressRepository;
    private final TeacherRepository teacherRepository;

    public List<Address> getAddresses() {
        return addressRepository.findAll();
    }

    public void addAddress(AddressDTO address) {

        Teacher teacher=teacherRepository.findTeacherById(address.getTeacher_id());

        if(teacher==null){
            throw new ApiException("Teacher not found");
        }
        Address a =new Address(address.getTeacher_id(),address.getArea(),address.getStreet(),address.getBuildingNumber(),teacher);

        addressRepository.save(a);

    }

    public void  updateAddress(AddressDTO addressDTO) {
        Address address1 = addressRepository.findAddressById(addressDTO.getTeacher_id());

        if (address1 == null) {
            throw new ApiException("Teacher not found");
        }
        address1.setArea(addressDTO.getArea());
        address1.setStreet(addressDTO.getStreet());
        address1.setBuildingNumber(addressDTO.getBuildingNumber());
        addressRepository.save(address1);

    }

    public void deleteAddress(AddressDTO addressDTO) {
        Address address1 = addressRepository.findAddressById(addressDTO.getTeacher_id());
        if (address1 == null) {
            throw new ApiException("Teacher not found");
        }
        addressRepository.delete(address1);
    }

    public Teacher showDetails(Integer id) {
        Teacher teacher = teacherRepository.findTeacherById(id);
        if (teacher == null) {
            throw new ApiException("Teacher not found");
        }
        
        return teacher;

    }
    public Address showAddress(Integer id) {
        Address address = addressRepository.findAddressById(id);
        if (address == null) {
            throw new ApiException("Address not found");
        }
        return address;
    }

}
