package Model;

/**
 *
 * @author fachri
 */
public class ModelArtikel {

    private int id_artikel;
    private int id_kat;
    private String username;
    private String judul;

    public int getId_artikel() {
        return id_artikel;
    }

    public void setId_artikel(int id_artikel) {
        this.id_artikel = id_artikel;
    }

    public int getId_kat() {
        return id_kat;
    }

    public void setId_kat(int id_kat) {
        this.id_kat = id_kat;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getJudul() {
        return judul;
    }

    public void setJudul(String judul) {
        this.judul = judul;
    }
}