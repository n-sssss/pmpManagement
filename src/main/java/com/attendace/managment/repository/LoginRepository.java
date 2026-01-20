package com.attendace.managment.repository;
import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.attendace.managment.model.LoginEntity;
@Repository
public interface LoginRepository extends JpaRepository<LoginEntity, Integer> {


	LoginEntity findTopByUsernameAndDate(String username, LocalDate today);

	List<LoginEntity> findByusername(String username);

}

