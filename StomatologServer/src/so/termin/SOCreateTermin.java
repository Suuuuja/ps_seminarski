/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so.termin;

import db.DBBroker;
import domain.AbstractDomainObject;
import domain.Termin;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import so.AbstractSO;

/**
 *
 * @author Korisnik
 */
public class SOCreateTermin extends AbstractSO {
 private Termin termin;
    @Override
    protected void validate(AbstractDomainObject ado) throws Exception {
         if (!(ado instanceof Termin)) {
            throw new Exception("Prosleđeni objekat nije instanca klase Termin!");
        }
    }

    public Termin getTermin() {
        return termin;
    }

    public void setTermin(Termin termin) {
        this.termin = termin;
    }

    @Override
    protected void execute(AbstractDomainObject ado) throws Exception {
          // Ubacujemo red sa praznim vrednostima u bazu
        PreparedStatement ps = DBBroker.getInstance().klasicniInsert(ado); // koristi tvoj klasicniInsert

        // Uzimamo auto-generisani ID
        ResultSet rs = ps.getGeneratedKeys();
        int terminID = 0;
        if (rs.next()) {
            terminID = rs.getInt(1);

        }
        termin=new Termin();
        termin.setTerminID(terminID);
    }
    
}
