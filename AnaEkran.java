package kutuphane;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/**
 * Online Kütüphane Yönetim Sistemi ana menü, özet istatistik ekranı
 * ve ekranlar arası ortak veri deposu.
 */
public class AnaEkran extends JFrame {

    // Ekranlar arası senkronizasyon için merkezi static koleksiyonlar
    public static final ArrayList<Ogrenci> ogrenciler = new ArrayList<>();
    public static final ArrayList<Kitap> kitaplar = new ArrayList<>();
    public static final ArrayList<Odunc> oduncler = new ArrayList<>();
    public static final ArrayList<String> islemKayitlari = new ArrayList<>();

    public static final DateTimeFormatter TARIH_FORMAT = DateTimeFormatter.ofPattern("dd.MM.yyyy");
    public static final DateTimeFormatter SAAT_FORMAT = DateTimeFormatter.ofPattern("HH:mm:ss");

    private static final Color KIRMIZI_BUTON = new Color(185, 28, 28);
    private static final Color KIRMIZI_HOVER = new Color(153, 27, 27);
    private static final Color ARKA_PLAN = new Color(245, 246, 248);
    private static final Color KART_BEYAZ = Color.WHITE;
    private static final Color BASLIK_KOYU = new Color(30, 41, 59);
    private static final Color KENARLIK = new Color(220, 224, 230);

    private static AnaEkran aktifAnaEkran;

    private JLabel lblToplamOgrenci;
    private JLabel lblToplamKitap;
    private JLabel lblOdunctekiKitap;

    public AnaEkran() {
        aktifAnaEkran = this;
        bilesenleriOlustur();
        istatistikleriYenile();

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowActivated(WindowEvent e) {
                istatistikleriYenile();
            }
        });
    }

    private void bilesenleriOlustur() {
        setTitle("Online Kütüphane Yönetim Sistemi");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(760, 540);
        setMinimumSize(new Dimension(680, 480));
        setLocationRelativeTo(null);

        JPanel anaPanel = new JPanel(new BorderLayout(0, 22));
        anaPanel.setBackground(ARKA_PLAN);
        anaPanel.setBorder(BorderFactory.createEmptyBorder(28, 36, 28, 36));

        // Başlık
        JLabel lblBaslik = new JLabel("ONLİNE KÜTÜPHANE YÖNETİM SİSTEMİ", SwingConstants.CENTER);
        lblBaslik.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblBaslik.setForeground(BASLIK_KOYU);
        lblBaslik.setBorder(BorderFactory.createEmptyBorder(4, 0, 8, 0));
        anaPanel.add(lblBaslik, BorderLayout.NORTH);

        // Yönlendirme butonları
        JPanel butonPaneli = new JPanel(new GridLayout(5, 1, 0, 12));
        butonPaneli.setBackground(ARKA_PLAN);
        butonPaneli.setBorder(BorderFactory.createEmptyBorder(0, 110, 0, 110));

        JButton btnOgrenci = kirmiziButonOlustur("Öğrenci İşlemleri");
        JButton btnKitap = kirmiziButonOlustur("Kitap İşlemleri");
        JButton btnOdunc = kirmiziButonOlustur("Ödünç İşlemleri");
        JButton btnRapor = kirmiziButonOlustur("Günlük Raporlar");
        JButton btnCikis = kirmiziButonOlustur("Çıkış");

        btnOgrenci.addActionListener(e -> new OgrenciEkrani().setVisible(true));
        btnKitap.addActionListener(e -> new KitapEkrani().setVisible(true));
        btnOdunc.addActionListener(e -> new OduncEkrani().setVisible(true));
        btnRapor.addActionListener(e -> new RaporEkrani().setVisible(true));
        btnCikis.addActionListener(e -> {
            int secim = JOptionPane.showConfirmDialog(
                    this,
                    "Uygulamadan çıkmak istediğinize emin misiniz?",
                    "Çıkış Onayı",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE
            );
            if (secim == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });

        butonPaneli.add(btnOgrenci);
        butonPaneli.add(btnKitap);
        butonPaneli.add(btnOdunc);
        butonPaneli.add(btnRapor);
        butonPaneli.add(btnCikis);

        anaPanel.add(butonPaneli, BorderLayout.CENTER);

        // Alt istatistik paneli
        JPanel istatistikPaneli = new JPanel(new GridLayout(1, 3, 18, 0));
        istatistikPaneli.setBackground(ARKA_PLAN);

        lblToplamOgrenci = degerEtiketiOlustur();
        lblToplamKitap = degerEtiketiOlustur();
        lblOdunctekiKitap = degerEtiketiOlustur();

        istatistikPaneli.add(istatistikKartiOlustur("Toplam Öğrenci", lblToplamOgrenci));
        istatistikPaneli.add(istatistikKartiOlustur("Toplam Kitap", lblToplamKitap));
        istatistikPaneli.add(istatistikKartiOlustur("Ödünçteki Kitaplar", lblOdunctekiKitap));

        anaPanel.add(istatistikPaneli, BorderLayout.SOUTH);

        setContentPane(anaPanel);
    }

    private JButton kirmiziButonOlustur(String metin) {
        JButton btn = new JButton(metin);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 15));
        btn.setBackground(KIRMIZI_BUTON);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setOpaque(true);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(260, 46));
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                btn.setBackground(KIRMIZI_HOVER);
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                btn.setBackground(KIRMIZI_BUTON);
            }
        });
        return btn;
    }

    private JLabel degerEtiketiOlustur() {
        JLabel lbl = new JLabel("0", SwingConstants.CENTER);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 30));
        lbl.setForeground(KIRMIZI_BUTON);
        return lbl;
    }

    private JPanel istatistikKartiOlustur(String baslik, JLabel degerEtiketi) {
        JPanel kart = new JPanel(new BorderLayout(0, 4));
        kart.setBackground(KART_BEYAZ);
        kart.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(KENARLIK, 1),
                BorderFactory.createEmptyBorder(14, 12, 14, 12)
        ));

        JLabel lblBaslik = new JLabel(baslik, SwingConstants.CENTER);
        lblBaslik.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lblBaslik.setForeground(new Color(71, 85, 105));

        kart.add(lblBaslik, BorderLayout.NORTH);
        kart.add(degerEtiketi, BorderLayout.CENTER);
        return kart;
    }

    private void istatistikleriYenile() {
        int toplamOgrenci = ogrenciler.size();
        int toplamKitap = kitaplar.size();
        int odunctekiKitap = 0;
        for (Kitap k : kitaplar) {
            if ("Ödünçte".equalsIgnoreCase(k.getDurum())) {
                odunctekiKitap++;
            }
        }
        lblToplamOgrenci.setText(String.valueOf(toplamOgrenci));
        lblToplamKitap.setText(String.valueOf(toplamKitap));
        lblOdunctekiKitap.setText(String.valueOf(odunctekiKitap));
    }

    public static void istatistikleriGuncelle() {
        if (aktifAnaEkran != null) {
            SwingUtilities.invokeLater(() -> aktifAnaEkran.istatistikleriYenile());
        }
    }

    public static String bugunTarihi() {
        return LocalDate.now().format(TARIH_FORMAT);
    }

    public static void islemKaydiEkle(String tarih, String mesaj) {
        String kayitTarihi = (tarih == null || tarih.trim().isEmpty()) ? bugunTarihi() : tarih.trim();
        String saat = LocalTime.now().format(SAAT_FORMAT);
        islemKayitlari.add("[" + kayitTarihi + "] [" + saat + "] " + mesaj);
    }

    public static Ogrenci ogrenciBul(String ogrenciNo) {
        if (ogrenciNo == null) {
            return null;
        }
        String aranan = ogrenciNo.trim();
        for (Ogrenci o : ogrenciler) {
            if (o.getOgrenciNo().equalsIgnoreCase(aranan)) {
                return o;
            }
        }
        return null;
    }

    public static Kitap kitapBul(String kitapNo) {
        if (kitapNo == null) {
            return null;
        }
        String aranan = kitapNo.trim();
        for (Kitap k : kitaplar) {
            if (k.getKitapNo().equalsIgnoreCase(aranan)) {
                return k;
            }
        }
        return null;
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
            // Varsayılan Look & Feel ile devam edilir.
        }
        SwingUtilities.invokeLater(() -> new AnaEkran().setVisible(true));
    }
}
