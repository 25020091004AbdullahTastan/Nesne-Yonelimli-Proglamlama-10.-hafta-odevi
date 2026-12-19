package kutuphane;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;

/**
 * Öğrenci ekleme, silme ve listeleme ekranı.
 */
public class OgrenciEkrani extends JFrame {

    private static final Color KIRMIZI = new Color(185, 28, 28);
    private static final Color ARKA_PLAN = new Color(245, 246, 248);

    private JTextField txtOgrenciNo;
    private JTextField txtAd;
    private JTextField txtSoyad;
    private JTable tblOgrenciler;
    private DefaultTableModel tabloModeli;

    public OgrenciEkrani() {
        bilesenleriOlustur();
        tabloyuYenile();
    }

    private void bilesenleriOlustur() {
        setTitle("Öğrenci İşlemleri");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(720, 500);
        setMinimumSize(new Dimension(620, 420));
        setLocationRelativeTo(null);

        JPanel anaPanel = new JPanel(new BorderLayout(0, 14));
        anaPanel.setBackground(ARKA_PLAN);
        anaPanel.setBorder(BorderFactory.createEmptyBorder(18, 22, 18, 22));

        // Başlık
        JLabel lblBaslik = new JLabel("ÖĞRENCİ İŞLEMLERİ", SwingConstants.CENTER);
        lblBaslik.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblBaslik.setForeground(new Color(30, 41, 59));
        anaPanel.add(lblBaslik, BorderLayout.NORTH);

        // Orta panel: Form + Tablo
        JPanel ortaPanel = new JPanel(new BorderLayout(0, 14));
        ortaPanel.setBackground(ARKA_PLAN);

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 224, 230), 1),
                BorderFactory.createEmptyBorder(14, 16, 14, 16)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 8, 6, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        txtOgrenciNo = new JTextField(18);
        txtAd = new JTextField(18);
        txtSoyad = new JTextField(18);

        formSatiriEkle(formPanel, gbc, 0, "Öğrenci No:", txtOgrenciNo);
        formSatiriEkle(formPanel, gbc, 1, "Ad:", txtAd);
        formSatiriEkle(formPanel, gbc, 2, "Soyad:", txtSoyad);

        JPanel butonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        butonPanel.setBackground(Color.WHITE);

        JButton btnEkle = butonOlustur("Öğrenci Ekle", KIRMIZI, Color.WHITE);
        JButton btnSil = butonOlustur("Öğrenci Sil", new Color(71, 85, 105), Color.WHITE);

        btnEkle.addActionListener(e -> ogrenciEkle());
        btnSil.addActionListener(e -> ogrenciSil());

        butonPanel.add(btnEkle);
        butonPanel.add(btnSil);

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(12, 8, 2, 8);
        formPanel.add(butonPanel, gbc);

        ortaPanel.add(formPanel, BorderLayout.NORTH);

        // Tablo
        tabloModeli = new DefaultTableModel(new String[]{"Öğrenci No", "Ad", "Soyad"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tblOgrenciler = new JTable(tabloModeli);
        tblOgrenciler.setRowHeight(24);
        tblOgrenciler.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tblOgrenciler.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        tblOgrenciler.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        tblOgrenciler.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int seciliSatir = tblOgrenciler.getSelectedRow();
                if (seciliSatir >= 0) {
                    txtOgrenciNo.setText(String.valueOf(tabloModeli.getValueAt(seciliSatir, 0)));
                    txtAd.setText(String.valueOf(tabloModeli.getValueAt(seciliSatir, 1)));
                    txtSoyad.setText(String.valueOf(tabloModeli.getValueAt(seciliSatir, 2)));
                }
            }
        });

        JScrollPane scrollPane = new JScrollPane(tblOgrenciler);
        TitledBorder tabloBaslik = BorderFactory.createTitledBorder("Kayıtlı Öğrenciler");
        tabloBaslik.setTitleFont(new Font("Segoe UI", Font.BOLD, 13));
        scrollPane.setBorder(tabloBaslik);

        ortaPanel.add(scrollPane, BorderLayout.CENTER);
        anaPanel.add(ortaPanel, BorderLayout.CENTER);

        setContentPane(anaPanel);
    }

    private void formSatiriEkle(JPanel panel, GridBagConstraints gbc, int satir, String etiket, JTextField alan) {
        gbc.gridwidth = 1;
        gbc.weightx = 0;
        gbc.gridx = 0;
        gbc.gridy = satir;
        JLabel lbl = new JLabel(etiket);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 13));
        panel.add(lbl, gbc);

        gbc.weightx = 1.0;
        gbc.gridx = 1;
        alan.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        panel.add(alan, gbc);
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
        btn.setPreferredSize(new Dimension(140, 34));
        return btn;
    }

    private void ogrenciEkle() {
        String ogrenciNo = txtOgrenciNo.getText().trim();
        String ad = txtAd.getText().trim();
        String soyad = txtSoyad.getText().trim();

        if (ogrenciNo.isEmpty() || ad.isEmpty() || soyad.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Lütfen tüm alanları doldurunuz.", "Eksik Bilgi", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (AnaEkran.ogrenciBul(ogrenciNo) != null) {
            JOptionPane.showMessageDialog(this, "Bu öğrenci numarasına sahip bir kayıt zaten var.", "Tekrarlı Kayıt", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Ogrenci yeniOgrenci = new Ogrenci(ogrenciNo, ad, soyad);
        AnaEkran.ogrenciler.add(yeniOgrenci);
        AnaEkran.islemKaydiEkle(AnaEkran.bugunTarihi(), "Öğrenci Eklendi: " + yeniOgrenci.getOgrenciNo() + " - " + yeniOgrenci.getTamAd());
        AnaEkran.istatistikleriGuncelle();

        tabloyuYenile();
        alanlariTemizle();
        JOptionPane.showMessageDialog(this, "Öğrenci başarıyla eklendi.", "Bilgi", JOptionPane.INFORMATION_MESSAGE);
    }

    private void ogrenciSil() {
        int seciliSatir = tblOgrenciler.getSelectedRow();
        String ogrenciNo = (seciliSatir >= 0)
                ? String.valueOf(tabloModeli.getValueAt(seciliSatir, 0))
                : txtOgrenciNo.getText().trim();

        if (ogrenciNo.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Lütfen tablodan bir öğrenci seçiniz veya Öğrenci No giriniz.", "Uyarı", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Ogrenci hedef = AnaEkran.ogrenciBul(ogrenciNo);
        if (hedef == null) {
            JOptionPane.showMessageDialog(this, "Öğrenci bulunamadı: " + ogrenciNo, "Hata", JOptionPane.ERROR_MESSAGE);
            return;
        }

        for (Odunc od : AnaEkran.oduncler) {
            if (od.getOgrenciNo().equalsIgnoreCase(ogrenciNo) && "Ödünçte".equalsIgnoreCase(od.getDurum())) {
                JOptionPane.showMessageDialog(this, "Bu öğrencinin iade etmediği kitap bulunduğu için silinemez.", "Silme Engellendi", JOptionPane.WARNING_MESSAGE);
                return;
            }
        }

        int onay = JOptionPane.showConfirmDialog(
                this,
                hedef.getTamAd() + " (" + hedef.getOgrenciNo() + ") kaydı silinsin mi?",
                "Silme Onayı",
                JOptionPane.YES_NO_OPTION
        );
        if (onay == JOptionPane.YES_OPTION) {
            AnaEkran.ogrenciler.remove(hedef);
            AnaEkran.islemKaydiEkle(AnaEkran.bugunTarihi(), "Öğrenci Silindi: " + hedef.getOgrenciNo() + " - " + hedef.getTamAd());
            AnaEkran.istatistikleriGuncelle();
            tabloyuYenile();
            alanlariTemizle();
        }
    }

    private void tabloyuYenile() {
        tabloModeli.setRowCount(0);
        for (Ogrenci o : AnaEkran.ogrenciler) {
            tabloModeli.addRow(new Object[]{o.getOgrenciNo(), o.getAd(), o.getSoyad()});
        }
    }

    private void alanlariTemizle() {
        txtOgrenciNo.setText("");
        txtAd.setText("");
        txtSoyad.setText("");
        tblOgrenciler.clearSelection();
        txtOgrenciNo.requestFocus();
    }
}
