package kutuphane;

/**
 * Kütüphane sistemindeki öğrenci bilgilerini tutan model sınıfı.
 */
public class Ogrenci {
    private String ogrenciNo;
    private String ad;
    private String soyad;

    public Ogrenci() {
    }

    public Ogrenci(String ogrenciNo, String ad, String soyad) {
        this.ogrenciNo = ogrenciNo;
        this.ad = ad;
        this.soyad = soyad;
    }

    public String getOgrenciNo() {
        return ogrenciNo;
    }

    public void setOgrenciNo(String ogrenciNo) {
        this.ogrenciNo = ogrenciNo;
    }

    public String getAd() {
        return ad;
    }

    public void setAd(String ad) {
        this.ad = ad;
    }

    public String getSoyad() {
        return soyad;
    }

    public void setSoyad(String soyad) {
        this.soyad = soyad;
    }

    public String getTamAd() {
        String a = ad == null ? "" : ad.trim();
        String s = soyad == null ? "" : soyad.trim();
        return (a + " " + s).trim();
    }

    @Override
    public String toString() {
        return ogrenciNo + " - " + getTamAd();
    }
}
