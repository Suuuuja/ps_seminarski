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
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import session.Session;
import transfer.Request;
import transfer.Response;
import transfer.util.ResponseStatus;
import transfer.util.Operation;

/**
 *
 * @author Korisnik
 */
public class ClientController {

    private static ClientController instance;
int idNovogPacijenta=1;
int idNovogTermina=1;
    private ClientController() {
    }

    public static ClientController getInstance() {
        if (instance == null) {
            instance = new ClientController();
        }
        return instance;
    }

    public Stomatolog login(Stomatolog stomatolog) throws Exception {
        return (Stomatolog) sendRequest(Operation.LOGIN, stomatolog);
    }

    public void logout(Stomatolog ulogovani) throws Exception {
        sendRequest(Operation.LOGOUT, ulogovani);
    }

    public void addPacijent(Pacijent pacijent) throws Exception {
        sendRequest(Operation.ADD_PACIJENT, pacijent);
    }

    public void addTermin(Termin termin) throws Exception {
        sendRequest(Operation.ADD_TERMIN, termin);
    }

    public void deletePacijent(Pacijent pacijent) throws Exception {
        sendRequest(Operation.DELETE_PACIJENT, pacijent);
    }

    public void deleteTermin(Termin termin) throws Exception {
        sendRequest(Operation.DELETE_TERMIN, termin);
    }

    public void updatePacijent(Pacijent pacijent) throws Exception {
        sendRequest(Operation.UPDATE_PACIJENT, pacijent);
    }

    public void updateTermin(Termin termin) throws Exception {
        sendRequest(Operation.UPDATE_TERMIN, termin);
    }

    public ArrayList<Pacijent> getAllPacijent() throws Exception {
        return (ArrayList<Pacijent>) sendRequest(Operation.GET_ALL_PACIJENT, null);
    }

    public ArrayList<Termin> getAllTermin(Pacijent p) throws Exception {
        return (ArrayList<Termin>) sendRequest(Operation.GET_ALL_TERMIN, p);
    }

    public ArrayList<Mesto> getAllMesto() throws Exception {
        return (ArrayList<Mesto>) sendRequest(Operation.GET_ALL_MESTO, null);
    }

    public ArrayList<StavkaTermina> getAllStavkaTermina(Termin t) throws Exception {
        return (ArrayList<StavkaTermina>) sendRequest(Operation.GET_ALL_STAVKA_TERMINA, t);
    }

    private Object sendRequest(int operation, Object data) throws Exception {
        Request request = new Request(operation, data);

        ObjectOutputStream out = new ObjectOutputStream(Session.getInstance().getSocket().getOutputStream());
        out.writeObject(request);

        ObjectInputStream in = new ObjectInputStream(Session.getInstance().getSocket().getInputStream());
        Response response = (Response) in.readObject();

        if (response.getResponseStatus().equals(ResponseStatus.Error)) {
            throw response.getException();
        } else {
            return response.getData();
        }

    }

    public void addUsluga(Usluga usluga) throws Exception {
        sendRequest(Operation.ADD_USLUGA,usluga);
    }

    public ArrayList<Usluga> getAllUsluga() throws Exception {
        return (ArrayList<Usluga>) sendRequest(Operation.GET_ALL_USLUGA,null);
    }

    public void deleteUsluga(Usluga u) throws Exception {
        sendRequest(Operation.DELETE_USLUGA,u);
    }

    public void updateUsluga(Usluga u) throws Exception {
        sendRequest(Operation.UPDATE_USLUGA,u);
    }

    public ArrayList<StavkaTermina> getAllStavkaTerminaUsluge(Usluga usluga) throws Exception {
        return (ArrayList<StavkaTermina>) sendRequest(Operation.GET_ALL_STAVKA_TERMINA, usluga);
    }

    public void createPacijent() throws Exception {
       idNovogPacijenta= (int) sendRequest(Operation.CREATE_PACIJENT,null);
        
    }
public void createTermin() throws Exception {
        idNovogTermina= (int) sendRequest(Operation.CREATE_TERMIN,null);
    }
    public int getIdNovogPacijenta() {
        return idNovogPacijenta;
    }

    public void setIdNovogPacijenta(int idNovogPacijenta) {
        this.idNovogPacijenta = idNovogPacijenta;
    }

    

    public int getIdNovogTermina() {
        return idNovogTermina;
    }

    public void setIdNovogTermina(int idNovogTermina) {
        this.idNovogTermina = idNovogTermina;
    }

}
