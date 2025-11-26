/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package domain;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

/**
 *
 * @author Korisnik
 */
public class Pacijent extends AbstractDomainObject {

    private int pacijentID;
    private String ime;
    private String prezime;
    private String email;
    private String telefon;
    private Mesto mesto;

    public Pacijent(int pacijentID, String ime, String prezime, String email, String telefon, Mesto mesto) {
        this.pacijentID = pacijentID;
        this.ime = ime;
        this.prezime = prezime;
        this.email = email;
        this.telefon = telefon;
        this.mesto = mesto;
    }

    public Pacijent() {
    }

    @Override
    public String toString() {
        return ime + " " + prezime + " (Email: " + email + ")";
    }

    @Override
    public String nazivTabele() {
        return " Pacijent ";
    }

    @Override
    public String alijas() {
        return " p ";
    }

    @Override
    public String join() {
        return " JOIN MESTO M ON (M.MESTOID = P.MESTOID) ";
    }

    @Override
    public ArrayList<AbstractDomainObject> vratiListu(ResultSet rs) throws SQLException {
        ArrayList<AbstractDomainObject> lista = new ArrayList<>();

        while (rs.next()) {
            Mesto m = new Mesto(rs.getInt("MestoID"),
                    rs.getString("m.naziv"));

            Pacijent p = new Pacijent(rs.getInt("pacijentID"), rs.getString("p.ime"),
                    rs.getString("p.prezime"), rs.getString("email"),
                    rs.getString("telefon"), m);

            lista.add(p);
        }

        rs.close();
        return lista;
    }

    @Override
    public String koloneZaInsert() {
        return " (Ime, Prezime, email, telefon, mestoID) ";
    }

    @Override
    public String vrednostiZaInsert() {
        return "'" + ime + "', '" + prezime + "', "
                + "'" + email + "', '" + telefon + "', " + mesto.getMestoID();
    }

    @Override
    public String vrednostiZaUpdate() {
        return " Ime = '" + ime + "', Prezime = '" + prezime + "', "
                + "email = '" + email + "', telefon = '" + telefon + "', "
                + "mestoID = " + mesto.getMestoID();
    }

    @Override
    public String uslov() {
        return " pacijentID = " + pacijentID;
    }

    @Override
    public String uslovZaSelect() {
        return "";
    }

    public int getPacijentID() {
        return pacijentID;
    }

    public void setPacijentID(int pacijentID) {
        this.pacijentID = pacijentID;
    }

    public String getIme() {
        return ime;
    }

    public void setIme(String ime) {
        this.ime = ime;
    }

    public String getPrezime() {
        return prezime;
    }

    public void setPrezime(String prezime) {
        this.prezime = prezime;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefon() {
        return telefon;
    }

    public void setTelefon(String telefon) {
        this.telefon = telefon;
    }

    public Mesto getMesto() {
        return mesto;
    }

    public void setMesto(Mesto mesto) {
        this.mesto = mesto;
    }

    @Override
    public String vrednostiZaKlasicanInsert() {
     String ime = "''";        
    String prezime = "''";    
    String email = "''";      
    String telefon = "''";    
    String mestoId = "1";     

    String insertString = "'" + ime + "', " 
                        + "'" + prezime + "', "
                        + "'" + email + "', "
                        + "'" + telefon + "', "
                        + mestoId;

    return insertString;
    }

}
