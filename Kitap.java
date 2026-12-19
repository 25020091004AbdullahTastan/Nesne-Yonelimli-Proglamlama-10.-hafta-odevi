package kutuphane;

/**
 * Kütüphane sistemindeki kitap bilgilerini tutan model sınıfı.
 */
public class Kitap {
    private String kitapNo;
    private String kitapAdi;
    private String yazar;
    private String yayinevi;
    private String durum;

    public Kitap() {
        this.durum = "Rafta";
    }

    public Kitap(String kitapNo, String kitapAdi, String yazar, String yayinevi) {
        this(kitapNo, kitapAdi, yazar, yayinevi, "Rafta");
    }

    public Kitap(String kitapNo, String kitapAdi, String yazar, String yayinevi, String durum) {
        this.kitapNo = kitapNo;
        this.kitapAdi = kitapAdi;
        this.yazar = yazar;
        this.yayinevi = yayinevi;
        this.durum = (durum == null || durum.trim().isEmpty()) ? "Rafta" : durum;
    }

    public String getKitapNo() {
        return kitapNo;
    }

    public void setKitapNo(String kitapNo) {
        this.kitapNo = kitapNo;
    }

    public String getKitapAdi() {
        return kitapAdi;
    }

    public void setKitapAdi(String kitapAdi) {
        this.kitapAdi = kitapAdi;
    }

    public String getYazar() {
        return yazar;
    }

    public void setYazar(String yazar) {
        this.yazar = yazar;
    }

    public String getYayinevi() {
        return yayinevi;
    }

    public void setYayinevi(String yayinevi) {
        this.yayinevi = yayinevi;
    }

    public String getDurum() {
        return durum;
    }

    public void setDurum(String durum) {
        this.durum = durum;
    }

    @Override
    public String toString() {
        return kitapNo + " - " + kitapAdi + " (" + durum + ")";
    }
}
