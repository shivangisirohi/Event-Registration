package com.ss.event.model;

import com.ss.event.enums.EventType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "Category")
@Getter
@Setter
@NoArgsConstructor @AllArgsConstructor
public class CategoryDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private  String categoryId;
    private EventType name;
}
