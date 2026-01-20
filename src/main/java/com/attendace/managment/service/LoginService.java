package com.attendace.managment.service;

import java.util.List;

import com.attendace.managment.dto.UserDto;
import com.attendace.managment.model.LoginEntity;
import com.attendace.managment.model.RoleEntity;
import com.attendace.managment.model.UserEntity;

public interface LoginService {

	void saveuser(UserEntity userEntity);

	List<RoleEntity> getroleid();

	void savelogin(String username);

	List<LoginEntity> getLogin(String username);

	void updateLogout(String username);

	UserEntity getdetails(String username);

	boolean usernameExists(String username);



}
