/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so.termin;

import db.DBBroker;
import domain.AbstractDomainObject;
import domain.StavkaTermina;
import domain.Termin;
import java.util.ArrayList;
import so.AbstractSO;

/**
 *
 * @author Korisnik
 */
public class SOGetStavkeTermin extends AbstractSO {
private ArrayList<StavkaTermina> lista;
    @Override
    protected void validate(AbstractDomainObject ado) throws Exception {
         if (!(ado instanceof Termin)) {
            throw new Exception("Prosleđeni objekat nije instanca klase Termin!");
        }
    }

    @Override
    protected void execute(AbstractDomainObject ado) throws Exception {
         Termin termin = (Termin) ado;

        StavkaTermina stavka = new StavkaTermina();
        stavka.setTermin(termin);

        ArrayList<AbstractDomainObject> stavke = DBBroker.getInstance().select(stavka);
        lista = (ArrayList<StavkaTermina>) (ArrayList<?>) stavke;
    }
      public ArrayList<StavkaTermina> getLista() {
        return lista;
    }
}
