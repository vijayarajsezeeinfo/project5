package com.example.KAGTilesApplication.Model;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Tile {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
 private Long id;	
 private int area; //in FEET
 private String color;
 @ManyToOne
 @JoinColumn(name="company_id")
 @JsonBackReference
 private Company company;
}
