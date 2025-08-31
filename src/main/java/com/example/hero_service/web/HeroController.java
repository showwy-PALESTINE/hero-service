package com.example.hero_service.web;

import com.example.hero_service.model.Hero;
import com.example.hero_service.service.HeroService;
import org.springframework.web.bind.annotation.*;

import java.util.*;



@RestController
@RequestMapping("/api/heroes")
@CrossOrigin(origins = "http://localhost:4200")
public class HeroController {
    private final HeroService heroService;

    public HeroController(HeroService heroService) {
        this.heroService = heroService;

    }

    @GetMapping
    public List<Hero> getAllHeroes(@RequestParam(required = false) String name) {
        return this.heroService.getAllHeroes(name);
    }

    @GetMapping("/{id}")
    public Hero getHeroById(@PathVariable Integer id) {
        return this.heroService.getHeroById(id);
    }

    @PutMapping
    public Hero updateHero(@RequestBody Hero hero) {
        return this.heroService.updateHero(hero);
    }

    @PostMapping
    public Hero addHero(@RequestBody Hero hero) {
        return this.heroService.addHero(hero);
    }

    @DeleteMapping("/{id}")
    public void deleteHero(@PathVariable Integer id) {
        this.heroService.deleteHero(id);
    }
}
