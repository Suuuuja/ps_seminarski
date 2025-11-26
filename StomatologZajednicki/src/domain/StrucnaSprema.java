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
public class StrucnaSprema extends AbstractDomainObject {

    private int SSID;
    private String naziv;
    
    public StrucnaSprema(int mestoID, String naziv) {
        this.SSID = mestoID;
        this.naziv = naziv;
    }
    public StrucnaSprema() {
    }

    @Override
    public String nazivTabele() {
        return " StrucnaSprema ";
    }
@Override
    public String toString() {
        return naziv;
    }
    @Override
    public String alijas() {
        return " ss ";
    }

    @Override
    public String join() {
        return "";
    }

    @Override
    public ArrayList<AbstractDomainObject> vratiListu(ResultSet rs) throws SQLException {
        ArrayList<AbstractDomainObject> lista = new ArrayList<>();

        while (rs.next()) {
            StrucnaSprema ss = new StrucnaSprema(rs.getInt("SSID"),
                    rs.getString("ss.naziv"));

            lista.add(ss);
        }

        rs.close();
        return lista;
    }

    @Override
    public String koloneZaInsert() {
        return " (naziv) ";
    }

    @Override
    public String vrednostiZaInsert() {
        return "'" + naziv + "'";
    }

    @Override
    public String vrednostiZaUpdate() {
        return " naziv = '" + naziv + "' ";
    }

    @Override
    public String uslov() {
        return " SSID = " + SSID;
    }

    @Override
    public String uslovZaSelect() {
        return "";
    }

    public int getSSID() {
        return SSID;
    }

    public void setSSID(int SSID) {
        this.SSID = SSID;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    @Override
    public String vrednostiZaKlasicanInsert() {
return "na";
    }

}
