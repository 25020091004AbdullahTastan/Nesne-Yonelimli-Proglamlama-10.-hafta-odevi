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
import java.time.LocalDate;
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
 * Kitap ödünç verme, iade alma ve ödünç kayıtlarını takip etme ekranı.
 */
public class OduncEkrani extends JFrame {

    private static final Color KIRMIZI = new Color(185, 28, 28);
    private static final Color ARKA_PLAN = new Color(245, 246, 248);

    private JTextField txtOgrenciNo;
    private JTextField txtKitapNo;
    private JTextField txtAlisTarihi;
    private JTextField txtTeslimTarihi;
    private JTable tblOdunc;
    private DefaultTableModel tabloModeli;

    public OduncEkrani() {
        bilesenleriOlustur();
        varsayilanTarihleriAyarla();
        tabloyuYenile();
    }

    private void bilesenleriOlustur() {
        setTitle("Ödünç İşlemleri");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(880, 560);
        setMinimumSize(new Dimension(740, 460));
        setLocationRelativeTo(null);

        JPanel anaPanel = new JPanel(new BorderLayout(0, 14));
        anaPanel.setBackground(ARKA_PLAN);
        anaPanel.setBorder(BorderFactory.createEmptyBorder(18, 22, 18, 22));

        // Başlık
        JLabel lblBaslik = new JLabel("ÖDÜNÇ İŞLEMLERİ", SwingConstants.CENTER);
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

        txtOgrenciNo = new JTextField(18);
        txtKitapNo = new JTextField(18);
        txtAlisTarihi = new JTextField(18);
        txtTeslimTarihi = new JTextField(18);

        formSatiriEkle(formPanel, gbc, 0, "Öğrenci No:", txtOgrenciNo);
        formSatiriEkle(formPanel, gbc, 1, "Kitap No:", txtKitapNo);
        formSatiriEkle(formPanel, gbc, 2, "Alış Tarihi (gg.aa.yyyy):", txtAlisTarihi);
        formSatiriEkle(formPanel, gbc, 3, "Teslim Tarihi (gg.aa.yyyy):", txtTeslimTarihi);

        JPanel butonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        butonPanel.setBackground(Color.WHITE);

        JButton btnOduncVer = butonOlustur("Kitap Ödünç Ver", KIRMIZI, Color.WHITE);
        JButton btnIadeEt = butonOlustur("Kitap İade Et", new Color(22, 101, 52), Color.WHITE);

        btnOduncVer.addActionListener(e -> kitapOduncVer());
        btnIadeEt.addActionListener(e -> kitapIadeEt());

        butonPanel.add(btnOduncVer);
        butonPanel.add(btnIadeEt);

        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(12, 8, 2, 8);
        formPanel.add(butonPanel, gbc);

        ortaPanel.add(formPanel, BorderLayout.NORTH);

        // Tablo
        tabloModeli = new DefaultTableModel(
                new String[]{"Öğrenci No", "Öğrenci Adı", "Kitap Adı", "Alış Tarihi", "Teslim Tarihi", "Durum"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tblOdunc = new JTable(tabloModeli);
        tblOdunc.setRowHeight(24);
        tblOdunc.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tblOdunc.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        tblOdunc.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        tblOdunc.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int seciliSatir = tblOdunc.getSelectedRow();
                if (seciliSatir >= 0 && seciliSatir < AnaEkran.oduncler.size()) {
                    Odunc secili = AnaEkran.oduncler.get(seciliSatir);
                    txtOgrenciNo.setText(secili.getOgrenciNo());
                    txtKitapNo.setText(secili.getKitapNo());
                    txtAlisTarihi.setText(secili.getAlisTarihi());
                    txtTeslimTarihi.setText(secili.getTeslimTarihi());
                }
            }
        });

        JScrollPane scrollPane = new JScrollPane(tblOdunc);
        TitledBorder tabloBaslik = BorderFactory.createTitledBorder("Ödünç Kayıtları");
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
        btn.setPreferredSize(new Dimension(160, 34));
        return btn;
    }

    private void varsayilanTarihleriAyarla() {
        LocalDate bugun = LocalDate.now();
        txtAlisTarihi.setText(bugun.format(AnaEkran.TARIH_FORMAT));
        txtTeslimTarihi.setText(bugun.plusDays(14).format(AnaEkran.TARIH_FORMAT));
    }

    private void kitapOduncVer() {
        String ogrenciNo = txtOgrenciNo.getText().trim();
        String kitapNo = txtKitapNo.getText().trim();
        String alisTarihi = txtAlisTarihi.getText().trim();
        String teslimTarihi = txtTeslimTarihi.getText().trim();

        if (ogrenciNo.isEmpty() || kitapNo.isEmpty() || alisTarihi.isEmpty() || teslimTarihi.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Lütfen tüm alanları doldurunuz.", "Eksik Bilgi", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Ogrenci ogrenci = AnaEkran.ogrenciBul(ogrenciNo);
        if (ogrenci == null) {
            JOptionPane.showMessageDialog(this, "Kayıtlı öğrenci bulunamadı: " + ogrenciNo, "Hata", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Kitap kitap = AnaEkran.kitapBul(kitapNo);
        if (kitap == null) {
            JOptionPane.showMessageDialog(this, "Kayıtlı kitap bulunamadı: " + kitapNo, "Hata", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if ("Ödünçte".equalsIgnoreCase(kitap.getDurum())) {
            JOptionPane.showMessageDialog(this, "Bu kitap şu anda ödünçte. İade edilmeden tekrar verilemez.", "Uyarı", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Odunc yeniOdunc = new Odunc(
                ogrenci.getOgrenciNo(),
                ogrenci.getTamAd(),
                kitap.getKitapNo(),
                kitap.getKitapAdi(),
                alisTarihi,
                teslimTarihi,
                "Ödünçte"
        );

        AnaEkran.oduncler.add(yeniOdunc);
        kitap.setDurum("Ödünçte");

        AnaEkran.islemKaydiEkle(
                alisTarihi,
                "Kitap Ödünç Verildi: " + ogrenci.getTamAd() + " (" + ogrenci.getOgrenciNo() + ") -> "
                        + kitap.getKitapAdi() + " (" + kitap.getKitapNo() + "), Teslim: " + teslimTarihi
        );
        AnaEkran.istatistikleriGuncelle();

        tabloyuYenile();
        alanlariTemizle();
        JOptionPane.showMessageDialog(this, "Kitap başarıyla ödünç verildi.", "Bilgi", JOptionPane.INFORMATION_MESSAGE);
    }

    private void kitapIadeEt() {
        Odunc hedefOdunc = null;
        int seciliSatir = tblOdunc.getSelectedRow();

        if (seciliSatir >= 0 && seciliSatir < AnaEkran.oduncler.size()) {
            hedefOdunc = AnaEkran.oduncler.get(seciliSatir);
        } else {
            String kitapNo = txtKitapNo.getText().trim();
            String ogrenciNo = txtOgrenciNo.getText().trim();
            if (kitapNo.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Lütfen tablodan bir kayıt seçiniz veya Kitap No giriniz.", "Uyarı", JOptionPane.WARNING_MESSAGE);
                return;
            }
            for (Odunc od : AnaEkran.oduncler) {
                boolean kitapEslesiyor = od.getKitapNo().equalsIgnoreCase(kitapNo);
                boolean ogrenciEslesiyor = ogrenciNo.isEmpty() || od.getOgrenciNo().equalsIgnoreCase(ogrenciNo);
                if (kitapEslesiyor && ogrenciEslesiyor && "Ödünçte".equalsIgnoreCase(od.getDurum())) {
                    hedefOdunc = od;
                    break;
                }
            }
        }

        if (hedefOdunc == null) {
            JOptionPane.showMessageDialog(this, "Aktif bir ödünç kaydı bulunamadı.", "Uyarı", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if ("İade Edildi".equalsIgnoreCase(hedefOdunc.getDurum())) {
            JOptionPane.showMessageDialog(this, "Bu kayıt zaten iade edilmiş.", "Bilgi", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        hedefOdunc.setDurum("İade Edildi");
        Kitap kitap = AnaEkran.kitapBul(hedefOdunc.getKitapNo());
        if (kitap != null) {
            kitap.setDurum("Rafta");
        }

        AnaEkran.islemKaydiEkle(
                AnaEkran.bugunTarihi(),
                "Kitap İade Edildi: " + hedefOdunc.getOgrenciAdi() + " (" + hedefOdunc.getOgrenciNo() + ") -> "
                        + hedefOdunc.getKitapAdi() + " (" + hedefOdunc.getKitapNo() + ")"
        );
        AnaEkran.istatistikleriGuncelle();

        tabloyuYenile();
        alanlariTemizle();
        JOptionPane.showMessageDialog(this, "Kitap başarıyla iade alındı.", "Bilgi", JOptionPane.INFORMATION_MESSAGE);
    }

    private void tabloyuYenile() {
        tabloModeli.setRowCount(0);
        for (Odunc od : AnaEkran.oduncler) {
            tabloModeli.addRow(new Object[]{
                od.getOgrenciNo(),
                od.getOgrenciAdi(),
                od.getKitapAdi(),
                od.getAlisTarihi(),
                od.getTeslimTarihi(),
                od.getDurum()
            });
        }
    }

    private void alanlariTemizle() {
        txtOgrenciNo.setText("");
        txtKitapNo.setText("");
        varsayilanTarihleriAyarla();
        tblOdunc.clearSelection();
        txtOgrenciNo.requestFocus();
    }
}
