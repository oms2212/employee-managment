package com.example.employee.entity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;
@Entity
public class Department {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
     private String name;
      public Department() {

}
public long getId() {
    return id;
}
public String getName() {
    return name;
}
public void setName(String name) {
    this.name = name;
}

}