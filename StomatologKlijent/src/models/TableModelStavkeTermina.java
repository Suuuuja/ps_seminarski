/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package models;

import controller.ClientController;
import domain.StavkaTermina;
import domain.Termin;
import domain.Usluga;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author Korisnik
 */
public class TableModelStavkeTermina extends AbstractTableModel {

    private ArrayList<StavkaTermina> lista;
    private String[] kolone = {"Rb", "Usluga", "Iznos"};
    private int rb;

    public TableModelStavkeTermina() {
        lista = new ArrayList<>();
    }

    public TableModelStavkeTermina(ArrayList<StavkaTermina> stavkeTermina) {
        lista = stavkeTermina;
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
        StavkaTermina st = lista.get(row);

        switch (column) {
            case 0:
                return st.getRb();
            case 1:
                return st.getUsluga().getNaziv();
            case 2:
                return st.getIznos() + "din";

            default:
                return null;
        }
    }

    public void dodajStavku(StavkaTermina st) {
        rb = lista.size();
        st.setRb(++rb);
        lista.add(st);
        fireTableDataChanged();
    }

    public void obrisiStavku(int row) {
        lista.remove(row);

        rb = 0;
        for (StavkaTermina stavkaTermina : lista) {
            stavkaTermina.setRb(++rb);
        }

        fireTableDataChanged();
    }

    public boolean postojiUsluga(Usluga u) {
        for (StavkaTermina stavkaTermina : lista) {
            if (stavkaTermina.getUsluga().getUslugaID() == u.getUslugaID()) {
                return true;
            }
        }
        return false;
    }

    public double vratiUkupanIznos() {
        double ukupanIznos = 0;

        for (StavkaTermina stavkaTermina : lista) {
            ukupanIznos += stavkaTermina.getIznos();
        }

        return ukupanIznos;
    }

    public ArrayList<StavkaTermina> getLista() {
        return lista;
    }

}
