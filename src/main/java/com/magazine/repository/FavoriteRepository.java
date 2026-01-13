package com.magazine.repository;

import com.magazine.entity.Favorite;
import com.magazine.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface FavoriteRepository extends JpaRepository<Favorite, Long> {
    List<Favorite> findByUser(User user);
    Optional<Favorite> findByUserAndProductId(User user, Long productId);
    boolean existsByUserAndProductId(User user, Long productId);
    
    @Query("SELECT f FROM Favorite f JOIN FETCH f.product WHERE f.user = :user")
    List<Favorite> findByUserWithProduct(@Param("user") User user);
}
