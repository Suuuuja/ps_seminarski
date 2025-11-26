/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package domain;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;

/**
 *
 * @author Korisnik
 */
public class StomSS extends AbstractDomainObject {

    private StrucnaSprema strucnaSprema;
    private Stomatolog stomatolog;
    private Date datumIzdavanja;
    private Date datumIsteka;

    public StomSS(StrucnaSprema strucnaSprema, Stomatolog stomatolog, Date datumIzdavanja, Date datumIsteka) {
        this.strucnaSprema = strucnaSprema;
        this.stomatolog = stomatolog;
        this.datumIzdavanja = datumIzdavanja;
        this.datumIsteka = datumIsteka;
    }

    public StomSS() {
    }

    @Override
    public String nazivTabele() {
        return " StomSS ";
    }

    @Override
    public String alijas() {
        return " sss ";
    }

    @Override
    public String join() {
        return " JOIN STOMATOLOG S ON (S.STOMATOLOGID = SSS.STOMATOLOGID)\n"
                + "JOIN STRUCNASPREMA SS ON (SS.SSID = SSS.SSID) ";
    }

    @Override
    public ArrayList<AbstractDomainObject> vratiListu(ResultSet rs) throws SQLException {
        ArrayList<AbstractDomainObject> lista = new ArrayList<>();

        while (rs.next()) {
            Stomatolog s = new Stomatolog(rs.getInt("StomatologID"),
                    rs.getString("Ime"), rs.getString("Prezime"),
                    rs.getString("Username"), rs.getString("Password"));
            
            StrucnaSprema ss = new StrucnaSprema(rs.getInt("SSID"),
                    rs.getString("ss.naziv"));

            StomSS sss = new StomSS(ss, s, rs.getDate("datumIzdavanja"), rs.getDate("datumIsteka"));

            lista.add(sss);
        }

        rs.close();
        return lista;
    }

    @Override
    public String koloneZaInsert() {
        return " (SSID, StomatologID, datumIzdavanja, datumIsteka) ";
    }

    @Override
    public String vrednostiZaInsert() {
        return "'" + strucnaSprema.getSSID() + "', '" + stomatolog.getStomatologID() + "', "
                + "'" + new java.sql.Date(datumIzdavanja.getTime()) + "', "
                + "'" + new java.sql.Date(datumIsteka.getTime()) + "'";
    }

    @Override
    public String vrednostiZaUpdate() {
        return "";
    }

    @Override
    public String uslov() {
        return " stomatologID = " + stomatolog.getStomatologID();
    }

    @Override
    public String uslovZaSelect() {
        return "";
    }

    public StrucnaSprema getStrucnaSprema() {
        return strucnaSprema;
    }

    public void setStrucnaSprema(StrucnaSprema strucnaSprema) {
        this.strucnaSprema = strucnaSprema;
    }

    public Stomatolog getStomatolog() {
        return stomatolog;
    }

    public void setStomatolog(Stomatolog stomatolog) {
        this.stomatolog = stomatolog;
    }

    public Date getDatumIzdavanja() {
        return datumIzdavanja;
    }

    public void setDatumIzdavanja(Date datumIzdavanja) {
        this.datumIzdavanja = datumIzdavanja;
    }

    public Date getDatumIsteka() {
        return datumIsteka;
    }

    public void setDatumIsteka(Date datumIsteka) {
        this.datumIsteka = datumIsteka;
    }

    @Override
    public String vrednostiZaKlasicanInsert() {
    return "na";
    }

}
