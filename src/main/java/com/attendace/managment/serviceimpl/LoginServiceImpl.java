package com.attendace.managment.serviceimpl;

import java.util.List;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.attendace.managment.dto.DateTime;
import com.attendace.managment.dto.UserDto;
import com.attendace.managment.model.LoginEntity;
import com.attendace.managment.model.RoleEntity;
import com.attendace.managment.model.UserEntity;
import com.attendace.managment.repository.LoginRepository;
import com.attendace.managment.repository.RoleRepository;
import com.attendace.managment.repository.UserRepository;
import com.attendace.managment.service.LoginService;
@Service
public class LoginServiceImpl implements LoginService {
@Autowired
private LoginRepository loginRepo;
@Autowired
private RoleRepository roleRepo;
@Autowired 
private UserRepository userRepo;

	@Override
	public void saveuser(UserEntity userEntity) {
		if(userEntity.getUsername() == null || userEntity.getUsername().isEmpty()) {
			userEntity.setUsername("GMT"+userEntity.getId());
	    }
		userRepo.save(userEntity);	
	}

	@Override
	public List<RoleEntity> getroleid() {
		return roleRepo.findAll();
	}

	@Override
	public void savelogin(String username) {
		LoginEntity todayLogin = loginRepo.findTopByUsernameAndDate(username,DateTime.today());
		if(todayLogin != null) {
		            return;
		     }
		LoginEntity LoginEntity=new LoginEntity();
		LoginEntity.setUsername(username);
		LoginEntity.setDate(DateTime.today());
		LoginEntity.setLogin(DateTime.nowTime());	
		loginRepo.save(LoginEntity);
	}
	@Override
	public void updateLogout(String username) {
		LoginEntity todayLogin = loginRepo.findTopByUsernameAndDate(username,DateTime.today());
		 if (todayLogin == null) {
			return;
	        }
		 todayLogin.setLogout(DateTime.nowTime());
		 loginRepo.save(todayLogin);

	}
	@Override
	public List<LoginEntity> getLogin(String username) {
		return loginRepo.findByusername(username);
	}
	@Override
	public UserEntity getdetails(String username) {
		return userRepo.findByusername(username);
	}
	@Override
	public boolean usernameExists(String username) {
		// TODO Auto-generated method stub
		return userRepo.usernameExists(username);
	}
	
}

