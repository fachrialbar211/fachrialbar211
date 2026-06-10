package Controller;

import Koneksi.koneksi;
import Model.ModelArtikel;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class ControllerArtikel {

    Connection cn = koneksi.getConnection();

    public void tambah(ModelArtikel artikel) {

        try {
            String sql = "INSERT INTO artikel (id_kat, username, judul) VALUES('"
                    + artikel.getId_kat() + "','"
                    + artikel.getUsername() + "','"
                    + artikel.getJudul() + "')";

            cn.createStatement().executeUpdate(sql);

            JOptionPane.showMessageDialog(null,
                    "Data artikel berhasil ditambahkan");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void edit(ModelArtikel artikel) {

        try {
            String sql = "UPDATE artikel SET "
                    + "id_kat='" + artikel.getId_kat() + "', "
                    + "username='" + artikel.getUsername() + "', "
                    + "judul='" + artikel.getJudul() + "' "
                    + "WHERE id_artikel='" + artikel.getId_artikel() + "'";

            cn.createStatement().executeUpdate(sql);

            JOptionPane.showMessageDialog(null,
                    "Data artikel berhasil diubah");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void hapus(int id_artikel) {

        try {
            String sql = "DELETE FROM artikel WHERE id_artikel='" + id_artikel + "'";
            cn.createStatement().executeUpdate(sql);

            JOptionPane.showMessageDialog(null,
                    "Data artikel berhasil dihapus");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void tampil(DefaultTableModel model) {

        model.setRowCount(0);

        try {
            String sql = "SELECT * FROM artikel";
            ResultSet rs = cn.createStatement().executeQuery(sql);

            while (rs.next()) {
                Object[] data = {
                    rs.getInt("id_artikel"),
                    rs.getInt("id_kat"),
                    rs.getString("username"),
                    rs.getString("judul")
                };
                model.addRow(data);
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public ResultSet getAll() {
        try {
            String sql = "SELECT * FROM artikel";
            return cn.createStatement().executeQuery(sql);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            return null;
        }
    }
}