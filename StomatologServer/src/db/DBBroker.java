/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package db;

import domain.AbstractDomainObject;
import domain.PacijentTermin;
import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Properties;

/**
 *
 * @author Korisnik
 */
public class DBBroker {

    private static DBBroker instance;
    private Connection connection;

    private DBBroker() {
        try {
            Properties properties = new Properties();
            properties.load(new FileInputStream("dbconfig.properties"));
            String url = properties.getProperty("url");
            String username = properties.getProperty("username");
            String password = properties.getProperty("password");
            connection = DriverManager.getConnection(url, username, password);
            connection.setAutoCommit(false);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public Connection getConnection() {
        return connection;
    }

    public static DBBroker getInstance() {
        if (instance == null) {
            instance = new DBBroker();
        }
        return instance;
    }

    public ArrayList<AbstractDomainObject> select(AbstractDomainObject ado) throws SQLException {
        String upit = "SELECT * FROM " + ado.nazivTabele() + " " + ado.alijas()
                + " " + ado.join() + " " + ado.uslovZaSelect();
        System.out.println(upit);
        Statement s = connection.createStatement();
        ResultSet rs = s.executeQuery(upit);
        return ado.vratiListu(rs);
    }

    public PreparedStatement insert(AbstractDomainObject ado) throws SQLException {
        String naredba = "INSERT INTO " + ado.nazivTabele() + " "
                + ado.koloneZaInsert() + " VALUES(" + ado.vrednostiZaInsert() + ")";
        System.out.println(naredba);
        PreparedStatement ps = connection.prepareStatement(naredba, Statement.RETURN_GENERATED_KEYS);
        ps.executeUpdate();
        return ps;
    }

    public void update(AbstractDomainObject ado) throws SQLException {
        String naredba = "UPDATE " + ado.nazivTabele() + " SET "
                + ado.vrednostiZaUpdate() + " WHERE " + ado.uslov();
        System.out.println(naredba);
        Statement s = connection.createStatement();
        s.executeUpdate(naredba);
    }

    public void delete(AbstractDomainObject ado) throws SQLException {
        String naredba = "DELETE FROM " + ado.nazivTabele() + " WHERE " + ado.uslov();
        System.out.println(naredba);
        Statement s = connection.createStatement();
        s.executeUpdate(naredba);
    }
    public PreparedStatement klasicniInsert(AbstractDomainObject ado) throws SQLException {
    String naredba = "INSERT INTO " + ado.nazivTabele() + ado.koloneZaInsert() + " VALUES(" + ado.vrednostiZaKlasicanInsert() + ")";
    PreparedStatement ps = connection.prepareStatement(naredba, Statement.RETURN_GENERATED_KEYS);
    ps.executeUpdate();
    return ps;
}
//    public ArrayList<PacijentTermin> vratiPacijentTermin() throws SQLException {
//        ArrayList<PacijentTermin> lista = new ArrayList<>();
//        String upit = "SELECT CONCAT(P.IME, ' ', P.PREZIME) AS PACIJENT,\n"
//                + "COUNT(T.TERMINID) AS BROJ_TERMINA\n"
//                + "FROM PACIJENT P LEFT JOIN TERMIN T ON (P.PACIJENTID = T.PACIJENTID)\n"
//                + "GROUP BY PACIJENT";
//        //System.out.println(upit);
//        Statement s = connection.createStatement();
//        ResultSet rs = s.executeQuery(upit);
//
//        while (rs.next()) {
//            PacijentTermin pt = new PacijentTermin(rs.getString(1), rs.getInt(2));
//            lista.add(pt);
//        }
//
//        return lista;
//    }

    public ArrayList<AbstractDomainObject> selectStavke(AbstractDomainObject ado) throws SQLException {
         String upit = "SELECT * FROM " + "StavkaTermina" + " " + "st"
                 + ado.uslov();
        System.out.println(upit);
        Statement s = connection.createStatement();
        ResultSet rs = s.executeQuery(upit);
        return ado.vratiListu(rs);
    }

}
