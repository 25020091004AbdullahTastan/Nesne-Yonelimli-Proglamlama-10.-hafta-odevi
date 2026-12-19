package kutuphane;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.TitledBorder;

/**
 * Günlük kütüphane işlem kayıtlarını filtreleme ve dosyaya kaydetme ekranı.
 */
public class RaporEkrani extends JFrame {

    private static final Color KIRMIZI = new Color(185, 28, 28);
    private static final Color ARKA_PLAN = new Color(245, 246, 248);

    private JTextField txtRaporTarihi;
    private JTextArea txtIslemKayitlari;

    public RaporEkrani() {
        bilesenleriOlustur();
        raporlariGoster();
    }

    private void bilesenleriOlustur() {
        setTitle("Günlük Kütüphane Raporu");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(760, 520);
        setMinimumSize(new Dimension(640, 420));
        setLocationRelativeTo(null);

        JPanel anaPanel = new JPanel(new BorderLayout(0, 14));
        anaPanel.setBackground(ARKA_PLAN);
        anaPanel.setBorder(BorderFactory.createEmptyBorder(18, 22, 18, 22));

        // Başlık
        JLabel lblBaslik = new JLabel("Günlük Kütüphane Raporu", SwingConstants.CENTER);
        lblBaslik.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblBaslik.setForeground(new Color(30, 41, 59));
        anaPanel.add(lblBaslik, BorderLayout.NORTH);

        JPanel ortaPanel = new JPanel(new BorderLayout(0, 12));
        ortaPanel.setBackground(ARKA_PLAN);

        // Üst kontrol paneli
        JPanel ustPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 8));
        ustPanel.setBackground(Color.WHITE);
        ustPanel.setBorder(BorderFactory.createLineBorder(new Color(220, 224, 230), 1));

        JLabel lblTarih = new JLabel("Rapor Tarihi:");
        lblTarih.setFont(new Font("Segoe UI", Font.BOLD, 13));

        txtRaporTarihi = new JTextField(AnaEkran.bugunTarihi(), 14);
        txtRaporTarihi.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        JButton btnGoster = butonOlustur("Raporları Göster", KIRMIZI, Color.WHITE);
        btnGoster.addActionListener(e -> raporlariGoster());

        ustPanel.add(lblTarih);
        ustPanel.add(txtRaporTarihi);
        ustPanel.add(btnGoster);

        ortaPanel.add(ustPanel, BorderLayout.NORTH);

        // Metin alanı
        txtIslemKayitlari = new JTextArea();
        txtIslemKayitlari.setEditable(false);
        txtIslemKayitlari.setFont(new Font("Consolas", Font.PLAIN, 13));
        txtIslemKayitlari.setLineWrap(true);
        txtIslemKayitlari.setWrapStyleWord(true);
        txtIslemKayitlari.setBorder(BorderFactory.createEmptyBorder(8, 10, 8, 10));

        JScrollPane scrollPane = new JScrollPane(txtIslemKayitlari);
        TitledBorder alanBaslik = BorderFactory.createTitledBorder("İşlem Kayıtları");
        alanBaslik.setTitleFont(new Font("Segoe UI", Font.BOLD, 13));
        scrollPane.setBorder(alanBaslik);

        ortaPanel.add(scrollPane, BorderLayout.CENTER);
        anaPanel.add(ortaPanel, BorderLayout.CENTER);

        // Alt buton paneli
        JPanel altPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        altPanel.setBackground(ARKA_PLAN);

        JButton btnKaydet = butonOlustur("Dosyaya Kaydet", new Color(30, 41, 59), Color.WHITE);
        btnKaydet.addActionListener(e -> dosyayaKaydet());

        altPanel.add(btnKaydet);
        anaPanel.add(altPanel, BorderLayout.SOUTH);

        setContentPane(anaPanel);
    }

    private JButton butonOlustur(String metin, Color arkaPlan, Color yaziRengi) {
        JButton btn = new JButton(metin);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setBackground(arkaPlan);
        btn.setForeground(yaziRengi);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setOpaque(true);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(150, 34));
        return btn;
    }

    private void raporlariGoster() {
        String arananTarih = txtRaporTarihi.getText().trim();
        StringBuilder sb = new StringBuilder();

        sb.append("=== GÜNLÜK KÜTÜPHANE RAPORU ===\n");
        sb.append("Filtre Tarihi: ").append(arananTarih.isEmpty() ? "Tüm Tarihler" : arananTarih).append("\n\n");

        int bulunanSayisi = 0;
        for (String kayit : AnaEkran.islemKayitlari) {
            if (arananTarih.isEmpty() || kayit.startsWith("[" + arananTarih + "]")) {
                sb.append(kayit).append("\n");
                bulunanSayisi++;
            }
        }

        if (bulunanSayisi == 0) {
            sb.append("Seçilen tarih için işlem kaydı bulunamadı.\n");
        } else {
            sb.append("\nToplam İşlem Sayısı: ").append(bulunanSayisi).append("\n");
        }

        txtIslemKayitlari.setText(sb.toString());
        txtIslemKayitlari.setCaretPosition(0);
    }

    private void dosyayaKaydet() {
        String icerik = txtIslemKayitlari.getText();
        if (icerik.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Kaydedilecek rapor içeriği bulunamadı.", "Uyarı", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String tarihEtiketi = txtRaporTarihi.getText().trim().replace(".", "-");
        String varsayilanAd = tarihEtiketi.isEmpty()
                ? "kutuphane_raporu.txt"
                : "gunluk_rapor_" + tarihEtiketi + ".txt";

        JFileChooser secici = new JFileChooser();
        secici.setDialogTitle("Raporu Dosyaya Kaydet");
        secici.setSelectedFile(new File(varsayilanAd));

        int sonuc = secici.showSaveDialog(this);
        if (sonuc == JFileChooser.APPROVE_OPTION) {
            File dosya = secici.getSelectedFile();
            try (BufferedWriter writer = new BufferedWriter(
                    new OutputStreamWriter(new FileOutputStream(dosya), StandardCharsets.UTF_8))) {
                writer.write(icerik);
                JOptionPane.showMessageDialog(
                        this,
                        "Rapor başarıyla kaydedildi:\n" + dosya.getAbsolutePath(),
                        "Başarılı",
                        JOptionPane.INFORMATION_MESSAGE
                );
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(
                        this,
                        "Dosya kaydedilirken hata oluştu: " + ex.getMessage(),
                        "Hata",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        }
    }
}
