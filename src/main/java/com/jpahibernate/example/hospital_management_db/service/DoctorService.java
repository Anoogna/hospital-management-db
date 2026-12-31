package com.jpahibernate.example.hospital_management_db.service;

import com.jpahibernate.example.hospital_management_db.model.Doctor;
import com.jpahibernate.example.hospital_management_db.repository.DoctorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service // it contains the business logics
public class DoctorService {

    @Autowired
    DoctorRepository doctorRepository;

    public String saveDoctor(Doctor doctor) {
        doctorRepository.save(doctor);
        return "Doctor saved successfully!";
    }

    public Doctor findByDoctorId(int doctorId) {
        Optional<Doctor> doctorOptional = doctorRepository.findById(doctorId);
        if (doctorOptional.isPresent()) {
            return doctorOptional.get();
        } else {
            return null;
        }
    }

    public List<Doctor> findAllDoctors() {
        List<Doctor> doctorList = doctorRepository.findAll();
        return doctorList;
    }

    public String countDoctors() {
        long cnt = doctorRepository.count();
        return "Total doctors present are : " + cnt;
    }

    public String deleteDoctorById(int id) {
        Doctor existingDoctor = findByDoctorId(id);
        if (existingDoctor != null) {
            doctorRepository.deleteById(id);
            return "Doctor deleted successfully";
        } else {
            return "Doctor with id : " + id + " is not found!";
        }
    }


    public String updateDoctorUsingPut(int doctorId, Doctor newDoctorRequest) {
        //find the doctor with id
        //if doctor is present, update it
        //else we cannot update

        Doctor existingDoctor = findByDoctorId(doctorId);
        if (existingDoctor != null) {
            // proceed to update
            doctorRepository.save(newDoctorRequest);
            return "Doctor with id : " + doctorId + " updated successfully";
        } else {
            // cannot update
            return "Doctor with id : " + doctorId + " is not present, hence you cannot update!";
        }
    }

    public String updateDoctorUsingPatch(int doctorId, String newEmail, String newMobile) {
        //find the doctor with id
        //if doctor is present, update it
        //else we cannot update

        Doctor existingDoctor = findByDoctorId(doctorId);
        if (existingDoctor != null) {
            // proceed to update
            existingDoctor.setEmail(newEmail);
            existingDoctor.setMobile(newMobile);
            doctorRepository.save(existingDoctor);
            return "Doctor with id : " + doctorId + " updated successfully";
        } else {
            // cannot update
            return "Doctor with id : " + doctorId + " is not present, hence you cannot update!";
        }
    }

}