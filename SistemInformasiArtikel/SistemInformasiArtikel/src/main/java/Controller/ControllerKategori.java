package Controller;

import Koneksi.koneksi;
import Model.ModelKategori;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class ControllerKategori {

    Connection cn = koneksi.getConnection();

    public void tambah(ModelKategori kategori) {

        try {
            String sql = "INSERT INTO kategori (nm_kat) VALUES('"
                    + kategori.getNm_kat() + "')";

            cn.createStatement().executeUpdate(sql);

            JOptionPane.showMessageDialog(null,
                    "Data kategori berhasil ditambahkan");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void edit(ModelKategori kategori) {

        try {
            String sql = "UPDATE kategori SET "
                    + "nm_kat='" + kategori.getNm_kat() + "' "
                    + "WHERE id_kat='" + kategori.getId_kat() + "'";

            cn.createStatement().executeUpdate(sql);

            JOptionPane.showMessageDialog(null,
                    "Data kategori berhasil diubah");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void hapus(int id_kat) {

        try {
            String sql = "DELETE FROM kategori WHERE id_kat='" + id_kat + "'";
            cn.createStatement().executeUpdate(sql);

            JOptionPane.showMessageDialog(null,
                    "Data kategori berhasil dihapus");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void tampil(DefaultTableModel model) {

        model.setRowCount(0);

        try {
            String sql = "SELECT * FROM kategori";
            ResultSet rs = cn.createStatement().executeQuery(sql);

            while (rs.next()) {
                Object[] data = {
                    rs.getInt("id_kat"),
                    rs.getString("nm_kat")
                };
                model.addRow(data);
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public ResultSet getAll() {
        try {
            String sql = "SELECT * FROM kategori";
            return cn.createStatement().executeQuery(sql);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            return null;
        }
    }
}