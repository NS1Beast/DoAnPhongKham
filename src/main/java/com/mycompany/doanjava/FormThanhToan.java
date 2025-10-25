/*
 * Click nbfs:
 * Click nbfs:
 */
package com.mycompany.doanjava;

import com.mycompany.doanjava.controller.CartItemControl;
import com.mycompany.doanjava.model.Appointment;
import com.mycompany.doanjava.model.Customer;
import com.mycompany.doanjava.model.MedicalRecord;
import com.mycompany.doanjava.model.Medicine;
import com.mycompany.doanjava.model.Prescription;
import com.mycompany.doanjava.model.PrescriptionDetail;
import com.mycompany.doanjava.model.Score;
import com.mycompany.doanjava.model.User;
import com.mycompany.doanjava.model.Voucher;
import com.mycompany.doanjava.util.HibernateUtil;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.io.File;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import javax.swing.BoxLayout;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.BorderFactory;
import java.util.HashMap;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.itextpdf.io.font.constants.StandardFonts;
import com.itextpdf.kernel.font.PdfFont;
import com.itextpdf.kernel.font.PdfFontFactory;
import com.itextpdf.kernel.geom.PageSize;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Cell;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import com.itextpdf.layout.properties.TextAlignment;
import com.itextpdf.layout.properties.UnitValue;
import com.itextpdf.layout.borders.SolidBorder;
import com.itextpdf.kernel.colors.ColorConstants;
import com.itextpdf.layout.borders.Border;

/**
 *
 * @author USER
 */
public class FormThanhToan extends javax.swing.JFrame {

    private Pharmacy parentForm;
    private User currentUser;
    private Customer currentCustomer;
    private Map<Integer, CartItemControl> cart;
    private BigDecimal originalTotal;
    private BigDecimal discountedTotal;
    private Voucher appliedVoucher;

    private boolean daThanhToan = false;
    private Prescription savedPrescription = null;

    private final Locale VIETNAM = new Locale("vi", "VN");
    private final NumberFormat CURRENCY_FORMATTER = NumberFormat.getCurrencyInstance(VIETNAM);
    private final String CHUA_CAP_NHAT = "chưa cập nhật";

    private JScrollPane jScrollPane;

    public FormThanhToan(Pharmacy parentForm, User user, Customer customer, Map<Integer, CartItemControl> cart, BigDecimal originalTotal, BigDecimal discountedTotal, Voucher voucher) {
        this.parentForm = parentForm;
        this.currentUser = user;
        this.currentCustomer = customer;
        this.cart = cart;
        this.originalTotal = originalTotal;
        this.discountedTotal = discountedTotal;
        this.appliedVoucher = voucher;

        initComponents();

        this.setLocationRelativeTo(null);
        bt_XuatHoaDon.setEnabled(false);

        panel_ListMua.setLayout(new BoxLayout(panel_ListMua, BoxLayout.Y_AXIS));

        loadDataIntoForm();
    }

    public FormThanhToan() {
        initComponents();
    }

    private void loadDataIntoForm() {
        if (currentCustomer == null || currentUser == null || cart == null) {
            JOptionPane.showMessageDialog(this, "Lỗi tải dữ liệu thanh toán.", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        lbl_Ten.setText(currentUser.getFullName());
        lbl_SoDienThoat.setText(currentCustomer.getPhone());
        lbl_DiaChi.setText(currentCustomer.getAddress());

        panel_ListMua.removeAll();
        for (CartItemControl item : cart.values()) {

            JPanel itemPanel = new JPanel(new BorderLayout(10, 0));
            itemPanel.setMaximumSize(new Dimension(Short.MAX_VALUE, 30));
            itemPanel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

            JLabel lblTen = new JLabel(String.format("%s (x%d)", item.getMedicine().getMedicineName(), item.getQuantity()));
            JLabel lblGia = new JLabel(CURRENCY_FORMATTER.format(item.getSubtotal()));
            lblGia.setHorizontalAlignment(SwingConstants.RIGHT);

            itemPanel.add(lblTen, BorderLayout.CENTER);
            itemPanel.add(lblGia, BorderLayout.EAST);
            panel_ListMua.add(itemPanel);
        }
        panel_ListMua.revalidate();
        panel_ListMua.repaint();

        lb_Tong.setText(CURRENCY_FORMATTER.format(originalTotal));

        if (appliedVoucher != null) {
            lb_MucGiam.setText(String.format("Giảm %d%% (Voucher)", appliedVoucher.getMucGiam()));
        } else {
            lb_MucGiam.setText("Không áp dụng");
        }

        lb_TongSauGiam.setText(CURRENCY_FORMATTER.format(discountedTotal));

        int diemTichLuy = (int) Math.floor(originalTotal.doubleValue() / 10000);
        lb_Diem.setText(String.valueOf(diemTichLuy) + " điểm");
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        bt_XacNhan = new javax.swing.JButton();
        bt_Huy = new javax.swing.JButton();
        bt_XuatHoaDon = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        lbl_DiaChi = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        lbl_Ten = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        lbl_SoDienThoat = new javax.swing.JLabel();
        lb_Tong = new javax.swing.JLabel();
        lb_TongSauGiam = new javax.swing.JLabel();
        lb_Diem = new javax.swing.JLabel();
        lb_MucGiam = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        panel_ListMua = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/icons8-bill-100.png"))); // NOI18N
        jLabel1.setText("Thông tin hóa dơn");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 10, 242, -1));

        bt_XacNhan.setText("Thanh toán");
        bt_XacNhan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bt_XacNhanActionPerformed(evt);
            }
        });
        getContentPane().add(bt_XacNhan, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 330, -1, -1));

        bt_Huy.setText("Hủy");
        bt_Huy.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bt_HuyActionPerformed(evt);
            }
        });
        getContentPane().add(bt_Huy, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 330, 92, -1));

        bt_XuatHoaDon.setText("Xuất hóa đơn");
        bt_XuatHoaDon.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bt_XuatHoaDonActionPerformed(evt);
            }
        });
        getContentPane().add(bt_XuatHoaDon, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 360, -1, -1));

        jLabel2.setText("Khi thanh toán thành công thì có thể xuất hóa đơn");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(416, 411, -1, -1));

        jLabel3.setText("Tổng: ");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 210, 37, -1));

        jLabel4.setText("Đã giảm:");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 230, -1, -1));

        jLabel5.setText("Tổng sau giảm:");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 260, -1, -1));

        jLabel6.setText("Điểm tích được:");
        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 290, 93, -1));

        jLabel7.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabel7.setText("Địa chỉ:");
        getContentPane().add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 150, 52, -1));

        lbl_DiaChi.setText("DiaChi");
        getContentPane().add(lbl_DiaChi, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 150, -1, -1));

        jLabel8.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabel8.setText("Tên: ");
        getContentPane().add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 120, 41, -1));

        lbl_Ten.setText("Ten");
        getContentPane().add(lbl_Ten, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 120, -1, -1));

        jLabel9.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabel9.setText("Số Điện Thoại:");
        getContentPane().add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 180, 94, -1));

        lbl_SoDienThoat.setText("SDT");
        getContentPane().add(lbl_SoDienThoat, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 180, -1, -1));

        lb_Tong.setText("Tong");
        getContentPane().add(lb_Tong, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 210, 43, -1));

        lb_TongSauGiam.setText("Tong");
        getContentPane().add(lb_TongSauGiam, new org.netbeans.lib.awtextra.AbsoluteConstraints(530, 260, 43, -1));

        lb_Diem.setText("Diem");
        getContentPane().add(lb_Diem, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 290, 43, -1));

        lb_MucGiam.setText("Giam");
        getContentPane().add(lb_MucGiam, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 230, 43, -1));

        panel_ListMua.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));

        javax.swing.GroupLayout panel_ListMuaLayout = new javax.swing.GroupLayout(panel_ListMua);
        panel_ListMua.setLayout(panel_ListMuaLayout);
        panel_ListMuaLayout.setHorizontalGroup(
            panel_ListMuaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 361, Short.MAX_VALUE)
        );
        panel_ListMuaLayout.setVerticalGroup(
            panel_ListMuaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 446, Short.MAX_VALUE)
        );

        jScrollPane1.setViewportView(panel_ListMua);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 0, 381, 452));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void bt_XacNhanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bt_XacNhanActionPerformed

        int confirm = JOptionPane.showConfirmDialog(this,
                "Xác nhận thanh toán số tiền: " + CURRENCY_FORMATTER.format(discountedTotal) + "?",
                "Xác Nhận Thanh Toán",
                JOptionPane.YES_NO_OPTION);

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        Session session = null;
        Transaction tx = null;

        try {
            session = HibernateUtil.getSessionFactory().openSession();
            tx = session.beginTransaction();

            Appointment appt = new Appointment();
            appt.setPatient(currentCustomer);
            appt.setDoctorName("Bán tại quầy");
            appt.setSpecialty("Dược phẩm");
            appt.setAppointmentDate(new Date());
            appt.setStatus("Confirmed");
            session.persist(appt);

            MedicalRecord record = new MedicalRecord();
            record.setAppointment(appt);
            record.setDiagnosis("Mua thuốc không kê đơn");
            session.persist(record);

            Prescription prescription = new Prescription();
            prescription.setMedicalRecord(record);
            prescription.setCustomer(currentCustomer);
            session.persist(prescription);

            for (CartItemControl item : cart.values()) {
                Medicine med = item.getMedicine();
                int quantity = item.getQuantity();

                PrescriptionDetail detail = new PrescriptionDetail();
                detail.setPrescriptionID(prescription.getPrescriptionID());
                detail.setMedicineID(med.getMedicineID());
                detail.setQuantity(quantity);
                detail.setUsageNote("Theo chỉ dẫn");
                session.persist(detail);
            }

            if (appliedVoucher != null) {
                Voucher voucherToUpdate = session.get(Voucher.class, appliedVoucher.getVoucherID());
                if (voucherToUpdate != null && voucherToUpdate.getLuotSuDung() > 0) {
                    voucherToUpdate.setLuotSuDung(voucherToUpdate.getLuotSuDung() - 1);
                    session.merge(voucherToUpdate);
                }
            }

            int diemTichLuy = (int) Math.floor(originalTotal.doubleValue() / 10000);
            if (diemTichLuy > 0) {

                Score score = session.createQuery("FROM Score s WHERE s.customer.PatientID = :customerId", Score.class)
                        .setParameter("customerId", currentCustomer.getPatientID())
                        .uniqueResult();

                if (score == null) {
                    score = new Score();
                    score.setCustomer(currentCustomer);
                    score.setTotalSpent(originalTotal);
                    score.setPoints(diemTichLuy);
                    session.persist(score);
                } else {
                    score.setTotalSpent(score.getTotalSpent().add(originalTotal));
                    score.setPoints(score.getPoints() + diemTichLuy);
                    session.merge(score);
                }
            }

            tx.commit();

            this.daThanhToan = true;
            this.savedPrescription = prescription;

            bt_XacNhan.setEnabled(false);
            bt_XuatHoaDon.setEnabled(true);

            JOptionPane.showMessageDialog(this, "Thanh toán thành công!");

        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Lỗi khi xử lý thanh toán: " + e.getMessage(), "Lỗi Hệ Thống", JOptionPane.ERROR_MESSAGE);
        } finally {
            if (session != null) {
                session.close();
            }
        }
    }//GEN-LAST:event_bt_XacNhanActionPerformed

    private void bt_XuatHoaDonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bt_XuatHoaDonActionPerformed
        if (!daThanhToan || savedPrescription == null) {
            JOptionPane.showMessageDialog(this, "Bạn phải thanh toán thành công trước khi xuất hóa đơn.", "Chưa Thanh Toán", JOptionPane.WARNING_MESSAGE);
            return;
        }

        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Chọn nơi lưu hóa đơn");
        fileChooser.setSelectedFile(new File("HoaDon_" + savedPrescription.getPrescriptionID() + ".pdf"));
        fileChooser.setFileFilter(new FileNameExtensionFilter("PDF Files", "pdf"));

        int userSelection = fileChooser.showSaveDialog(this);

        if (userSelection == JFileChooser.APPROVE_OPTION) {
            File fileToSave = fileChooser.getSelectedFile();
            if (!fileToSave.getAbsolutePath().toLowerCase().endsWith(".pdf")) {
                fileToSave = new File(fileToSave.getAbsolutePath() + ".pdf");
            }

            try {
                generatePDF(fileToSave.getAbsolutePath());
                JOptionPane.showMessageDialog(this, "Đã xuất hóa đơn thành công:\n" + fileToSave.getAbsolutePath());
            } catch (Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(this, "Lỗi khi tạo file PDF: " + e.getMessage(), "Lỗi Xuất File", JOptionPane.ERROR_MESSAGE);
            }
        }
    }//GEN-LAST:event_bt_XuatHoaDonActionPerformed

    private void bt_HuyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bt_HuyActionPerformed
        this.dispose();
        parentForm.setVisible(true);
    }//GEN-LAST:event_bt_HuyActionPerformed
    private void generatePDF(String dest) throws Exception {
        String fontPath = getClass().getResource("/ARIAL.TTF").getPath();
        PdfFont font = PdfFontFactory.createFont(fontPath, com.itextpdf.io.font.PdfEncodings.IDENTITY_H, PdfFontFactory.EmbeddingStrategy.PREFER_EMBEDDED);

        PdfWriter writer = new PdfWriter(dest);
        PdfDocument pdf = new PdfDocument(writer);
        Document document = new Document(pdf, PageSize.A4);
        document.setMargins(20, 20, 20, 20);
        document.setFont(font).setFontSize(11);

        document.add(new Paragraph("HÓA ĐƠN BÁN LẺ").setTextAlignment(TextAlignment.CENTER).setFontSize(20).setBold());
        document.add(new Paragraph("Hiệu thuốc SunLight").setTextAlignment(TextAlignment.CENTER));
        document.add(new Paragraph("Ngày xuất: " + new SimpleDateFormat("dd/MM/yyyy HH:mm").format(new Date())).setTextAlignment(TextAlignment.CENTER));

        document.add(new Paragraph("----------------------------------------------------------------------------------------------------------------"));
        document.add(new Paragraph("THÔNG TIN KHÁCH HÀNG").setBold());
        document.add(new Paragraph("Tên: " + (currentUser.getFullName() != null ? currentUser.getFullName() : CHUA_CAP_NHAT)));
        document.add(new Paragraph("Email: " + (currentUser.getEmail() != null ? currentUser.getEmail() : CHUA_CAP_NHAT)));
        document.add(new Paragraph("SĐT: " + (currentCustomer.getPhone() != null ? currentCustomer.getPhone() : CHUA_CAP_NHAT)));
        document.add(new Paragraph("Địa chỉ: " + (currentCustomer.getAddress() != null ? currentCustomer.getAddress() : CHUA_CAP_NHAT)));
        document.add(new Paragraph("Giới tính: " + (currentCustomer.getGender() != null ? currentCustomer.getGender() : CHUA_CAP_NHAT)));
        document.add(new Paragraph("Ngày sinh: " + (currentCustomer.getDateOfBirth() != null ? new SimpleDateFormat("dd/MM/yyyy").format(currentCustomer.getDateOfBirth()) : CHUA_CAP_NHAT)));

        document.add(new Paragraph("----------------------------------------------------------------------------------------------------------------"));
        document.add(new Paragraph("CHI TIẾT ĐƠN THUỐC (Mã HĐ: " + savedPrescription.getPrescriptionID() + ")").setBold());

        Table table = new Table(UnitValue.createPercentArray(new float[]{4, 1, 2, 2}));
        table.setWidth(UnitValue.createPercentValue(100));
        table.addHeaderCell(new Cell().add(new Paragraph("Tên thuốc")).setBold().setBorder(new SolidBorder(ColorConstants.BLACK, 1)).setBackgroundColor(ColorConstants.LIGHT_GRAY));
        table.addHeaderCell(new Cell().add(new Paragraph("SL")).setBold().setTextAlignment(TextAlignment.CENTER).setBorder(new SolidBorder(ColorConstants.BLACK, 1)).setBackgroundColor(ColorConstants.LIGHT_GRAY));
        table.addHeaderCell(new Cell().add(new Paragraph("Đơn giá")).setBold().setTextAlignment(TextAlignment.RIGHT).setBorder(new SolidBorder(ColorConstants.BLACK, 1)).setBackgroundColor(ColorConstants.LIGHT_GRAY));
        table.addHeaderCell(new Cell().add(new Paragraph("Thành tiền")).setBold().setTextAlignment(TextAlignment.RIGHT).setBorder(new SolidBorder(ColorConstants.BLACK, 1)).setBackgroundColor(ColorConstants.LIGHT_GRAY));

        for (CartItemControl item : cart.values()) {
            table.addCell(new Cell().add(new Paragraph(item.getMedicine().getMedicineName())).setBorder(Border.NO_BORDER));
            table.addCell(new Cell().add(new Paragraph(String.valueOf(item.getQuantity()))).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER));
            table.addCell(new Cell().add(new Paragraph(CURRENCY_FORMATTER.format(item.getMedicine().getPrice()))).setTextAlignment(TextAlignment.RIGHT).setBorder(Border.NO_BORDER));
            table.addCell(new Cell().add(new Paragraph(CURRENCY_FORMATTER.format(item.getSubtotal()))).setTextAlignment(TextAlignment.RIGHT).setBorder(Border.NO_BORDER));
        }

        table.addCell(new Cell(1, 4).setBorder(new SolidBorder(ColorConstants.GRAY, 0.5f)));

        table.addCell(new Cell(1, 3).add(new Paragraph("Tổng tiền hàng:")).setBold().setTextAlignment(TextAlignment.RIGHT).setBorder(Border.NO_BORDER));
        table.addCell(new Cell().add(new Paragraph(CURRENCY_FORMATTER.format(originalTotal))).setTextAlignment(TextAlignment.RIGHT).setBorder(Border.NO_BORDER));

        if (appliedVoucher != null) {
            table.addCell(new Cell(1, 3).add(new Paragraph(String.format("Giảm giá (%d%%):", appliedVoucher.getMucGiam()))).setBold().setTextAlignment(TextAlignment.RIGHT).setBorder(Border.NO_BORDER));
            BigDecimal discountAmount = originalTotal.subtract(discountedTotal);
            table.addCell(new Cell().add(new Paragraph("-" + CURRENCY_FORMATTER.format(discountAmount))).setTextAlignment(TextAlignment.RIGHT).setBorder(Border.NO_BORDER));
        }

        table.addCell(new Cell(1, 3).add(new Paragraph("Tổng thanh toán:")).setBold().setFontSize(13).setTextAlignment(TextAlignment.RIGHT).setBorder(Border.NO_BORDER));
        table.addCell(new Cell().add(new Paragraph(CURRENCY_FORMATTER.format(discountedTotal))).setBold().setFontSize(13).setTextAlignment(TextAlignment.RIGHT).setBorder(Border.NO_BORDER));

        document.add(table);

        int diemTichLuy = (int) Math.floor(originalTotal.doubleValue() / 10000);
        document.add(new Paragraph("Điểm tích lũy cho đơn hàng này: " + diemTichLuy + " điểm")
                .setTextAlignment(TextAlignment.RIGHT)
                .setFontColor(ColorConstants.BLUE));

        document.add(new Paragraph("\nCảm ơn quý khách! Hẹn gặp lại!")
                .setTextAlignment(TextAlignment.CENTER)
                .setItalic());

        document.close();
    }
    /**
     * @param args the command line arguments
     */


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton bt_Huy;
    private javax.swing.JButton bt_XacNhan;
    private javax.swing.JButton bt_XuatHoaDon;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lb_Diem;
    private javax.swing.JLabel lb_MucGiam;
    private javax.swing.JLabel lb_Tong;
    private javax.swing.JLabel lb_TongSauGiam;
    private javax.swing.JLabel lbl_DiaChi;
    private javax.swing.JLabel lbl_SoDienThoat;
    private javax.swing.JLabel lbl_Ten;
    private javax.swing.JPanel panel_ListMua;
    // End of variables declaration//GEN-END:variables
}
