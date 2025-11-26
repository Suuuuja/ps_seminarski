/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

import controller.ClientController;
import domain.Pacijent;

import domain.Usluga;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author Korisnik
 */
public class TableModelUsluge extends AbstractTableModel implements Runnable{
private ArrayList<Usluga> lista;
    private String[] kolone = {"Naziv", "Opis", "Cena"};
    private String parametar = "";
    public TableModelUsluge() {
        try {
            lista = ClientController.getInstance().getAllUsluga();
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
    public Object getValueAt(int rowIndex, int columnIndex) {
         Usluga u = lista.get(rowIndex);

        switch (columnIndex) {
            case 0:
                return u.getNaziv();
            case 1:
                return u.getOpis();
            case 2:
                return u.getCena();

            default:
                return null;
        }
    }

    @Override
    public String getColumnName(int column) {
        return kolone[column];
    }

    @Override
    public void run() {
        try {
            while (!Thread.currentThread().isInterrupted()) {
                Thread.sleep(10000);
                refreshTable();
            }
        } catch (InterruptedException ex) {
            Logger.getLogger(TableModelPacijenti.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public void setParametar(String parametar) {
        this.parametar = parametar;
    }

    public void refreshTable() {
         try {
            lista = ClientController.getInstance().getAllUsluga();
            if (!parametar.equals("")) {
                ArrayList<Usluga> novaLista = new ArrayList<>();
                for (Usluga u : lista) {
                    if (u.getNaziv().toLowerCase().contains(parametar.toLowerCase()))
           {
                        novaLista.add(u);
                    }
                }
                lista = novaLista;
            }

            fireTableDataChanged();

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public ArrayList<Usluga> getLista() {
        return lista;
    }
    
}
