/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package models;

import controller.ClientController;
import domain.Pacijent;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author Korisnik
 */
public class TableModelPacijenti extends AbstractTableModel implements Runnable {

    private ArrayList<Pacijent> lista;
    private String[] kolone = {"ID", "Ime", "Prezime", "Email", "Telefon", "Mesto"};
    private String parametar = "";
    private String parametar1 = "";
    private String parametar2 = "";

    public TableModelPacijenti() {
        try {
            lista = ClientController.getInstance().getAllPacijent();
        } catch (Exception ex) {
            Logger.getLogger(TableModelPacijenti.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    @Override
    public int getRowCount() {
        return lista.size();
    }

    @Override
    public int getColumnCount() {
        return kolone.length;
    }

    @Override
    public String getColumnName(int i) {
        return kolone[i];
    }

    @Override
    public Object getValueAt(int row, int column) {
        Pacijent p = lista.get(row);

        switch (column) {
            case 0:
                return p.getPacijentID();
            case 1:
                return p.getIme();
            case 2:
                return p.getPrezime();
            case 3:
                return p.getEmail();
            case 4:
                return p.getTelefon();
            case 5:
                return p.getMesto();

            default:
                return null;
        }
    }

    public Pacijent getSelectedPacijent(int row) {
        return lista.get(row);
    }

    @Override
    public void run() {
        try {
            while (!Thread.currentThread().isInterrupted()) {
                Thread.sleep(4000);
                refreshTable();
            }
        } catch (InterruptedException ex) {
            Logger.getLogger(TableModelPacijenti.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public void setParametar(String parametar1,String parametar2) {
        this.parametar1 = parametar1;
        this.parametar2=parametar2;
        refreshTable();
    }

    public void refreshTable() {
        boolean imeiprezime=false;
        try {
            lista = ClientController.getInstance().getAllPacijent();
            if (!parametar1.equals("")) {
                if(parametar1.split(" ").length>1)
                    imeiprezime=true;
                
                ArrayList<Pacijent> novaLista = new ArrayList<>();
                for (Pacijent p : lista) {
                    if(imeiprezime){
                    if (parametar1.toLowerCase().contains(p.getIme().toLowerCase())
                            && parametar1.toLowerCase().contains(p.getPrezime().toLowerCase())) {
                        novaLista.add(p);
                    }}
                    else{
                    if (parametar1.toLowerCase().contains(p.getIme().toLowerCase())
                            || parametar1.toLowerCase().contains(p.getPrezime().toLowerCase())) {
                        novaLista.add(p);
                    }
                    }
                }
                lista = novaLista;
                
            }ArrayList<Pacijent> nova = new ArrayList<>();
                if(!parametar2.equals("")){
                 for (Pacijent p : lista){
                 if(parametar2.toLowerCase().contains(p.getMesto().getNaziv().toLowerCase()))
                     nova.add(p);
                }lista=nova;}
               
                System.out.println(lista);
            fireTableDataChanged();

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

}
