package com.example.SpringScurity.Repo;

import com.example.SpringScurity.Entity.UserEntity;
import org.hibernate.boot.models.JpaAnnotations;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface userRepository extends JpaRepository<UserEntity,Long> {
}
