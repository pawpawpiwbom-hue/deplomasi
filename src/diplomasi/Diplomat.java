package diplomasi;

import java.util.ArrayList;

public class Diplomat extends ProfilingDiplomasi {

    private String idDiplomat;
    private String nama;

    private ArrayList<String> dataIdDiplomat;
    private ArrayList<String> dataNama;
    private ArrayList<String> dataIsu;
    private ArrayList<String> dataMedia;
    private ArrayList<String> dataSentimen;

    public Diplomat() {

        dataIdDiplomat = new ArrayList<>();
        dataNama = new ArrayList<>();
        dataIsu = new ArrayList<>();
        dataMedia = new ArrayList<>();
        dataSentimen = new ArrayList<>();
    }

    public void setIdDiplomat(String idDiplomat) {
        this.idDiplomat = idDiplomat;
    }

    public String getIdDiplomat() {
        return idDiplomat;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getNama() {
        return nama;
    }

    // ======================
    // ID
    // ======================

    public void inputDataId(String id) {
        dataIdDiplomat.add(id);
    }

    public ArrayList<String> listDataId() {
        return dataIdDiplomat;
    }

    // ======================
    // NAMA
    // ======================

    public void inputDataNama(String nama) {
        dataNama.add(nama);
    }

    public ArrayList<String> listDataNama() {
        return dataNama;
    }

    // ======================
    // ISU
    // ======================

    public void inputDataIsu(String isu) {
        dataIsu.add(isu);
    }

    public ArrayList<String> listDataIsu() {
        return dataIsu;
    }

    // ======================
    // MEDIA
    // ======================

    public void inputDataMedia(String media) {
        dataMedia.add(media);
    }

    public ArrayList<String> listDataMedia() {
        return dataMedia;
    }

    // ======================
    // SENTIMEN
    // ======================

    public void inputDataSentimen(String sentimen) {
        dataSentimen.add(sentimen);
    }

    public ArrayList<String> listDataSentimen() {
        return dataSentimen;
    }

    public String analisaDiplomasi() {

        return getNama()
                + " membahas isu "
                + getIsu()
                + " melalui "
                + getSumberMedia()
                + " dengan sentimen "
                + getSentimen();
    }
}