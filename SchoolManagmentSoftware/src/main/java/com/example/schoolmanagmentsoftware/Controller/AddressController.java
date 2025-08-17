package com.example.schoolmanagmentsoftware.Controller;

import com.example.schoolmanagmentsoftware.Api.ApiResponse;
import com.example.schoolmanagmentsoftware.DTO.AddressDTO;
import com.example.schoolmanagmentsoftware.Model.Address;
import com.example.schoolmanagmentsoftware.Repository.AddressRepository;
import com.example.schoolmanagmentsoftware.Service.AddressService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/ADDRESS")
public class AddressController {

    private AddressService addressService;

    @GetMapping("/GET")
    public ResponseEntity<?> getAddresses(){
        return ResponseEntity.ok().body(addressService.getAddresses());
    }

    @PostMapping("/POST")
    public ResponseEntity<?> addAddress(@Valid @RequestBody AddressDTO addressDTO, @PathVariable Integer Teacher_id){

        addressService.addAddress(addressDTO);
        return ResponseEntity.ok().body(new ApiResponse("Successfully added address"));

    }
    @PutMapping("/PUT")
    public ResponseEntity<?> updateAddress(@Valid @RequestBody AddressDTO addressDTO){
        addressService.updateAddress(addressDTO);
        return ResponseEntity.ok().body(new ApiResponse("Successfully updated address"));
    }

    @DeleteMapping("/DELETE")
    public ResponseEntity<?> deleteAddress(@Valid @RequestBody AddressDTO addressDTO){
        addressService.deleteAddress(addressDTO);
        return ResponseEntity.ok().body(new ApiResponse("Successfully deleted address"));
    }
    @GetMapping("/GET-DETAILS/{Teacher_id}")
    public ResponseEntity<?> getInfo(@PathVariable Integer Teacher_id){

        return ResponseEntity.ok().body(addressService.showDetails(Teacher_id));

    }

}
