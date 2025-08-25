package com.sakithyan.finalprojet.HousingBoardManagementSystem.service.serviceImpl;

import com.sakithyan.finalprojet.HousingBoardManagementSystem.dao.ResidentDAO;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.Resident;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class MyResidentDetailService implements UserDetailsService {

    @Autowired
    ResidentDAO residentDAO;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Resident resident = residentDAO.findByResidentName(username);

        if (resident == null) {
            System.out.println("User 404");
            throw new UsernameNotFoundException("error 404");
        }
        return org.springframework.security.core.userdetails.User.builder()
                .username(resident.getResidentName())
                .password(resident.getResidentPassword())
                .roles("RESIDENT")
                .build();
    }
}
