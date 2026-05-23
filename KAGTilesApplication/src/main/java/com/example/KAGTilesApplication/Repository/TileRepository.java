package com.example.KAGTilesApplication.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.KAGTilesApplication.Model.Tile;

@Repository
public interface TileRepository extends JpaRepository<Tile, Integer>{
 List<Tile>  findByArea(int area);
 List<Tile> findByColor(String color);
}
