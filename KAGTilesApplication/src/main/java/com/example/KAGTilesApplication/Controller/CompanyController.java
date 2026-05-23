package com.example.KAGTilesApplication.Controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import com.example.KAGTilesApplication.Model.Tile;
import com.example.KAGTilesApplication.Service.CompanyService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
public class CompanyController {
 @Autowired
 CompanyService companyService;
 
 @GetMapping("{tileFt}/{areaSqft}")
 public ResponseEntity<?> getMethodName(@PathVariable("tileFt") int tileFt,@PathVariable("areaSqft")int areaSqft) {
   try {
	  return new ResponseEntity<>(companyService.getTilesNeeded(tileFt, areaSqft)+" tiles can coverup area of "+areaSqft+" square feet. ",HttpStatus.FOUND);
   }catch (Exception e) {
	return new ResponseEntity<>(e.getMessage(),HttpStatus.NOT_FOUND);
}
     
 }
 
 @GetMapping("/")
 public Map<Integer, List<Tile>> getAreaOfAvailableTile(){
	 return companyService.getAreaOfAvailableTile();
 }
 
}
