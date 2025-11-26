/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package so.pacijent;

import db.DBBroker;
import domain.AbstractDomainObject;
import domain.Pacijent;
import java.util.ArrayList;
import so.AbstractSO;

/**
 *
 * @author Korisnik
 */
public class SOUpdatePacijent extends AbstractSO {

    @Override
    protected void validate(AbstractDomainObject ado) throws Exception {
        if (!(ado instanceof Pacijent)) {
            throw new Exception("Prosledjeni objekat nije instanca klase Pacijent!");
        }

        Pacijent noviPacijent = (Pacijent) ado;

        ArrayList<Pacijent> pacijenti = (ArrayList<Pacijent>) (ArrayList<?>) DBBroker.getInstance().select(ado);

        for (Pacijent pacijent : pacijenti) {
            if (pacijent.getPacijentID() != noviPacijent.getPacijentID()) {
                if (pacijent.getEmail().equals(noviPacijent.getEmail())) {
                    throw new Exception("Pacijent sa tim emailom vec postoji!");
                }
                if (pacijent.getTelefon().equals(noviPacijent.getTelefon())) {
                    throw new Exception("Pacijent sa tim brojem telefona vec postoji!");
                }
            }
        }

    }

    @Override
    protected void execute(AbstractDomainObject ado) throws Exception {
        DBBroker.getInstance().update(ado);
    }

}
