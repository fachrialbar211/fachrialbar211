package Controller;

import Koneksi.koneksi;
import Model.ModelKomentar;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class ControllerKomentar {

    Connection cn = koneksi.getConnection();

    public void tambah(ModelKomentar komentar) {

        try {
            String sql = "INSERT INTO komentar (id_artikel, pesan) VALUES('"
                    + komentar.getId_artikel() + "','"
                    + komentar.getPesan() + "')";

            cn.createStatement().executeUpdate(sql);

            JOptionPane.showMessageDialog(null,
                    "Data komentar berhasil ditambahkan");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void edit(ModelKomentar komentar) {

        try {
            String sql = "UPDATE komentar SET "
                    + "id_artikel='" + komentar.getId_artikel() + "', "
                    + "pesan='" + komentar.getPesan() + "' "
                    + "WHERE id_komentar='" + komentar.getId_komentar() + "'";

            cn.createStatement().executeUpdate(sql);

            JOptionPane.showMessageDialog(null,
                    "Data komentar berhasil diubah");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void hapus(int id_komentar) {

        try {
            String sql = "DELETE FROM komentar WHERE id_komentar='" + id_komentar + "'";
            cn.createStatement().executeUpdate(sql);

            JOptionPane.showMessageDialog(null,
                    "Data komentar berhasil dihapus");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void tampil(DefaultTableModel model) {

        model.setRowCount(0);

        try {
            String sql = "SELECT * FROM komentar";
            ResultSet rs = cn.createStatement().executeQuery(sql);

            while (rs.next()) {
                Object[] data = {
                    rs.getInt("id_komentar"),
                    rs.getInt("id_artikel"),
                    rs.getString("pesan")
                };
                model.addRow(data);
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public ResultSet getAll() {
        try {
            String sql = "SELECT * FROM komentar";
            return cn.createStatement().executeQuery(sql);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            return null;
        }
    }
}