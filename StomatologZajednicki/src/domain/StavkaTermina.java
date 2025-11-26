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
public class StavkaTermina extends AbstractDomainObject {

    private Termin termin;
    private int rb;
    private double iznos;
    private Usluga usluga;

    public StavkaTermina(Termin termin, int rb, double iznos, Usluga usluga) {
        this.termin = termin;
        this.rb = rb;
        this.iznos = iznos;
        this.usluga = usluga;
    }

    public StavkaTermina() {
    }

    @Override
    public String nazivTabele() {
        return " StavkaTermina ";
    }

    @Override
    public String alijas() {
        return " st ";
    }

    @Override
    public String join() {
        return " JOIN USLUGA U ON (U.USLUGAID = ST.USLUGAID)\n"
                + "JOIN TERMIN T ON (T.TERMINID = ST.TERMINID)\n"
                + "JOIN STOMATOLOG S ON (S.STOMATOLOGID = T.STOMATOLOGID)\n"
                + "JOIN PACIJENT P ON (P.PACIJENTID = T.PACIJENTID)\n"
                + "JOIN MESTO M ON (M.MESTOID = P.MESTOID)";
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

            Usluga u = new Usluga(rs.getInt("UslugaID"),
                    rs.getString("u.Naziv"), rs.getString("u.Opis"),
                    rs.getDouble("u.Cena"));

            StavkaTermina st = new StavkaTermina(t, rs.getInt("rb"), rs.getDouble("iznos"), u);

            lista.add(st);
        }

        rs.close();
        return lista;
    }

    @Override
    public String koloneZaInsert() {
        return " (terminID, rb, iznos, uslugaID) ";
    }

    @Override
    public String vrednostiZaInsert() {
        return " " + termin.getTerminID() + ", " + rb + ", "
                + " " + iznos + ", " + usluga.getUslugaID() + " ";
    }

    @Override
    public String vrednostiZaUpdate() {
        return "";
    }

    @Override
    public String uslov() {
        return " terminID = " + termin.getTerminID();
    }

    @Override
    public String uslovZaSelect() {
        if (termin != null) {
            return " WHERE T.TERMINID = " + termin.getTerminID();
        }
        return " WHERE U.USLUGAID = " + usluga.getUslugaID();
    }

    public Termin getTermin() {
        return termin;
    }

    public void setTermin(Termin termin) {
        this.termin = termin;
    }

    public int getRb() {
        return rb;
    }

    public void setRb(int rb) {
        this.rb = rb;
    }

    public double getIznos() {
        return iznos;
    }

    public void setIznos(double iznos) {
        this.iznos = iznos;
    }

    public Usluga getUsluga() {
        return usluga;
    }

    public void setUsluga(Usluga usluga) {
        this.usluga = usluga;
    }

    @Override
    public String vrednostiZaKlasicanInsert() {
          return "na";
    }

}
