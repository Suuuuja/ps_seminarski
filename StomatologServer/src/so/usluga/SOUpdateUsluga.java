/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so.usluga;

import db.DBBroker;
import domain.AbstractDomainObject;
import domain.Usluga;
import java.util.ArrayList;
import so.AbstractSO;

/**
 *
 * @author Korisnik
 */
public class SOUpdateUsluga extends AbstractSO {

    @Override
    protected void validate(AbstractDomainObject ado) throws Exception {
          if (!(ado instanceof Usluga)) {
            throw new Exception("Prosledjeni objekat nije instanca klase Usluga!");
        }

        Usluga novaUsluga = (Usluga) ado;

        ArrayList<Usluga> usluge = (ArrayList<Usluga>) (ArrayList<?>) DBBroker.getInstance().select(ado);

        for (Usluga usluga : usluge) {
            if (usluga.getNaziv().equals(novaUsluga.getNaziv()) && usluga.getUslugaID() != novaUsluga.getUslugaID()) {
                throw new Exception("Ta usluga vec postoji");
            }
        }
    }

    @Override
    protected void execute(AbstractDomainObject ado) throws Exception {
        DBBroker.getInstance().update(ado);
    }
    
}
