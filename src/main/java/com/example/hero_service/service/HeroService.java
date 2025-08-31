package com.example.hero_service.service;

import com.example.hero_service.model.Hero;
import com.example.hero_service.repository.HeroRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HeroService {
    private final HeroRepo HeroRep;

    public HeroService(HeroRepo heroRep) {
        this.HeroRep = heroRep;
    }


    public List<Hero> getAllHeroes(String name) {
        return this.HeroRep.findAll()
                .stream()
                .map(Hero -> new Hero(Hero.getId(), Hero.getName()))
                .toList();
    }

    public Hero getHeroById(Integer id) {
        return this.HeroRep.findById(id)
                .map(it -> new Hero(it.getId(), it.getName()))
                .orElseThrow();
    }

    public Hero updateHero(Hero hero) {
        this.HeroRep.findById(hero.getId())
                .map(it -> it.mapName(hero.getName()))
                .ifPresent(this.HeroRep::save);

        return hero;
    }

    public Hero addHero(Hero hero) {
        com.example.hero_service.entity.Hero entity = this.HeroRep.save(new com.example.hero_service.entity.Hero(hero.getName()));
        hero.setId(entity.getId());
        return hero;
    }

    public void deleteHero(Integer id) {
        this.HeroRep.deleteById(id);
    }
}
