package com.gym.service;
import com.gym.pojo.Admin;
import org.springframework.stereotype.Service;

@Service
public interface AdminService {
    Admin adminlogin(Admin admin);

}
