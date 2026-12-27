package week_05;

import java.awt.Font;
import java.security.cert.X509Certificate;
import javax.swing.GroupLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.LayoutStyle;
import javax.swing.UIManager;
import javax.swing.WindowConstants;

/**
 * Bài 5.4 - Form tạo chứng chỉ X.509 tự ký (RSA 2048 + SHA256withRSA).
 */
public class frm_SSL extends JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(frm_SSL.class.getName());

    private X509Certificate certificate; // chứng chỉ vừa tạo

    private JLabel jLabel1;
    private JLabel jLabel2;
    private JTextField txt_cn;
    private JLabel jLabel3;
    private JTextField txt_o;
    private JLabel jLabel4;
    private JTextField txt_ou;
    private JLabel jLabel5;
    private JTextField txt_l;
    private JLabel jLabel6;
    private JTextField txt_st;
    private JLabel jLabel7;
    private JTextField txt_c;
    private JButton btn_generate;
    private JButton btn_save;
    private JLabel jLabel8;
    private JScrollPane jScrollPane1;
    private JTextArea txt_info;
    private JLabel jLabel9;
    private JScrollPane jScrollPane2;
    private JTextArea txt_certificate;
    private JLabel lbl_status;

    public frm_SSL() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        jLabel1 = new JLabel();
        jLabel2 = new JLabel();
        txt_cn = new JTextField();
        jLabel3 = new JLabel();
        txt_o = new JTextField();
        jLabel4 = new JLabel();
        txt_ou = new JTextField();
        jLabel5 = new JLabel();
        txt_l = new JTextField();
        jLabel6 = new JLabel();
        txt_st = new JTextField();
        jLabel7 = new JLabel();
        txt_c = new JTextField();
        btn_generate = new JButton();
        btn_save = new JButton();
        jLabel8 = new JLabel();
        jScrollPane1 = new JScrollPane();
        txt_info = new JTextArea();
        jLabel9 = new JLabel();
        jScrollPane2 = new JScrollPane();
        txt_certificate = new JTextArea();
        lbl_status = new JLabel();

        setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("X.509 Certificate");

        jLabel1.setFont(new Font("Segoe UI", Font.BOLD, 18));
        jLabel1.setText("CHỨNG CHỈ X.509 TỰ KÝ (RSA 2048 + SHA256withRSA)");

        jLabel2.setText("CN (tên miền):");
        txt_cn.setText("lab5.local");

        jLabel3.setText("O (tổ chức):");
        txt_o.setText("Truong Dai hoc");

        jLabel4.setText("OU (đơn vị):");
        txt_ou.setText("Khoa CNTT");

        jLabel5.setText("L (thành phố):");
        txt_l.setText("Ho Chi Minh");

        jLabel6.setText("ST (tỉnh):");
        txt_st.setText("Ho Chi Minh");

        jLabel7.setText("C (quốc gia):");
        txt_c.setText("VN");

        btn_generate.setText("Generate Certificate");
        btn_generate.addActionListener(this::btn_generateActionPerformed);

        btn_save.setText("Save Certificate");
        btn_save.addActionListener(this::btn_saveActionPerformed);

        jLabel8.setText("Thông tin:");

        txt_info.setEditable(false);
        txt_info.setFont(new Font("Monospaced", Font.PLAIN, 12));
        txt_info.setLineWrap(true);
        txt_info.setRows(6);
        jScrollPane1.setViewportView(txt_info);

        jLabel9.setText("PEM:");

        txt_certificate.setEditable(false);
        txt_certificate.setFont(new Font("Monospaced", Font.PLAIN, 12));
        txt_certificate.setLineWrap(false);
        txt_certificate.setRows(8);
        jScrollPane2.setViewportView(txt_certificate);

        lbl_status.setText("Nhập thông tin rồi bấm Generate Certificate.");

        GroupLayout layout = new GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
                layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                                .addGap(20, 20, 20)
                                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                                        .addComponent(jLabel1, GroupLayout.PREFERRED_SIZE, 640, GroupLayout.PREFERRED_SIZE)
                                        .addGroup(layout.createSequentialGroup()
                                                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                                                        .addComponent(jLabel2, GroupLayout.PREFERRED_SIZE, 100, GroupLayout.PREFERRED_SIZE)
                                                        .addComponent(jLabel4, GroupLayout.PREFERRED_SIZE, 100, GroupLayout.PREFERRED_SIZE)
                                                        .addComponent(jLabel6, GroupLayout.PREFERRED_SIZE, 100, GroupLayout.PREFERRED_SIZE)
                                                        .addComponent(jLabel8, GroupLayout.PREFERRED_SIZE, 100, GroupLayout.PREFERRED_SIZE)
                                                        .addComponent(jLabel9, GroupLayout.PREFERRED_SIZE, 100, GroupLayout.PREFERRED_SIZE))
                                                .addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED)
                                                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                                                        .addGroup(layout.createSequentialGroup()
                                                                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                                                                        .addComponent(txt_cn, GroupLayout.PREFERRED_SIZE, 200, GroupLayout.PREFERRED_SIZE)
                                                                        .addComponent(txt_ou, GroupLayout.PREFERRED_SIZE, 200, GroupLayout.PREFERRED_SIZE)
                                                                        .addComponent(txt_st, GroupLayout.PREFERRED_SIZE, 200, GroupLayout.PREFERRED_SIZE))
                                                                .addGap(12, 12, 12)
                                                                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                                                                        .addComponent(jLabel3, GroupLayout.PREFERRED_SIZE, 90, GroupLayout.PREFERRED_SIZE)
                                                                        .addComponent(jLabel5, GroupLayout.PREFERRED_SIZE, 90, GroupLayout.PREFERRED_SIZE)
                                                                        .addComponent(jLabel7, GroupLayout.PREFERRED_SIZE, 90, GroupLayout.PREFERRED_SIZE))
                                                                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                                                                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                                                                        .addComponent(txt_o, GroupLayout.PREFERRED_SIZE, 230, GroupLayout.PREFERRED_SIZE)
                                                                        .addComponent(txt_l, GroupLayout.PREFERRED_SIZE, 230, GroupLayout.PREFERRED_SIZE)
                                                                        .addComponent(txt_c, GroupLayout.PREFERRED_SIZE, 60, GroupLayout.PREFERRED_SIZE)))
                                                        .addGroup(layout.createSequentialGroup()
                                                                .addComponent(btn_generate, GroupLayout.PREFERRED_SIZE, 180, GroupLayout.PREFERRED_SIZE)
                                                                .addGap(12, 12, 12)
                                                                .addComponent(btn_save, GroupLayout.PREFERRED_SIZE, 160, GroupLayout.PREFERRED_SIZE))
                                                        .addComponent(jScrollPane1, GroupLayout.PREFERRED_SIZE, 540, GroupLayout.PREFERRED_SIZE)
                                                        .addComponent(jScrollPane2, GroupLayout.PREFERRED_SIZE, 540, GroupLayout.PREFERRED_SIZE)
                                                        .addComponent(lbl_status, GroupLayout.PREFERRED_SIZE, 540, GroupLayout.PREFERRED_SIZE))))
                                .addContainerGap(20, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
                layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                                .addGap(18, 18, 18)
                                .addComponent(jLabel1, GroupLayout.PREFERRED_SIZE, 34, GroupLayout.PREFERRED_SIZE)
                                .addGap(12, 12, 12)
                                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                                        .addComponent(jLabel2, GroupLayout.PREFERRED_SIZE, 22, GroupLayout.PREFERRED_SIZE)
                                        .addComponent(txt_cn, GroupLayout.PREFERRED_SIZE, 28, GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jLabel3, GroupLayout.PREFERRED_SIZE, 22, GroupLayout.PREFERRED_SIZE)
                                        .addComponent(txt_o, GroupLayout.PREFERRED_SIZE, 28, GroupLayout.PREFERRED_SIZE))
                                .addGap(8, 8, 8)
                                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                                        .addComponent(jLabel4, GroupLayout.PREFERRED_SIZE, 22, GroupLayout.PREFERRED_SIZE)
                                        .addComponent(txt_ou, GroupLayout.PREFERRED_SIZE, 28, GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jLabel5, GroupLayout.PREFERRED_SIZE, 22, GroupLayout.PREFERRED_SIZE)
                                        .addComponent(txt_l, GroupLayout.PREFERRED_SIZE, 28, GroupLayout.PREFERRED_SIZE))
                                .addGap(8, 8, 8)
                                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                                        .addComponent(jLabel6, GroupLayout.PREFERRED_SIZE, 22, GroupLayout.PREFERRED_SIZE)
                                        .addComponent(txt_st, GroupLayout.PREFERRED_SIZE, 28, GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jLabel7, GroupLayout.PREFERRED_SIZE, 22, GroupLayout.PREFERRED_SIZE)
                                        .addComponent(txt_c, GroupLayout.PREFERRED_SIZE, 28, GroupLayout.PREFERRED_SIZE))
                                .addGap(12, 12, 12)
                                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                                        .addComponent(btn_generate, GroupLayout.PREFERRED_SIZE, 30, GroupLayout.PREFERRED_SIZE)
                                        .addComponent(btn_save, GroupLayout.PREFERRED_SIZE, 30, GroupLayout.PREFERRED_SIZE))
                                .addGap(12, 12, 12)
                                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                                        .addComponent(jLabel8, GroupLayout.PREFERRED_SIZE, 22, GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jScrollPane1, GroupLayout.PREFERRED_SIZE, 110, GroupLayout.PREFERRED_SIZE))
                                .addGap(10, 10, 10)
                                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                                        .addComponent(jLabel9, GroupLayout.PREFERRED_SIZE, 22, GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jScrollPane2, GroupLayout.PREFERRED_SIZE, 150, GroupLayout.PREFERRED_SIZE))
                                .addGap(12, 12, 12)
                                .addComponent(lbl_status, GroupLayout.PREFERRED_SIZE, 36, GroupLayout.PREFERRED_SIZE)
                                .addContainerGap(18, Short.MAX_VALUE))
        );

        pack();
    }

    private void btn_generateActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            certificate = SSLUtil.generate(txt_cn.getText(), txt_o.getText(), txt_ou.getText(),
                    txt_l.getText(), txt_st.getText(), txt_c.getText());
            txt_info.setText(SSLUtil.describe(certificate));
            txt_info.setCaretPosition(0);
            txt_certificate.setText(SSLUtil.toPem(certificate));
            txt_certificate.setCaretPosition(0);
            lbl_status.setText("<html>Đã tạo chứng chỉ. " + HistoryDao.tryInsertCertificate(certificate) + "</html>");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Không tạo được chứng chỉ: " + ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_saveActionPerformed(java.awt.event.ActionEvent evt) {
        if (certificate == null) {
            JOptionPane.showMessageDialog(this, "Hãy Generate Certificate trước.");
            return;
        }
        String path = FileTextIO.saveString(this, txt_certificate.getText(), "lab5_certificate.pem.txt");
        if (path != null) {
            lbl_status.setText("<html>Đã lưu chứng chỉ PEM: " + path + "</html>");
        }
    }

    public static void main(String args[]) {
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        java.awt.EventQueue.invokeLater(() -> new frm_SSL().setVisible(true));
    }
}
