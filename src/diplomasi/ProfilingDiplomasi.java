package diplomasi;

import java.util.ArrayList;

public class ProfilingDiplomasi {

    private String isu;
    private String sumberMedia;
    private String sentimen;

    private ArrayList<String> dataIsu;
    private ArrayList<String> dataMedia;
    private ArrayList<String> dataSentimen;

    public ProfilingDiplomasi() {
        this.dataIsu = new ArrayList<>();
        this.dataMedia = new ArrayList<>();
        this.dataSentimen = new ArrayList<>();
    }

    public ProfilingDiplomasi(String isu, String sumberMedia, String sentimen) {

        this.isu = isu;
        this.sumberMedia = sumberMedia;
        this.sentimen = sentimen;

        this.dataIsu = new ArrayList<>();
        this.dataMedia = new ArrayList<>();
        this.dataSentimen = new ArrayList<>();
    }

    public String getIsu() {
        return isu;
    }

    public void setIsu(String isu) {
        this.isu = isu;
    }

    public String getSumberMedia() {
        return sumberMedia;
    }

    public void setSumberMedia(String sumberMedia) {
        this.sumberMedia = sumberMedia;
    }

    public String getSentimen() {
        return sentimen;
    }

    public void setSentimen(String sentimen) {
        this.sentimen = sentimen;
    }

    public void inputDataIsu(String data) {
        this.dataIsu.add(data);
    }

    public ArrayList<String> listDataIsu() {
        return this.dataIsu;
    }

    public void inputDataMedia(String data) {
        this.dataMedia.add(data);
    }

    public ArrayList<String> listDataMedia() {
        return this.dataMedia;
    }

    public void inputDataSentimen(String data) {
        this.dataSentimen.add(data);
    }

    public ArrayList<String> listDataSentimen() {
        return this.dataSentimen;
    }

    public String kategoriSentimen() {

        if (sentimen.equalsIgnoreCase("Positif")) {
            return "Citra Diplomasi Baik";
        } else if (sentimen.equalsIgnoreCase("Netral")) {
            return "Citra Diplomasi Stabil";
        } else {
            return "Citra Diplomasi Perlu Evaluasi";
        }
    }
}