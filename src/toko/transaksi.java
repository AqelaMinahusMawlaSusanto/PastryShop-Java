package toko;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import toko.koneksi;
import java.awt.Font;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;


/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
/**
 *
 * @author minah
 */
public class transaksi extends javax.swing.JFrame {

    private DefaultTableModel model = null;
    private PreparedStatement stat;
    private ResultSet rs;
    koneksi k = new koneksi();
    private static String transactionID;
    private static String user_id;

    public static void setTransactionID(String id) {
        transactionID = id;
    }

    public static String getTransactionID() {
        return transactionID;
    }
    
    public static String getCashierId() {
        return user_id;
    }

    public static void setCashierId(String cashierId) {
        user_id = cashierId;
    }

    public void kosongkanKeranjang() {
        try {
            k.connect(); // pastikan koneksi aktif
            this.stat = k.getConnection().prepareStatement("DELETE FROM keranjang");
            stat.executeUpdate();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal mengosongkan keranjang: " + e.getMessage());
        }
    }

    public void refreshTable() {
        model = new DefaultTableModel();
        model.addColumn("No.");
        model.addColumn("ID Keranjang");
        model.addColumn("ID Barang");
        model.addColumn("Nama Barang");
        model.addColumn("Jumlah Barang");
        model.addColumn("Subtotal");

        tabelKeranjang.setModel(model);

        try {
            this.stat = k.getConnection().prepareStatement("SELECT\n"
                    + "    k.id_keranjang,\n"
                    + "    k.id_barang,\n"
                    + "    b.nama_barang,\n"
                    + "    k.jumlah_barang,\n"
                    + "    b.harga * k.jumlah_barang AS subtotal\n"
                    + "FROM\n"
                    + "    keranjang k\n"
                    + "JOIN\n"
                    + "    barang b ON k.id_barang = b.id_barang;");
            this.rs = this.stat.executeQuery();
            int i = 1;
            while (rs.next()) {
                Object[] data = {
                    i++,
                    rs.getInt("id_keranjang"),
                    rs.getInt("id_barang"),
                    rs.getString("nama_barang"),
                    rs.getInt("jumlah_barang"),
                    rs.getInt("subtotal")
                };
                model.addRow(data);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        } finally {
            int totalSubtotal = 0;
            for (int i = 0; i < model.getRowCount(); i++) {
                int subtotal = (int) model.getValueAt(i, 5);
                totalSubtotal += subtotal;
            }
            txtTotal.setText(String.valueOf(totalSubtotal));
        }
        TableColumn idTransaksiColumn = tabelKeranjang.getColumnModel().getColumn(1);
        idTransaksiColumn.setMinWidth(0);
        idTransaksiColumn.setMaxWidth(0);
        idTransaksiColumn.setWidth(0);
        idTransaksiColumn.setPreferredWidth(0);

        TableColumn idmakananColumn = tabelKeranjang.getColumnModel().getColumn(2);
        idmakananColumn.setMinWidth(0);
        idmakananColumn.setMaxWidth(0);
        idmakananColumn.setWidth(0);
        idmakananColumn.setPreferredWidth(0);
    }

    public void tambah_barang(int id_barang, int jumlah_barang) {
        try {
            this.stat = k.getConnection().prepareStatement("SELECT jumlah_barang FROM keranjang WHERE id_barang = ?");
            stat.setInt(1, id_barang);
            ResultSet rs = stat.executeQuery();

            if (rs.next()) {
                // Barang sudah ada, ambil jumlah lama dan tambahkan jumlah baru
                int jumlahLama = rs.getInt("jumlah_barang");
                int jumlahBaru = jumlahLama + jumlah_barang;

                // Update jumlah_barang
                this.stat = k.getConnection().prepareStatement("UPDATE keranjang SET jumlah_barang = ? WHERE id_barang = ?");
                stat.setInt(1, jumlahBaru);
                stat.setInt(2, id_barang);
                stat.executeUpdate();

//                JOptionPane.showMessageDialog(null, "Jumlah barang berhasil diperbarui di keranjang");
            } else {
                // Barang belum ada, lakukan insert baru
                this.stat = k.getConnection().prepareStatement("INSERT INTO keranjang VALUES (?, ?, ?)");
                stat.setInt(1, 0); // jika kolom id_keranjang auto_increment, bisa diganti NULL atau dibiarkan
                stat.setInt(2, id_barang);
                stat.setInt(3, jumlah_barang);
                stat.executeUpdate();

//                JOptionPane.showMessageDialog(null, "Barang berhasil ditambahkan ke keranjang");
            }

        } catch (NumberFormatException nfe) {
            JOptionPane.showMessageDialog(null, "Value input tidak valid");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        } finally {
            refreshTable();
        }
    }

    /**
     * Creates new form transaksi
     */
    public transaksi() {
        initComponents();
        k.connect();
        kosongkanKeranjang(); // Tambahkan ini agar keranjang kosong saat pertama kali form dibuka
        refreshTable();
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        jLabel19 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tabelKeranjang = new javax.swing.JTable();
        txtCash = new javax.swing.JTextField();
        txtTotal = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        txtChange = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTextArea1 = new javax.swing.JTextArea();
        jLabel18 = new javax.swing.JLabel();
        btnPay = new javax.swing.JButton();
        jPanel4 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        barang1 = new javax.swing.JLabel();
        barang3 = new javax.swing.JLabel();
        barang6 = new javax.swing.JLabel();
        barang4 = new javax.swing.JLabel();
        barang2 = new javax.swing.JLabel();
        barang5 = new javax.swing.JLabel();
        jPanel6 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jPanel9 = new javax.swing.JPanel();
        jLabel26 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        txtIdKeranjang = new javax.swing.JTextField();
        jLabel21 = new javax.swing.JLabel();
        txtJumlah = new javax.swing.JTextField();
        txtUbah = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel2.setBackground(new java.awt.Color(248, 244, 236));

        jLabel19.setText("Cash");

        tabelKeranjang.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        tabelKeranjang.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tabelKeranjangMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(tabelKeranjang);

        txtCash.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtCashActionPerformed(evt);
            }
        });
        txtCash.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtCashKeyReleased(evt);
            }
        });

        txtTotal.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtTotalActionPerformed(evt);
            }
        });

        jLabel1.setText("Change");

        jTextArea1.setColumns(20);
        jTextArea1.setRows(5);
        jScrollPane1.setViewportView(jTextArea1);

        jLabel18.setText("Total");

        btnPay.setText("Pay");
        btnPay.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPayActionPerformed(evt);
            }
        });

        jPanel4.setBackground(new java.awt.Color(247, 65, 143));

        jLabel2.setFont(new java.awt.Font("Segoe UI Black", 0, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("FOOD");

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addContainerGap(35, Short.MAX_VALUE)
                .addComponent(jLabel2)
                .addGap(33, 33, 33))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addContainerGap(9, Short.MAX_VALUE)
                .addComponent(jLabel2)
                .addContainerGap())
        );

        barang1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/0.png"))); // NOI18N
        barang1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                barang1MouseClicked(evt);
            }
        });

        barang3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/4(1).png"))); // NOI18N
        barang3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                barang3MouseClicked(evt);
            }
        });

        barang6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/7.png"))); // NOI18N
        barang6.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                barang6MouseClicked(evt);
            }
        });

        barang4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/6(1).png"))); // NOI18N
        barang4.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                barang4MouseClicked(evt);
            }
        });

        barang2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/5.png"))); // NOI18N
        barang2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                barang2MouseClicked(evt);
            }
        });

        barang5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/3(1).png"))); // NOI18N
        barang5.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                barang5MouseClicked(evt);
            }
        });

        jPanel6.setBackground(new java.awt.Color(255, 153, 204));

        jLabel4.setFont(new java.awt.Font("Bells Morten", 1, 48)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(204, 0, 102));
        jLabel4.setText("PASTRY STORE");
        jLabel4.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);

        jPanel9.setBackground(new java.awt.Color(255, 204, 255));

        javax.swing.GroupLayout jPanel9Layout = new javax.swing.GroupLayout(jPanel9);
        jPanel9.setLayout(jPanel9Layout);
        jPanel9Layout.setHorizontalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jPanel9Layout.setVerticalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 23, Short.MAX_VALUE)
        );

        jLabel26.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/Pastel Lingkaran Bolu Kukus Logo (100 x 100 piksel).png"))); // NOI18N
        jLabel26.setText("jLabel4");

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel26, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel4)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addComponent(jPanel9, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel26, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel4)
                        .addGap(14, 14, 14)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel9, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12))
        );

        jLabel20.setText("ID Keranjang");

        txtIdKeranjang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtIdKeranjangActionPerformed(evt);
            }
        });

        jLabel21.setText("Jumlah Makanan");

        txtJumlah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtJumlahActionPerformed(evt);
            }
        });

        txtUbah.setText("Ubah Makanan");
        txtUbah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtUbahActionPerformed(evt);
            }
        });

        jButton1.setText("Hapus Makanan");
        jButton1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jButton1MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(barang5, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(barang3, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(barang6, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(barang1, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(barang2, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(barang4, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(8, 8, 8)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel20)
                            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel21)
                                    .addGroup(jPanel2Layout.createSequentialGroup()
                                        .addGap(90, 90, 90)
                                        .addComponent(txtJumlah, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGroup(jPanel2Layout.createSequentialGroup()
                                    .addGap(90, 90, 90)
                                    .addComponent(txtIdKeranjang, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtUbah, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jButton1, javax.swing.GroupLayout.DEFAULT_SIZE, 124, Short.MAX_VALUE)))
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 350, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel18)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnPay, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 350, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addGroup(jPanel2Layout.createSequentialGroup()
                            .addComponent(jLabel19)
                            .addGap(65, 65, 65)
                            .addComponent(txtCash, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(jPanel2Layout.createSequentialGroup()
                            .addComponent(jLabel1)
                            .addGap(50, 50, 50)
                            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(txtTotal, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(txtChange, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addGap(36, 36, 36))
            .addComponent(jPanel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(36, 36, 36)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 380, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 380, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel19)
                            .addComponent(txtCash, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel20)
                            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(txtIdKeranjang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(txtUbah))))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(barang1, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(barang2, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(barang6, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(barang5, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(barang3, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addComponent(barang4, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(30, 30, 30)
                        .addComponent(btnPay, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addComponent(txtChange, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel21)
                            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(txtJumlah, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jButton1)))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel18)
                            .addComponent(txtTotal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(0, 39, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1100, Short.MAX_VALUE)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 701, Short.MAX_VALUE)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void barang1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_barang1MouseClicked
        int id_barang = 1, jumlah_barang = 1;
        tambah_barang(id_barang, jumlah_barang);
    }//GEN-LAST:event_barang1MouseClicked

    private void barang2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_barang2MouseClicked
        int id_barang = 2, jumlah_barang = 1;
        tambah_barang(id_barang, jumlah_barang);
    }//GEN-LAST:event_barang2MouseClicked

    private void barang4MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_barang4MouseClicked
        int id_barang = 3, jumlah_barang = 1;
        tambah_barang(id_barang, jumlah_barang);
    }//GEN-LAST:event_barang4MouseClicked

    private void barang5MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_barang5MouseClicked
        int id_barang = 4, jumlah_barang = 1;
        tambah_barang(id_barang, jumlah_barang);
    }//GEN-LAST:event_barang5MouseClicked

    private void barang3MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_barang3MouseClicked
        int id_barang = 5, jumlah_barang = 1;
        tambah_barang(id_barang, jumlah_barang);
    }//GEN-LAST:event_barang3MouseClicked

    private void barang6MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_barang6MouseClicked
        int id_barang = 6, jumlah_barang = 1;
        tambah_barang(id_barang, jumlah_barang);
    }//GEN-LAST:event_barang6MouseClicked

    private void tabelKeranjangMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tabelKeranjangMouseClicked
        txtIdKeranjang.setText(model.getValueAt(tabelKeranjang.getSelectedRow(), 1).toString());
        txtJumlah.setText(model.getValueAt(tabelKeranjang.getSelectedRow(), 4).toString());
    }//GEN-LAST:event_tabelKeranjangMouseClicked
    public String generateStruk(int cash, int kembalian) {
        StringBuilder struk = new StringBuilder();
        struk.append("           Pastry Store\n");
        struk.append("        Jl. Gunung Anyar 12\n\n");
        struk.append(String.format("%-20s %s\n", "Nama Produk", "Harga"));
        struk.append("----------------------------------\n");

        for (int i = 0; i < tabelKeranjang.getRowCount(); i++) {
            String nama = tabelKeranjang.getValueAt(i, 3).toString();
            int subtotal = Integer.parseInt(tabelKeranjang.getValueAt(i, 5).toString());
            struk.append(String.format("%-20s Rp.%-6d\n", nama, subtotal));
        }

        struk.append("\n----------------------------------\n");
        struk.append(String.format("%-10s : Rp.%d\n", "Total", Integer.parseInt(txtTotal.getText())));
        struk.append(String.format("%-10s : Rp.%d\n", "Cash", cash));
        struk.append("\n");
        struk.append("----------------------------------\n");
        struk.append(String.format("%-10s : Rp.%d\n", "Kembali", kembalian));

        return struk.toString();
    }


    private void btnPayActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPayActionPerformed
        try {
            int paytotal = Integer.parseInt(txtCash.getText());
            int total = Integer.parseInt(txtTotal.getText());
//            String cashierId = chekout_transaksi.getCashierId();
//            String memberName = text_nama_pelanggan.getText();
            if (paytotal < total || paytotal == 0) {
                JOptionPane.showMessageDialog(null, "Total bayar kurang");
            } else {
                java.util.Date date = new java.util.Date();
                java.sql.Date sqlDate = new java.sql.Date(date.getTime());
                this.stat = k.getConnection().prepareStatement("INSERT INTO transaksi (id_user, tanggal_pembelian, total, bayar) VALUES (?, ?, ?, ?)", Statement.RETURN_GENERATED_KEYS);
                stat.setString(1, "1");
                stat.setDate(2, sqlDate);
                stat.setInt(3, total);
                stat.setInt(4, paytotal);
                stat.executeUpdate();

                // Dapatkan ID transaksi yang baru saja dihasilkan
                ResultSet generatedKeys = stat.getGeneratedKeys();
                if (generatedKeys.next()) {
                    int transactionId = generatedKeys.getInt(1);

                    // Set TransactionID to TransactionData
                    setTransactionID(String.valueOf(transactionId));

                    // Ambil semua item di keranjang
                    for (int i = 0; i < tabelKeranjang.getRowCount(); i++) {
                        String itemId = tabelKeranjang.getValueAt(i, 2).toString();
                        int qty = Integer.parseInt(tabelKeranjang.getValueAt(i, 4).toString());
                        int subtotal = Integer.parseInt(tabelKeranjang.getValueAt(i, 5).toString());

                        // Masukkan data ke tabel detailtransactions
                        String detailQuery = "INSERT INTO detail (id_transaksi, id_barang, jumlah_barang, subtotal) VALUES (?, ?, ?, ?)";
                        PreparedStatement detailPstmt = k.getConnection().prepareStatement(detailQuery);
                        detailPstmt.setInt(1, transactionId);
                        detailPstmt.setString(2, itemId);
                        detailPstmt.setInt(3, qty);
                        detailPstmt.setInt(4, subtotal);
                        detailPstmt.executeUpdate();
                    }

                    // Kosongkan tabel carts
                    String truncateQuery = "TRUNCATE TABLE keranjang";
                    PreparedStatement truncatePstmt = k.getConnection().prepareStatement(truncateQuery);
                    truncatePstmt.executeUpdate();
                }

                JOptionPane.showMessageDialog(null, "Checkout Berhasil");
                refreshTable();
                this.setVisible(false);
                new struk().setVisible(true);
            }
        } catch (NumberFormatException nbr) {
            JOptionPane.showMessageDialog(null, "Value yang dibutuhkan tidak valid");
        } catch (SQLException ex) {
            Logger.getLogger(transaksi.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_btnPayActionPerformed

    private void txtCashKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtCashKeyReleased
        try {
            int total = Integer.parseInt(txtTotal.getText());
            int cash = Integer.parseInt(txtCash.getText());

            if (cash >= total) {
                int change = cash - total;
                txtChange.setText(String.valueOf(change));
            } else {
                txtChange.setText("0");
            }
        } catch (NumberFormatException e) {
            txtChange.setText("0");
        }
        // TODO add your handling code here:
    }//GEN-LAST:event_txtCashKeyReleased

    private void txtCashActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCashActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtCashActionPerformed

    private void txtTotalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTotalActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtTotalActionPerformed

    private void txtIdKeranjangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtIdKeranjangActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtIdKeranjangActionPerformed

    private void txtJumlahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtJumlahActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtJumlahActionPerformed

    private void txtUbahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtUbahActionPerformed
        try {
            int jumlah = Integer.parseInt(txtJumlah.getText());
            if (jumlah <= 0 || jumlah <= 0) {
                JOptionPane.showMessageDialog(null, "Value Input tidak valid");
            } else {
                this.stat = k.getConnection().prepareStatement("update keranjang set jumlah_barang=? where id_keranjang=?");
                stat.setInt(1, jumlah);

                stat.setInt(2, Integer.parseInt(txtIdKeranjang.getText()));
                stat.executeUpdate();
                JOptionPane.showMessageDialog(null, "Berhasil Input Keranjang");
            }
        } catch (NumberFormatException nfe) {
            JOptionPane.showMessageDialog(null, "Value Input tidak valid");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        } finally {
            refreshTable();

        }
    }//GEN-LAST:event_txtUbahActionPerformed

    private void jButton1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton1MouseClicked
        try {
            if (txtIdKeranjang.getText() == null || txtIdKeranjang.getText().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Value Input tidak valid");
            } else {
                int dialogResult = JOptionPane.showConfirmDialog(null, "Apakah anda yakin akan menghapus data keranjang ini?", "Warning", JOptionPane.YES_NO_OPTION);
                if (dialogResult == JOptionPane.YES_OPTION) {
                    this.stat = k.getConnection().prepareStatement("delete from keranjang where id_keranjang=?");
                    stat.setString(1, txtIdKeranjang.getText().toString());
                    stat.executeUpdate();
                    refreshTable();
                    JOptionPane.showMessageDialog(null, "Berhasil Hapus Keranjang");
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }//GEN-LAST:event_jButton1MouseClicked

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(transaksi.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(transaksi.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(transaksi.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(transaksi.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new transaksi().setVisible(true);
            }
        });
    }


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel barang1;
    private javax.swing.JLabel barang2;
    private javax.swing.JLabel barang3;
    private javax.swing.JLabel barang4;
    private javax.swing.JLabel barang5;
    private javax.swing.JLabel barang6;
    private javax.swing.JButton btnPay;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTextArea jTextArea1;
    private javax.swing.JTable tabelKeranjang;
    private javax.swing.JTextField txtCash;
    private javax.swing.JTextField txtChange;
    private javax.swing.JTextField txtIdKeranjang;
    private javax.swing.JTextField txtJumlah;
    private javax.swing.JTextField txtTotal;
    private javax.swing.JButton txtUbah;
    // End of variables declaration//GEN-END:variables
}
