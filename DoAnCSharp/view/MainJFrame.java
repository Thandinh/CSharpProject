/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package view;

import bean.DanhMucMenuBean;
import controller.ChuyenManHinhController;
import java.util.ArrayList;
import java.util.List;
import model.NhanVien;

/**
 *
 * @author Asus
 */
public class MainJFrame extends javax.swing.JFrame {


    public MainJFrame(NhanVien nv) {
        initComponents();
        this.setLocationRelativeTo(null);
        
        List<DanhMucMenuBean> dsMenu = new ArrayList<>();
        dsMenu.add(new DanhMucMenuBean("TrangChu", jpnMenuTC, jlbMenuTC));
        dsMenu.add(new DanhMucMenuBean("Phim", jpnMenuP, jlbMenuP));
        dsMenu.add(new DanhMucMenuBean("NhanVien", jpnMenuNV, jlbMenuNV));
        dsMenu.add(new DanhMucMenuBean("SuatChieu", jpnMenuSC, jlbMenuSC));
        dsMenu.add(new DanhMucMenuBean("KhachHang", jpnMenuKH, jlbMenuKH));
        dsMenu.add(new DanhMucMenuBean("NhanVien", jpnMenuNV, jlbMenuNV));
        dsMenu.add(new DanhMucMenuBean("HoaDon", jpnMenuHD, jlbMenuHD));

        ChuyenManHinhController controller = new ChuyenManHinhController(jpnView, nv);
        controller.setTrangChu(jpnMenuTC, jlbMenuTC);
        controller.setEvent(dsMenu);

        

        jlbAccount.setText("Hi \""+ layTenCuoi(nv.getHoTen()) + "\"");
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jpnMenu = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jpnMenuTC = new javax.swing.JPanel();
        jlbMenuTC = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        jpnMenuP = new javax.swing.JPanel();
        jlbMenuP = new javax.swing.JLabel();
        jSeparator2 = new javax.swing.JSeparator();
        jpnMenuSC = new javax.swing.JPanel();
        jlbMenuSC = new javax.swing.JLabel();
        jSeparator3 = new javax.swing.JSeparator();
        jpnMenuKH = new javax.swing.JPanel();
        jlbMenuKH = new javax.swing.JLabel();
        jSeparator5 = new javax.swing.JSeparator();
        jpnMenuNV = new javax.swing.JPanel();
        jlbMenuNV = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jlbAccount = new javax.swing.JLabel();
        jSeparator6 = new javax.swing.JSeparator();
        jpnMenuHD = new javax.swing.JPanel();
        jlbMenuHD = new javax.swing.JLabel();
        jpnView = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("MyCinema");

        jpnMenu.setBackground(new java.awt.Color(0, 153, 153));
        jpnMenu.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 2, true));

        jPanel3.setBackground(new java.awt.Color(255, 0, 51));
        jPanel3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2));

        jLabel2.setFont(new java.awt.Font("Arial", 3, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/cinema.png"))); // NOI18N
        jLabel2.setText("MyCinema");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(35, 35, 35)
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 166, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(jLabel2)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jpnMenuTC.setBackground(new java.awt.Color(0, 152, 152));
        jpnMenuTC.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));

        jlbMenuTC.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jlbMenuTC.setForeground(new java.awt.Color(255, 255, 255));
        jlbMenuTC.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/home (2).png"))); // NOI18N
        jlbMenuTC.setText("Trang chủ");
        jlbMenuTC.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        javax.swing.GroupLayout jpnMenuTCLayout = new javax.swing.GroupLayout(jpnMenuTC);
        jpnMenuTC.setLayout(jpnMenuTCLayout);
        jpnMenuTCLayout.setHorizontalGroup(
            jpnMenuTCLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jpnMenuTCLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jlbMenuTC, javax.swing.GroupLayout.PREFERRED_SIZE, 212, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jpnMenuTCLayout.setVerticalGroup(
            jpnMenuTCLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jpnMenuTCLayout.createSequentialGroup()
                .addGap(0, 2, Short.MAX_VALUE)
                .addComponent(jlbMenuTC, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        jpnMenuP.setBackground(new java.awt.Color(0, 152, 152));
        jpnMenuP.setForeground(new java.awt.Color(0, 102, 102));
        jpnMenuP.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));

        jlbMenuP.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jlbMenuP.setForeground(new java.awt.Color(255, 255, 255));
        jlbMenuP.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/film-reel (1).png"))); // NOI18N
        jlbMenuP.setText("Phim");
        jlbMenuP.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        javax.swing.GroupLayout jpnMenuPLayout = new javax.swing.GroupLayout(jpnMenuP);
        jpnMenuP.setLayout(jpnMenuPLayout);
        jpnMenuPLayout.setHorizontalGroup(
            jpnMenuPLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jpnMenuPLayout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jlbMenuP, javax.swing.GroupLayout.PREFERRED_SIZE, 219, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        jpnMenuPLayout.setVerticalGroup(
            jpnMenuPLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jpnMenuPLayout.createSequentialGroup()
                .addGap(0, 2, Short.MAX_VALUE)
                .addComponent(jlbMenuP, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        jpnMenuSC.setBackground(new java.awt.Color(0, 152, 152));
        jpnMenuSC.setForeground(new java.awt.Color(0, 102, 102));
        jpnMenuSC.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        jlbMenuSC.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jlbMenuSC.setForeground(new java.awt.Color(255, 255, 255));
        jlbMenuSC.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/suatchieuicon_1.png"))); // NOI18N
        jlbMenuSC.setText("Suất chiếu");
        jlbMenuSC.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        javax.swing.GroupLayout jpnMenuSCLayout = new javax.swing.GroupLayout(jpnMenuSC);
        jpnMenuSC.setLayout(jpnMenuSCLayout);
        jpnMenuSCLayout.setHorizontalGroup(
            jpnMenuSCLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jpnMenuSCLayout.createSequentialGroup()
                .addContainerGap(49, Short.MAX_VALUE)
                .addComponent(jlbMenuSC, javax.swing.GroupLayout.PREFERRED_SIZE, 213, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jpnMenuSCLayout.setVerticalGroup(
            jpnMenuSCLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jpnMenuSCLayout.createSequentialGroup()
                .addComponent(jlbMenuSC, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 2, Short.MAX_VALUE))
        );

        jpnMenuKH.setBackground(new java.awt.Color(0, 152, 152));
        jpnMenuKH.setForeground(new java.awt.Color(204, 0, 51));

        jlbMenuKH.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jlbMenuKH.setForeground(new java.awt.Color(255, 255, 255));
        jlbMenuKH.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/clients-growing.png"))); // NOI18N
        jlbMenuKH.setText("Khách hàng");
        jlbMenuKH.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        javax.swing.GroupLayout jpnMenuKHLayout = new javax.swing.GroupLayout(jpnMenuKH);
        jpnMenuKH.setLayout(jpnMenuKHLayout);
        jpnMenuKHLayout.setHorizontalGroup(
            jpnMenuKHLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jpnMenuKHLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jlbMenuKH, javax.swing.GroupLayout.PREFERRED_SIZE, 212, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jpnMenuKHLayout.setVerticalGroup(
            jpnMenuKHLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jpnMenuKHLayout.createSequentialGroup()
                .addComponent(jlbMenuKH)
                .addGap(0, 8, Short.MAX_VALUE))
        );

        jpnMenuNV.setBackground(new java.awt.Color(0, 152, 152));

        jlbMenuNV.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jlbMenuNV.setForeground(new java.awt.Color(255, 255, 255));
        jlbMenuNV.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/teamwork.png"))); // NOI18N
        jlbMenuNV.setText("Nhân viên");
        jlbMenuNV.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        javax.swing.GroupLayout jpnMenuNVLayout = new javax.swing.GroupLayout(jpnMenuNV);
        jpnMenuNV.setLayout(jpnMenuNVLayout);
        jpnMenuNVLayout.setHorizontalGroup(
            jpnMenuNVLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jpnMenuNVLayout.createSequentialGroup()
                .addGap(49, 49, 49)
                .addComponent(jlbMenuNV, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jpnMenuNVLayout.setVerticalGroup(
            jpnMenuNVLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jpnMenuNVLayout.createSequentialGroup()
                .addComponent(jlbMenuNV)
                .addGap(0, 8, Short.MAX_VALUE))
        );

        jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/add-user.png"))); // NOI18N
        jLabel8.setText("jLabel8");

        jlbAccount.setFont(new java.awt.Font("Arial", 1, 15)); // NOI18N
        jlbAccount.setForeground(new java.awt.Color(255, 255, 255));
        jlbAccount.setText("Hi \"Admin\"");

        jpnMenuHD.setBackground(new java.awt.Color(0, 152, 152));

        jlbMenuHD.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jlbMenuHD.setForeground(new java.awt.Color(255, 255, 255));
        jlbMenuHD.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/hoadonicon.png"))); // NOI18N
        jlbMenuHD.setText("Hóa đơn");
        jlbMenuHD.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        javax.swing.GroupLayout jpnMenuHDLayout = new javax.swing.GroupLayout(jpnMenuHD);
        jpnMenuHD.setLayout(jpnMenuHDLayout);
        jpnMenuHDLayout.setHorizontalGroup(
            jpnMenuHDLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jpnMenuHDLayout.createSequentialGroup()
                .addGap(46, 46, 46)
                .addComponent(jlbMenuHD, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jpnMenuHDLayout.setVerticalGroup(
            jpnMenuHDLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jpnMenuHDLayout.createSequentialGroup()
                .addComponent(jlbMenuHD)
                .addGap(0, 8, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jpnMenuLayout = new javax.swing.GroupLayout(jpnMenu);
        jpnMenu.setLayout(jpnMenuLayout);
        jpnMenuLayout.setHorizontalGroup(
            jpnMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jpnMenuLayout.createSequentialGroup()
                .addGroup(jpnMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(jpnMenuHD, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jpnMenuTC, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jpnMenuP, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jpnMenuSC, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jpnMenuKH, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jpnMenuNV, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(jpnMenuLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jpnMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jSeparator6)
                    .addComponent(jSeparator5)
                    .addComponent(jSeparator3)
                    .addComponent(jSeparator2)
                    .addComponent(jSeparator1, javax.swing.GroupLayout.Alignment.TRAILING))
                .addContainerGap())
            .addGroup(jpnMenuLayout.createSequentialGroup()
                .addGap(90, 90, 90)
                .addGroup(jpnMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jpnMenuLayout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(jlbAccount, javax.swing.GroupLayout.PREFERRED_SIZE, 86, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 65, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jpnMenuLayout.setVerticalGroup(
            jpnMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jpnMenuLayout.createSequentialGroup()
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(21, 21, 21)
                .addComponent(jpnMenuTC, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 3, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(5, 5, 5)
                .addComponent(jpnMenuP, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(5, 5, 5)
                .addComponent(jpnMenuSC, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(jSeparator3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(5, 5, 5)
                .addComponent(jpnMenuKH, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(jSeparator5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(5, 5, 5)
                .addComponent(jpnMenuNV, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(jSeparator6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(5, 5, 5)
                .addComponent(jpnMenuHD, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel8)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jlbAccount)
                .addGap(35, 35, 35))
        );

        jpnView.setBackground(new java.awt.Color(153, 153, 153));

        javax.swing.GroupLayout jpnViewLayout = new javax.swing.GroupLayout(jpnView);
        jpnView.setLayout(jpnViewLayout);
        jpnViewLayout.setHorizontalGroup(
            jpnViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1138, Short.MAX_VALUE)
        );
        jpnViewLayout.setVerticalGroup(
            jpnViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 743, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jpnMenu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(jpnView, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jpnMenu, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jpnView, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    /**
     * @param args the command line arguments
     */
    public static String layTenCuoi(String hoTen) {
        // Xóa khoảng trắng đầu và cuối chuỗi
        hoTen = hoTen.trim();

        // Tách chuỗi thành mảng các từ
        String[] parts = hoTen.split(" ");

        // Lấy phần tử cuối cùng (tên)
        return parts[parts.length - 1];
    }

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
            java.util.logging.Logger.getLogger(MainJFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(MainJFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(MainJFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(MainJFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new MainJFrame(new NhanVien()).setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JSeparator jSeparator3;
    private javax.swing.JSeparator jSeparator5;
    private javax.swing.JSeparator jSeparator6;
    private javax.swing.JLabel jlbAccount;
    private javax.swing.JLabel jlbMenuHD;
    private javax.swing.JLabel jlbMenuKH;
    private javax.swing.JLabel jlbMenuNV;
    private javax.swing.JLabel jlbMenuP;
    private javax.swing.JLabel jlbMenuSC;
    private javax.swing.JLabel jlbMenuTC;
    private javax.swing.JPanel jpnMenu;
    private javax.swing.JPanel jpnMenuHD;
    private javax.swing.JPanel jpnMenuKH;
    private javax.swing.JPanel jpnMenuNV;
    private javax.swing.JPanel jpnMenuP;
    private javax.swing.JPanel jpnMenuSC;
    private javax.swing.JPanel jpnMenuTC;
    private javax.swing.JPanel jpnView;
    // End of variables declaration//GEN-END:variables
}
