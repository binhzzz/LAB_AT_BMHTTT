package week_05;

import java.awt.Color;
import java.awt.Font;
import javax.swing.GroupLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.LayoutStyle;
import javax.swing.UIManager;
import javax.swing.WindowConstants;

/**
 * Bài 5.5 - Form băm và xác minh mật khẩu bằng BCrypt kết hợp SQL Server.
 */
public class frm_BCrypt extends JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(frm_BCrypt.class.getName());

    private JLabel jLabel1;
    private JLabel jLabel2;
    private JTextField txt_user;
    private JLabel jLabel3;
    private JPasswordField txt_password;
    private JLabel jLabel4;
    private JButton btn_hash;
    private JButton btn_verify;
    private JLabel jLabel5;
    private JScrollPane jScrollPane1;
    private JTextArea txt_hash;
    private JButton btn_register;
    private JButton btn_login;
    private JLabel jLabel6;
    private JLabel lbl_result;
    private JLabel lbl_status;

    public frm_BCrypt() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        jLabel1 = new JLabel();
        jLabel2 = new JLabel();
        txt_user = new JTextField();
        jLabel3 = new JLabel();
        txt_password = new JPasswordField();
        jLabel4 = new JLabel();
        btn_hash = new JButton();
        btn_verify = new JButton();
        jLabel5 = new JLabel();
        jScrollPane1 = new JScrollPane();
        txt_hash = new JTextArea();
        btn_register = new JButton();
        btn_login = new JButton();
        jLabel6 = new JLabel();
        lbl_result = new JLabel();
        lbl_status = new JLabel();

        setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("BCrypt Password");

        jLabel1.setFont(new Font("Segoe UI", Font.BOLD, 18));
        jLabel1.setText("BĂM MẬT KHẨU BẰNG BCRYPT");

        jLabel2.setText("Username:");
        txt_user.setText("sinhvien01");

        jLabel3.setText("Password:");
        txt_password.setText("");

        jLabel4.setText("(ít nhất 8 ký tự)");

        btn_hash.setText("Hash Password");
        btn_hash.addActionListener(this::btn_hashActionPerformed);

        btn_verify.setText("Verify Password");
        btn_verify.addActionListener(this::btn_verifyActionPerformed);

        jLabel5.setText("BCrypt hash:");

        txt_hash.setFont(new Font("Monospaced", Font.PLAIN, 12));
        txt_hash.setLineWrap(true);
        txt_hash.setRows(2);
        jScrollPane1.setViewportView(txt_hash);

        btn_register.setText("Register SQL");
        btn_register.addActionListener(this::btn_registerActionPerformed);

        btn_login.setText("Login SQL");
        btn_login.addActionListener(this::btn_loginActionPerformed);

        jLabel6.setText("Kết quả:");

        lbl_result.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lbl_result.setText("");

        lbl_status.setText("Nhập mật khẩu rồi bấm Hash Password.");

        GroupLayout layout = new GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
                layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                                .addGap(20, 20, 20)
                                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                                        .addComponent(jLabel1, GroupLayout.PREFERRED_SIZE, 620, GroupLayout.PREFERRED_SIZE)
                                        .addGroup(layout.createSequentialGroup()
                                                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                                                        .addComponent(jLabel2, GroupLayout.PREFERRED_SIZE, 100, GroupLayout.PREFERRED_SIZE)
                                                        .addComponent(jLabel3, GroupLayout.PREFERRED_SIZE, 100, GroupLayout.PREFERRED_SIZE)
                                                        .addComponent(jLabel5, GroupLayout.PREFERRED_SIZE, 100, GroupLayout.PREFERRED_SIZE)
                                                        .addComponent(jLabel6, GroupLayout.PREFERRED_SIZE, 100, GroupLayout.PREFERRED_SIZE))
                                                .addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED)
                                                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                                                        .addComponent(txt_user, GroupLayout.PREFERRED_SIZE, 250, GroupLayout.PREFERRED_SIZE)
                                                        .addGroup(layout.createSequentialGroup()
                                                                .addComponent(txt_password, GroupLayout.PREFERRED_SIZE, 250, GroupLayout.PREFERRED_SIZE)
                                                                .addGap(12, 12, 12)
                                                                .addComponent(jLabel4, GroupLayout.PREFERRED_SIZE, 250, GroupLayout.PREFERRED_SIZE))
                                                        .addGroup(layout.createSequentialGroup()
                                                                .addComponent(btn_hash, GroupLayout.PREFERRED_SIZE, 140, GroupLayout.PREFERRED_SIZE)
                                                                .addGap(12, 12, 12)
                                                                .addComponent(btn_verify, GroupLayout.PREFERRED_SIZE, 150, GroupLayout.PREFERRED_SIZE))
                                                        .addComponent(jScrollPane1, GroupLayout.PREFERRED_SIZE, 520, GroupLayout.PREFERRED_SIZE)
                                                        .addGroup(layout.createSequentialGroup()
                                                                .addComponent(btn_register, GroupLayout.PREFERRED_SIZE, 140, GroupLayout.PREFERRED_SIZE)
                                                                .addGap(12, 12, 12)
                                                                .addComponent(btn_login, GroupLayout.PREFERRED_SIZE, 150, GroupLayout.PREFERRED_SIZE))
                                                        .addComponent(lbl_result, GroupLayout.PREFERRED_SIZE, 380, GroupLayout.PREFERRED_SIZE)
                                                        .addComponent(lbl_status, GroupLayout.PREFERRED_SIZE, 520, GroupLayout.PREFERRED_SIZE))))
                                .addContainerGap(20, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
                layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                                .addGap(18, 18, 18)
                                .addComponent(jLabel1, GroupLayout.PREFERRED_SIZE, 34, GroupLayout.PREFERRED_SIZE)
                                .addGap(14, 14, 14)
                                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                                        .addComponent(jLabel2, GroupLayout.PREFERRED_SIZE, 22, GroupLayout.PREFERRED_SIZE)
                                        .addComponent(txt_user, GroupLayout.PREFERRED_SIZE, 28, GroupLayout.PREFERRED_SIZE))
                                .addGap(10, 10, 10)
                                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                                        .addComponent(jLabel3, GroupLayout.PREFERRED_SIZE, 22, GroupLayout.PREFERRED_SIZE)
                                        .addComponent(txt_password, GroupLayout.PREFERRED_SIZE, 28, GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jLabel4, GroupLayout.PREFERRED_SIZE, 22, GroupLayout.PREFERRED_SIZE))
                                .addGap(12, 12, 12)
                                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                                        .addComponent(btn_hash, GroupLayout.PREFERRED_SIZE, 30, GroupLayout.PREFERRED_SIZE)
                                        .addComponent(btn_verify, GroupLayout.PREFERRED_SIZE, 30, GroupLayout.PREFERRED_SIZE))
                                .addGap(12, 12, 12)
                                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                                        .addComponent(jLabel5, GroupLayout.PREFERRED_SIZE, 22, GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jScrollPane1, GroupLayout.PREFERRED_SIZE, 46, GroupLayout.PREFERRED_SIZE))
                                .addGap(12, 12, 12)
                                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                                        .addComponent(btn_register, GroupLayout.PREFERRED_SIZE, 30, GroupLayout.PREFERRED_SIZE)
                                        .addComponent(btn_login, GroupLayout.PREFERRED_SIZE, 30, GroupLayout.PREFERRED_SIZE))
                                .addGap(12, 12, 12)
                                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                                        .addComponent(jLabel6, GroupLayout.PREFERRED_SIZE, 22, GroupLayout.PREFERRED_SIZE)
                                        .addComponent(lbl_result, GroupLayout.PREFERRED_SIZE, 38, GroupLayout.PREFERRED_SIZE))
                                .addGap(10, 10, 10)
                                .addComponent(lbl_status, GroupLayout.PREFERRED_SIZE, 36, GroupLayout.PREFERRED_SIZE)
                                .addContainerGap(18, Short.MAX_VALUE))
        );

        pack();
    }

    private void btn_hashActionPerformed(java.awt.event.ActionEvent evt) {
        String password = new String(txt_password.getPassword());
        try {
            long start = System.currentTimeMillis();
            String hash = BCryptUtil.hash(password);
            txt_hash.setText(hash);
            lbl_result.setText("");
            lbl_status.setText("Băm mất " + (System.currentTimeMillis() - start)
                    + " ms. Bấm lại: chuỗi khác (salt mới).");
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Mật khẩu không hợp lệ", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_verifyActionPerformed(java.awt.event.ActionEvent evt) {
        String password = new String(txt_password.getPassword());
        try {
            boolean ok = BCryptUtil.verify(password, txt_hash.getText().trim());
            lbl_result.setText(ok ? "ĐÚNG mật khẩu" : "SAI mật khẩu");
            lbl_result.setForeground(ok ? new Color(0, 128, 0) : Color.RED);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_registerActionPerformed(java.awt.event.ActionEvent evt) {
        String password = new String(txt_password.getPassword());
        try {
            UserDao.register(txt_user.getText(), password);
            lbl_result.setText("");
            lbl_status.setText("Đăng ký thành công (SQL Server chỉ lưu chuỗi BCrypt).");
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        } catch (java.sql.SQLException ex) {
            JOptionPane.showMessageDialog(this, "Lỗi SQL Server: " + ex.getMessage(),
                    "Lỗi SQL Server", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_loginActionPerformed(java.awt.event.ActionEvent evt) {
        String password = new String(txt_password.getPassword());
        try {
            boolean ok = UserDao.login(txt_user.getText(), password);
            lbl_result.setText(ok ? "ĐĂNG NHẬP THÀNH CÔNG" : "SAI USERNAME/MẬT KHẨU");
            lbl_result.setForeground(ok ? new Color(0, 128, 0) : Color.RED);
        } catch (java.sql.SQLException ex) {
            JOptionPane.showMessageDialog(this, "Lỗi SQL Server: " + ex.getMessage(),
                    "Lỗi SQL Server", JOptionPane.ERROR_MESSAGE);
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
        java.awt.EventQueue.invokeLater(() -> new frm_BCrypt().setVisible(true));
    }
}
