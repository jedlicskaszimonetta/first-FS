public class Termek {
    private int id;
    private String cikkszam;
    private String nev;
    private String kategoria;
    private String rovidLeiras;
    private int ar;
    private int keszlet;
    private String kepUrl;

    public Termek() {
    }

    public Termek(
            int id,
            String cikkszam,
            String nev,
            String kategoria,
            String rovidLeiras,
            int ar,
            int keszlet,
            String kepUrl
    ) {
        this.id = id;
        this.cikkszam = cikkszam;
        this.nev = nev;
        this.kategoria = kategoria;
        this.rovidLeiras = rovidLeiras;
        this.ar = ar;
        this.keszlet = keszlet;
        this.kepUrl = kepUrl;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCikkszam() {
        return cikkszam;
    }

    public void setCikkszam(String cikkszam) {
        this.cikkszam = cikkszam;
    }

    public String getNev() {
        return nev;
    }

    public void setNev(String nev) {
        this.nev = nev;
    }

    public String getKategoria() {
        return kategoria;
    }

    public void setKategoria(String kategoria) {
        this.kategoria = kategoria;
    }

    public String getRovidLeiras() {
        return rovidLeiras;
    }

    public void setRovidLeiras(String rovidLeiras) {
        this.rovidLeiras = rovidLeiras;
    }

    public int getAr() {
        return ar;
    }

    public void setAr(int ar) {
        this.ar = ar;
    }

    public int getKeszlet() {
        return keszlet;
    }

    public void setKeszlet(int keszlet) {
        this.keszlet = keszlet;
    }

    public String getKepUrl() {
        return kepUrl;
    }

    public void setKepUrl(String kepUrl) {
        this.kepUrl = kepUrl;
    }
}
