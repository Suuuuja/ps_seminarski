/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package models;

import db.DBBroker;
import domain.PacijentTermin;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author Korisnik
 */
public class TableModelPacijentTermin extends AbstractTableModel implements Runnable {

    private ArrayList<PacijentTermin> lista;
    private String[] kolone = {"Pacijent", "Ukupno termina"};

    public TableModelPacijentTermin() {
        try {
//            lista = DBBroker.getInstance().vratiPacijentTermin();
        } catch (Exception ex) {
            Logger.getLogger(TableModelPacijentTermin.class.getName()).log(Level.SEVERE, null, ex);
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
        PacijentTermin pt = lista.get(row);

        switch (column) {
            case 0:
                return pt.getPacijent();
            case 1:
                return pt.getUkupnoTermina();

            default:
                return null;
        }
    }

    @Override
    public void run() {
        try {
            while (!Thread.currentThread().isInterrupted()) {
               // lista = DBBroker.getInstance().vratiPacijentTermin();
                Thread.sleep(3000);
            }
        } catch (Exception ex) {
            Logger.getLogger(TableModelPacijentTermin.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

}
