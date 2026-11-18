package com.ump.finance.api.user.repository;

import com.ump.finance.api.auth.enums.AuthProvider;
import com.ump.finance.api.user.entity.UserCredential;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserCredentialRepository extends JpaRepository<UserCredential, UUID> {
    Optional<UserCredential> findByProviderAndUserEmail(AuthProvider provider, String user_email);

    Optional<UserCredential> findByProviderAndProviderUserId(AuthProvider provider, String providerUserId);

    List<UserCredential> findByUserEmail(String email);
}
