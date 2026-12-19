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
 * Kitap ekleme, silme ve listeleme ekranı.
 */
public class KitapEkrani extends JFrame {

    private static final Color KIRMIZI = new Color(185, 28, 28);
    private static final Color ARKA_PLAN = new Color(245, 246, 248);

    private JTextField txtKitapNo;
    private JTextField txtKitapAdi;
    private JTextField txtYazar;
    private JTextField txtYayinevi;
    private JTable tblKitaplar;
    private DefaultTableModel tabloModeli;

    public KitapEkrani() {
        bilesenleriOlustur();
        tabloyuYenile();
    }

    private void bilesenleriOlustur() {
        setTitle("Kitap İşlemleri");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(800, 540);
        setMinimumSize(new Dimension(680, 440));
        setLocationRelativeTo(null);

        JPanel anaPanel = new JPanel(new BorderLayout(0, 14));
        anaPanel.setBackground(ARKA_PLAN);
        anaPanel.setBorder(BorderFactory.createEmptyBorder(18, 22, 18, 22));

        // Başlık
        JLabel lblBaslik = new JLabel("KİTAP İŞLEMLERİ", SwingConstants.CENTER);
        lblBaslik.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblBaslik.setForeground(new Color(30, 41, 59));
        anaPanel.add(lblBaslik, BorderLayout.NORTH);

        JPanel ortaPanel = new JPanel(new BorderLayout(0, 14));
        ortaPanel.setBackground(ARKA_PLAN);

        // Form paneli
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 224, 230), 1),
                BorderFactory.createEmptyBorder(14, 16, 14, 16)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 8, 6, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        txtKitapNo = new JTextField(18);
        txtKitapAdi = new JTextField(18);
        txtYazar = new JTextField(18);
        txtYayinevi = new JTextField(18);

        formSatiriEkle(formPanel, gbc, 0, "Kitap No:", txtKitapNo);
        formSatiriEkle(formPanel, gbc, 1, "Kitap Adı:", txtKitapAdi);
        formSatiriEkle(formPanel, gbc, 2, "Yazar:", txtYazar);
        formSatiriEkle(formPanel, gbc, 3, "Yayınevi:", txtYayinevi);

        JPanel butonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        butonPanel.setBackground(Color.WHITE);

        JButton btnEkle = butonOlustur("Kitap Ekle", KIRMIZI, Color.WHITE);
        JButton btnSil = butonOlustur("Kitap Sil", new Color(71, 85, 105), Color.WHITE);

        btnEkle.addActionListener(e -> kitapEkle());
        btnSil.addActionListener(e -> kitapSil());

        butonPanel.add(btnEkle);
        butonPanel.add(btnSil);

        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(12, 8, 2, 8);
        formPanel.add(butonPanel, gbc);

        ortaPanel.add(formPanel, BorderLayout.NORTH);

        // Tablo
        tabloModeli = new DefaultTableModel(new String[]{"Kitap No", "Kitap Adı", "Yazar", "Yayınevi", "Durum"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tblKitaplar = new JTable(tabloModeli);
        tblKitaplar.setRowHeight(24);
        tblKitaplar.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tblKitaplar.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        tblKitaplar.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        tblKitaplar.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int seciliSatir = tblKitaplar.getSelectedRow();
                if (seciliSatir >= 0) {
                    txtKitapNo.setText(String.valueOf(tabloModeli.getValueAt(seciliSatir, 0)));
                    txtKitapAdi.setText(String.valueOf(tabloModeli.getValueAt(seciliSatir, 1)));
                    txtYazar.setText(String.valueOf(tabloModeli.getValueAt(seciliSatir, 2)));
                    txtYayinevi.setText(String.valueOf(tabloModeli.getValueAt(seciliSatir, 3)));
                }
            }
        });

        JScrollPane scrollPane = new JScrollPane(tblKitaplar);
        TitledBorder tabloBaslik = BorderFactory.createTitledBorder("Kayıtlı Kitaplar");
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
        btn.setPreferredSize(new Dimension(130, 34));
        return btn;
    }

    private void kitapEkle() {
        String kitapNo = txtKitapNo.getText().trim();
        String kitapAdi = txtKitapAdi.getText().trim();
        String yazar = txtYazar.getText().trim();
        String yayinevi = txtYayinevi.getText().trim();

        if (kitapNo.isEmpty() || kitapAdi.isEmpty() || yazar.isEmpty() || yayinevi.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Lütfen tüm alanları doldurunuz.", "Eksik Bilgi", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (AnaEkran.kitapBul(kitapNo) != null) {
            JOptionPane.showMessageDialog(this, "Bu kitap numarasına sahip bir kayıt zaten var.", "Tekrarlı Kayıt", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Kitap yeniKitap = new Kitap(kitapNo, kitapAdi, yazar, yayinevi, "Rafta");
        AnaEkran.kitaplar.add(yeniKitap);
        AnaEkran.islemKaydiEkle(AnaEkran.bugunTarihi(), "Kitap Eklendi: " + yeniKitap.getKitapNo() + " - " + yeniKitap.getKitapAdi());
        AnaEkran.istatistikleriGuncelle();

        tabloyuYenile();
        alanlariTemizle();
        JOptionPane.showMessageDialog(this, "Kitap başarıyla eklendi.", "Bilgi", JOptionPane.INFORMATION_MESSAGE);
    }

    private void kitapSil() {
        int seciliSatir = tblKitaplar.getSelectedRow();
        String kitapNo = (seciliSatir >= 0)
                ? String.valueOf(tabloModeli.getValueAt(seciliSatir, 0))
                : txtKitapNo.getText().trim();

        if (kitapNo.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Lütfen tablodan bir kitap seçiniz veya Kitap No giriniz.", "Uyarı", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Kitap hedef = AnaEkran.kitapBul(kitapNo);
        if (hedef == null) {
            JOptionPane.showMessageDialog(this, "Kitap bulunamadı: " + kitapNo, "Hata", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if ("Ödünçte".equalsIgnoreCase(hedef.getDurum())) {
            JOptionPane.showMessageDialog(this, "Ödünçteki bir kitap silinemez. Önce iade alınmalıdır.", "Silme Engellendi", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int onay = JOptionPane.showConfirmDialog(
                this,
                hedef.getKitapAdi() + " (" + hedef.getKitapNo() + ") kaydı silinsin mi?",
                "Silme Onayı",
                JOptionPane.YES_NO_OPTION
        );
        if (onay == JOptionPane.YES_OPTION) {
            AnaEkran.kitaplar.remove(hedef);
            AnaEkran.islemKaydiEkle(AnaEkran.bugunTarihi(), "Kitap Silindi: " + hedef.getKitapNo() + " - " + hedef.getKitapAdi());
            AnaEkran.istatistikleriGuncelle();
            tabloyuYenile();
            alanlariTemizle();
        }
    }

    private void tabloyuYenile() {
        tabloModeli.setRowCount(0);
        for (Kitap k : AnaEkran.kitaplar) {
            tabloModeli.addRow(new Object[]{k.getKitapNo(), k.getKitapAdi(), k.getYazar(), k.getYayinevi(), k.getDurum()});
        }
    }

    private void alanlariTemizle() {
        txtKitapNo.setText("");
        txtKitapAdi.setText("");
        txtYazar.setText("");
        txtYayinevi.setText("");
        tblKitaplar.clearSelection();
        txtKitapNo.requestFocus();
    }
}
