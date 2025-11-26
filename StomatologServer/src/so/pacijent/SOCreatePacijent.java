/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so.pacijent;

import db.DBBroker;
import domain.AbstractDomainObject;
import domain.Pacijent;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import so.AbstractSO;

/**
 *
 * @author Korisnik
 */
public class SOCreatePacijent extends AbstractSO {
private Pacijent pacijent;
    @Override
    protected void validate(AbstractDomainObject ado) throws Exception {
        if (!(ado instanceof Pacijent)) {
            throw new Exception("Prosleđeni objekat nije instanca klase Pacijent!");
        }
    }

    @Override
    protected void execute(AbstractDomainObject ado) throws Exception {
         PreparedStatement ps =  DBBroker.getInstance().klasicniInsert(ado);
         ResultSet rs = ps.getGeneratedKeys();
    int pacijentID = 0;
    if (rs.next()) {
    pacijentID = rs.getInt(1); 
    pacijent=new Pacijent();
    pacijent.setPacijentID(pacijentID);
    }}

    public Pacijent getPacijent() {
        return pacijent;
    }

    public void setPacijent(Pacijent pacijent) {
        this.pacijent = pacijent;
    }
    
}
