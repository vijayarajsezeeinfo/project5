package com.example.KAGTilesApplication.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.KAGTilesApplication.Model.Tile;
import com.example.KAGTilesApplication.Repository.CompanyRepository;
import com.example.KAGTilesApplication.Repository.TileRepository;

@Service
public class CompanyService {
 @Autowired
 CompanyRepository companyRepository;
 @Autowired
 TileRepository tileRepository;
 
 public int getTilesNeeded(int tileFt, int areaSqft) {
	 return tileRepository.findByArea(tileFt).stream().limit(1).mapToInt(t->areaSqft / t.getArea())
			 .findFirst().orElseThrow(()->new RuntimeException("Not available"));
 }

 public Map<Integer, List<Tile>> getAreaOfAvailableTile() {
	return tileRepository.findAll().stream()
			.collect(Collectors.groupingBy(x->x.getArea(),Collectors.toList()));
 }
 
}
