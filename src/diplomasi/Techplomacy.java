package diplomasi;

import layout.frameDiplomat;

public class Techplomacy {

    public static void main(String[] args) {

        Diplomat d = new Diplomat();

        d.setIdDiplomat("D001");
        d.setNama("davai");

        d.setIsu("Hubungan Indonesia Jepang");
        d.setSumberMedia("Twitter");
        d.setSentimen("Positif");

        d.inputDataId("D001");
        d.inputDataId("D002");

        d.inputDataNama("davai");
        d.inputDataNama("Budi Santoso");

        System.out.println("ID Diplomat : " + d.getIdDiplomat());
        System.out.println("Nama : " + d.getNama());
        System.out.println("Isu : " + d.getIsu());
        System.out.println("Media : " + d.getSumberMedia());
        System.out.println("Sentimen : " + d.getSentimen());

        System.out.println();
        System.out.println(d.analisaDiplomasi());

        System.out.println();
        System.out.println(d.kategoriSentimen());

        System.out.println();
        System.out.println("Data Diplomat :");
        System.out.println(d.listDataNama());

        java.awt.EventQueue.invokeLater(() -> {
            new frameDiplomat().setVisible(true);
        });
    }
}