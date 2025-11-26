/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controller;

import domain.Mesto;
import domain.Pacijent;
import domain.StavkaTermina;
import domain.Stomatolog;
import domain.Termin;
import domain.Usluga;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import so.login.SOLogin;
import so.mesto.SOGetAllMesto;
import so.pacijent.SOAddPacijent;
import so.pacijent.SOCreatePacijent;
import so.pacijent.SODeletePacijent;
import so.pacijent.SOGetAllPacijent;
import so.pacijent.SOUpdatePacijent;
import so.termin.SOAddTermin;
import so.termin.SOCreateTermin;
import so.termin.SODeleteTermin;
import so.termin.SOGetAllTermin;
import so.termin.SOGetStavkeTermin;
import so.termin.SOUpdateTermin;
import so.usluga.SOAddUsluga;
import so.usluga.SODeleteUsluga;
import so.usluga.SOGetAllUsluga;
import so.usluga.SOUpdateUsluga;

/**
 *
 * @author Korisnik
 */
public class ServerController {

    private static ServerController instance;
    private ArrayList<Stomatolog> ulogovaniStomatolozi = new ArrayList<>();
private int idNovogPacijenta=1;
private int idNovogTermina=1;
    public int getIdNovogPacijenta() {
        return idNovogPacijenta;
    }

    public int getIdNovogTermina() {
        return idNovogTermina;
    }

    public void setIdNovogTermina(int idNovogTermina) {
        this.idNovogTermina = idNovogTermina;
    }

    private ServerController() {
    }

    public static ServerController getInstance() {
        if (instance == null) {
            instance = new ServerController();
        }
        return instance;
    }

    public ArrayList<Stomatolog> getUlogovaniStomatolozi() {
        return ulogovaniStomatolozi;
    }

    public void setUlogovaniStomatolozi(ArrayList<Stomatolog> ulogovaniStomatolozi) {
        this.ulogovaniStomatolozi = ulogovaniStomatolozi;
    }

    public Stomatolog login(Stomatolog stomatolog) throws Exception {
        SOLogin so = new SOLogin();
        so.templateExecute(stomatolog);
        return so.getUlogovani();
    }

    public void addPacijent(Pacijent pacijent) throws Exception {
        (new SOAddPacijent()).templateExecute(pacijent);
    }

    public void addTermin(Termin termin) throws Exception {
        (new SOAddTermin()).templateExecute(termin);
    }

    public void deletePacijent(Pacijent pacijent) throws Exception {
        (new SODeletePacijent()).templateExecute(pacijent);
    }

    public void deleteTermin(Termin termin) throws Exception {
        (new SODeleteTermin()).templateExecute(termin);
    }

    public void updatePacijent(Pacijent pacijent) throws Exception {
        (new SOUpdatePacijent()).templateExecute(pacijent);
    }

    public void updateTermin(Termin termin) throws Exception {
        (new SOUpdateTermin()).templateExecute(termin);
    }

    public ArrayList<Pacijent> getAllPacijent() throws Exception {
        SOGetAllPacijent so = new SOGetAllPacijent();
        so.templateExecute(new Pacijent());
        return so.getLista();
    }

    public ArrayList<Termin> getAllTermin(Pacijent p) throws Exception {
    
    SOGetAllTermin so = new SOGetAllTermin();
    
    Termin t = new Termin();
    t.setPacijent(p);
    so.templateExecute(t);
    ArrayList<Termin> termini = so.getLista();
    for (Termin termin : termini) {
        SOGetStavkeTermin soStavke = new SOGetStavkeTermin();
        soStavke.templateExecute(termin);
        termin.setStavkeTermina(soStavke.getLista());
    }

    return termini;
    }

    public ArrayList<Mesto> getAllMesto() throws Exception {
        SOGetAllMesto so = new SOGetAllMesto();
        so.templateExecute(new Mesto());
        return so.getLista();
    }

    

    public void logout(Stomatolog ulogovani) {
        ulogovaniStomatolozi.remove(ulogovani);
     
    }

    public void addUsluga(Usluga usluga) throws Exception {
        new SOAddUsluga().templateExecute(usluga);
    }

    public Object getAllUsluga() throws Exception {
        SOGetAllUsluga so = new SOGetAllUsluga();
        so.templateExecute(new Usluga());
        return so.getLista();
    }

    public void deleteUsluga(Usluga usluga) throws Exception {
        new SODeleteUsluga().templateExecute(usluga);
    }

    public void updateUsluga(Usluga usluga) throws Exception {
        new SOUpdateUsluga().templateExecute(usluga);
    }

    public void createPacijent() throws Exception {
        SOCreatePacijent so=new SOCreatePacijent();
        so.templateExecute(new Pacijent());
        idNovogPacijenta=so.getPacijent().getPacijentID();
    }

    public void createTermin() throws Exception {
        SOCreateTermin so=new SOCreateTermin();
        so.templateExecute(new Termin());
        idNovogTermina=so.getTermin().getTerminID();
    }

}
