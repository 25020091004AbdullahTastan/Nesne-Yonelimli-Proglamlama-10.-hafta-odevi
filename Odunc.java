package kutuphane;

/**
 * Öğrenci ile kitap arasındaki ödünç alma ve iade kaydını tutan model sınıfı.
 */
public class Odunc {
    private String ogrenciNo;
    private String ogrenciAdi;
    private String kitapNo;
    private String kitapAdi;
    private String alisTarihi;
    private String teslimTarihi;
    private String durum;

    public Odunc() {
        this.durum = "Ödünçte";
    }

    public Odunc(String ogrenciNo, String ogrenciAdi, String kitapNo, String kitapAdi,
                 String alisTarihi, String teslimTarihi, String durum) {
        this.ogrenciNo = ogrenciNo;
        this.ogrenciAdi = ogrenciAdi;
        this.kitapNo = kitapNo;
        this.kitapAdi = kitapAdi;
        this.alisTarihi = alisTarihi;
        this.teslimTarihi = teslimTarihi;
        this.durum = (durum == null || durum.trim().isEmpty()) ? "Ödünçte" : durum;
    }

    public String getOgrenciNo() {
        return ogrenciNo;
    }

    public void setOgrenciNo(String ogrenciNo) {
        this.ogrenciNo = ogrenciNo;
    }

    public String getOgrenciAdi() {
        return ogrenciAdi;
    }

    public void setOgrenciAdi(String ogrenciAdi) {
        this.ogrenciAdi = ogrenciAdi;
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

    public String getAlisTarihi() {
        return alisTarihi;
    }

    public void setAlisTarihi(String alisTarihi) {
        this.alisTarihi = alisTarihi;
    }

    public String getTeslimTarihi() {
        return teslimTarihi;
    }

    public void setTeslimTarihi(String teslimTarihi) {
        this.teslimTarihi = teslimTarihi;
    }

    public String getDurum() {
        return durum;
    }

    public void setDurum(String durum) {
        this.durum = durum;
    }

    @Override
    public String toString() {
        return ogrenciAdi + " -> " + kitapAdi + " [" + alisTarihi + " - " + teslimTarihi + "] (" + durum + ")";
    }
}
