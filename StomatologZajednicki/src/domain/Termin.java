/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package domain;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

/**
 *
 * @author Korisnik
 */
public class Termin extends AbstractDomainObject {

    private int terminID;
    private Date datumVreme;
    private String opis;
    private double ukupanIznos;
    private Pacijent pacijent;
    private Stomatolog stomatolog;
    private ArrayList<StavkaTermina> stavkeTermina;

    public Termin(int terminID, Date datumVreme, String opis, double ukupanIznos, 
            Pacijent pacijent, Stomatolog stomatolog, ArrayList<StavkaTermina> stavkeTermina) {
        this.terminID = terminID;
        this.datumVreme = datumVreme;
        this.opis = opis;
        this.ukupanIznos = ukupanIznos;
        this.pacijent = pacijent;
        this.stomatolog = stomatolog;
        this.stavkeTermina = stavkeTermina;
    }

    public Termin() {
        stavkeTermina = new ArrayList<>();
    }

    @Override
    public String nazivTabele() {
        return " Termin ";
    }

    @Override
    public String alijas() {
        return " t ";
    }

    @Override
    public String join() {
        return " JOIN STOMATOLOG S ON (S.STOMATOLOGID = T.STOMATOLOGID)\n"
                + "JOIN PACIJENT P ON (P.PACIJENTID = T.PACIJENTID)\n"
                + "JOIN MESTO M ON (M.MESTOID = P.MESTOID) ";
    }

    @Override
    public ArrayList<AbstractDomainObject> vratiListu(ResultSet rs) throws SQLException {
        ArrayList<AbstractDomainObject> lista = new ArrayList<>();

        while (rs.next()) {
            Stomatolog s = new Stomatolog(rs.getInt("StomatologID"),
                    rs.getString("s.Ime"), rs.getString("s.Prezime"),
                    rs.getString("Username"), rs.getString("Password"));

            Mesto m = new Mesto(rs.getInt("MestoID"),
                    rs.getString("m.naziv"));

            Pacijent p = new Pacijent(rs.getInt("pacijentID"), rs.getString("p.ime"),
                    rs.getString("p.prezime"), rs.getString("email"),
                    rs.getString("telefon"), m);

            Termin t = new Termin(rs.getInt("terminID"), rs.getTimestamp("datumVreme"),
                    rs.getString("opis"), rs.getDouble("ukupanIznos"), p, s, null);

            lista.add(t);
        }

        rs.close();
        return lista;
    }

    @Override
    public String koloneZaInsert() {
        return " (datumVreme, opis, ukupanIznos, pacijentID, stomatologID) ";
    }

    @Override
    public String vrednostiZaInsert() {
        return "'" + new Timestamp(datumVreme.getTime()) + "', '" + opis + "', "
                + " " + ukupanIznos + ", " + pacijent.getPacijentID() + ", "
                + stomatolog.getStomatologID();
    }

    @Override
    public String vrednostiZaUpdate() {
         SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    String datumString = sdf.format(datumVreme);

    return " datumVreme = '" + datumString + "', "
         + "opis = '" + opis + "', "
         + "ukupanIznos = " + ukupanIznos + " ";
    }

    @Override
    public String uslov() {
        return " terminID = " + terminID;
    }

    @Override
    public String uslovZaSelect() {
        if(pacijent != null){
            return " WHERE P.PACIJENTID = " + pacijent.getPacijentID();
        }
        return "";
    }

    public int getTerminID() {
        return terminID;
    }

    public void setTerminID(int terminID) {
        this.terminID = terminID;
    }

    public Date getDatumVreme() {
        return datumVreme;
    }

    public void setDatumVreme(Date datumVreme) {
        this.datumVreme = datumVreme;
    }

    public String getOpis() {
        return opis;
    }

    public void setOpis(String opis) {
        this.opis = opis;
    }

    public double getUkupanIznos() {
        return ukupanIznos;
    }

    public void setUkupanIznos(double ukupanIznos) {
        this.ukupanIznos = ukupanIznos;
    }

    public Pacijent getPacijent() {
        return pacijent;
    }

    public void setPacijent(Pacijent pacijent) {
        this.pacijent = pacijent;
    }

    public Stomatolog getStomatolog() {
        return stomatolog;
    }

    public void setStomatolog(Stomatolog stomatolog) {
        this.stomatolog = stomatolog;
    }

    public ArrayList<StavkaTermina> getStavkeTermina() {
        return stavkeTermina;
    }

    public void setStavkeTermina(ArrayList<StavkaTermina> stavkeTermina) {
        this.stavkeTermina = stavkeTermina;
    }

    @Override
    public String vrednostiZaKlasicanInsert() {
    String datumVreme = "CURRENT_TIMESTAMP"; 
    String opis = "";                         
    double ukupanIznos = 0;                  
    int pacijentID = 1;                       // mora postojati validan ID u tabeli pacijent
    int stomatologID = 1;                     // mora postojati validan ID u tabeli stomatolog

    // Kreiranje SQL stringa
    String insertVrednosti = datumVreme + ", '" 
                            + opis + "', "
                            + ukupanIznos + ", "
                            + pacijentID + ", "
                            + stomatologID;

    return insertVrednosti;
    }

}
