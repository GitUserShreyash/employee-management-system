package com.shreyash.demo.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.shreyash.demo.model.ResetToken;

@Repository
public interface ResetTokenRepository extends JpaRepository<ResetToken, Long> {
	public Optional<ResetToken> findByToken(String token);
	public Optional<ResetToken> findByEmail(String email);
	public void deleteByToken(String token);
	
	@Query("select o from ResetToken o where o.token=?1")
	public ResetToken FindByToken(String token);
	
	
}
