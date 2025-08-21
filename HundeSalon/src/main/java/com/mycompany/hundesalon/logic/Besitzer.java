package com.mycompany.hundesalon.logic;

import java.io.Serializable;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class Besitzer implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_besitzer;

    private String name;
    private String handyBesitzer;

    public Besitzer() {
    }

    public Besitzer(Long id_besitzer, String name, String handyBesitzer) {
        this.id_besitzer = id_besitzer;
        this.name = name;
        this.handyBesitzer = handyBesitzer;
    }

    public Long getId_besitzer() {
        return id_besitzer;
    }

    public void setId_besitzer(Long id_besitzer) {
        this.id_besitzer = id_besitzer;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getHandyBesitzer() {
        return handyBesitzer;
    }

    public void setHandyBesitzer(String handyBesitzer) {
        this.handyBesitzer = handyBesitzer;
    }
}
