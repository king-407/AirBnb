package com.codingshuttle.projects.airbnb.repository;

import com.codingshuttle.projects.airbnb.entity.Hotel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Hotelrepository extends JpaRepository<Hotel,Long> {
}
