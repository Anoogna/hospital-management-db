package com.jpahibernate.example.hospital_management_db.controller;

import com.jpahibernate.example.hospital_management_db.model.Doctor;
import com.jpahibernate.example.hospital_management_db.service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/doctor/apis")
public class DoctorController {

    // request -> API(Controller) -> service -> repository -> service(response) -> API(response) -> user/frontend/postman(response)
    @Autowired
    DoctorService doctorService;
    // @RequestBody - it is used to take input request from UI or postman
    @PostMapping("/save")
    public String saveDoctor(@RequestBody Doctor doctor){
        String response = doctorService.saveDoctor(doctor);
        return response;
    }

    // @PathVariable - It is used to take inputs in input request url path
    @GetMapping("/findById/{id}")
    public Doctor findDoctorById(@PathVariable int id){
        Doctor doctor = doctorService.findByDoctorId(id);
        return doctor;
    }


    @GetMapping("/findAll")
    public List<Doctor> findAllDoctors(){
        List<Doctor> doctorList = doctorService.findAllDoctors();
        return doctorList;
    }

    @GetMapping("/count")
    public String countDoctor(){
        String response = doctorService.countDoctors();
        return response;
    }

    @DeleteMapping("/delete/{id}")
    public String deleteDoctorById(@PathVariable int id){
        String response = doctorService.deleteDoctorById(id);
        return response;
    }

    @PutMapping("/updatePut/{id}")
    public String updateDoctorUsingPut(@PathVariable int id, @RequestBody Doctor doctor){
         String response = doctorService.updateDoctorUsingPut(id, doctor);
         return response;
    }

    @PatchMapping("/updatePatch/{id}")
    public String updateDoctorUsingPatch(@PathVariable int id, @RequestParam  String newEmail, @RequestParam String newMobile){
        String response = doctorService.updateDoctorUsingPatch(id, newEmail, newMobile);
        return response;
    }

}
