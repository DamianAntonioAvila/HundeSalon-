package com.mycompany.hundesalon.logic;

import java.io.Serializable;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToOne;


@Entity



public class Fellnase implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long num_kunde;

    private String name;
    private String Rasse;
    private String Farbe;
    private String allergisch;
    private String besondere_pflege;
    private String bemerkungen;

    @OneToOne
    private Besitzer einBesitzer;

    public Fellnase() {
    }

    public Fellnase(Long num_kunde, String name, String Rasse, String Farbe, String allergisch,
                     String besondere_pflege, String bemerkungen, Besitzer einBesitzer) {
        this.num_kunde = num_kunde;
        this.name = name;
        this.Rasse = Rasse;
        this.Farbe = Farbe;
        this.allergisch = allergisch;
        this.besondere_pflege = besondere_pflege;
        this.bemerkungen = bemerkungen;
        this.einBesitzer = einBesitzer;
    }

    public Long getNum_kunde() {
        return num_kunde;
    }

    public void setNum_kunde(Long num_kunde) {
        this.num_kunde = num_kunde;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRasse() {
        return Rasse;
    }

    public void setRasse(String Rasse) {
        this.Rasse = Rasse;
    }

    public String getFarbe() {
        return Farbe;
    }

    public void setFarbe(String Farbe) {
        this.Farbe = Farbe;
    }

    public String getAllergisch() {
        return allergisch;
    }

    public void setAllergisch(String allergisch) {
        this.allergisch = allergisch;
    }

    public String getBesondere_pflege() {
        return besondere_pflege;
    }

    public void setBesondere_pflege(String besondere_pflege) {
        this.besondere_pflege = besondere_pflege;
    }

    public String getBemerkungen() {
        return bemerkungen;
    }

    public void setBemerkungen(String bemerkungen) {
        this.bemerkungen = bemerkungen;
    }

    public Besitzer getEinBesitzer() {
        return einBesitzer;
    }

    public void setEinBesitzer(Besitzer einBesitzer) {
        this.einBesitzer = einBesitzer;
    }
}
