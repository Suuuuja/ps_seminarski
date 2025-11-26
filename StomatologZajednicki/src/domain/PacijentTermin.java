/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package domain;

import java.io.Serializable;

/**
 *
 * @author Korisnik
 */
public class PacijentTermin implements Serializable {
    
    private String pacijent;
    private int ukupnoTermina;

    public PacijentTermin(String pacijent, int ukupnoTermina) {
        this.pacijent = pacijent;
        this.ukupnoTermina = ukupnoTermina;
    }

    public PacijentTermin() {
    }

    public String getPacijent() {
        return pacijent;
    }

    public void setPacijent(String pacijent) {
        this.pacijent = pacijent;
    }

    public int getUkupnoTermina() {
        return ukupnoTermina;
    }

    public void setUkupnoTermina(int ukupnoTermina) {
        this.ukupnoTermina = ukupnoTermina;
    }
    
}
