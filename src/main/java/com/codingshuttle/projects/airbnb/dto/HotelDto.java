package com.codingshuttle.projects.airbnb.dto;

import com.codingshuttle.projects.airbnb.entity.HotelContactInfo;
import com.codingshuttle.projects.airbnb.entity.Room;
import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class HotelDto {


    Long id;


    private String name;

    private String city;

    private String[] photos;


    private String[] amenities;



    private HotelContactInfo contactInfo;

    Boolean active;

}
