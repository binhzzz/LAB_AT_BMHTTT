package week_04;

import java.awt.Font;
import javax.swing.GroupLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.WindowConstants;

/**
 * Bài 4.2 - Giao diện TCP Socket Server (Diffie-Hellman + AES-GCM).
 */
public class frm_socket_Server extends JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(frm_socket_Server.class.getName());

    private ServerWorker worker; // server chạy ở luồng nền

    private JLabel jLabel1;
    private JLabel jLabel2;
    private JTextField txt_port;
    private JButton btn_start;
    private JButton btn_stop;
    private JLabel jLabel3;
    private JScrollPane jScrollPane1;
    private JTextArea txt_log;
    private JLabel lbl_status;

    public frm_socket_Server() {
        initComponents();
        setLocationRelativeTo(null);
        btn_stop.setEnabled(false);
    }

    /** Thêm một dòng vào ô nhật ký (an toàn khi gọi từ luồng nền). */
    private void log(String line) {
        SwingUtilities.invokeLater(() -> txt_log.append(line + "\n"));
    }

    @Override
    public void dispose() {
        if (worker != null && worker.isRunning()) {
            worker.stop();
        }
        super.dispose();
    }

    private void initComponents() {
        jLabel1 = new JLabel();
        jLabel2 = new JLabel();
        txt_port = new JTextField();
        btn_start = new JButton();
        btn_stop = new JButton();
        jLabel3 = new JLabel();
        jScrollPane1 = new JScrollPane();
        txt_log = new JTextArea();
        lbl_status = new JLabel();

        setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Socket Server - DH + AES-GCM");

        jLabel1.setFont(new Font("Segoe UI", Font.BOLD, 18));
        jLabel1.setText("TCP SOCKET SERVER (DIFFIE-HELLMAN + AES-GCM)");

        jLabel2.setText("Port:");
        txt_port.setText("12345");

        btn_start.setText("Start");
        btn_start.addActionListener(this::btn_startActionPerformed);

        btn_stop.setText("Stop");
        btn_stop.addActionListener(this::btn_stopActionPerformed);

        jLabel3.setText("Nhật ký: bản mã nhận được và bản rõ sau khi giải mã");

        txt_log.setLineWrap(true);
        txt_log.setRows(3);
        txt_log.setEditable(false);
        jScrollPane1.setViewportView(txt_log);

        lbl_status.setText("Server chưa chạy.");

        GroupLayout layout = new GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
                layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                                .addGap(20, 20, 20)
                                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                                        .addComponent(jLabel1, GroupLayout.PREFERRED_SIZE, 640, GroupLayout.PREFERRED_SIZE)
                                        .addGroup(layout.createSequentialGroup()
                                                .addComponent(jLabel2, GroupLayout.PREFERRED_SIZE, 60, GroupLayout.PREFERRED_SIZE)
                                                .addGap(8, 8, 8)
                                                .addComponent(txt_port, GroupLayout.PREFERRED_SIZE, 100, GroupLayout.PREFERRED_SIZE)
                                                .addGap(16, 16, 16)
                                                .addComponent(btn_start, GroupLayout.PREFERRED_SIZE, 100, GroupLayout.PREFERRED_SIZE)
                                                .addGap(12, 12, 12)
                                                .addComponent(btn_stop, GroupLayout.PREFERRED_SIZE, 100, GroupLayout.PREFERRED_SIZE))
                                        .addComponent(jLabel3, GroupLayout.PREFERRED_SIZE, 640, GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jScrollPane1, GroupLayout.PREFERRED_SIZE, 640, GroupLayout.PREFERRED_SIZE)
                                        .addComponent(lbl_status, GroupLayout.PREFERRED_SIZE, 640, GroupLayout.PREFERRED_SIZE))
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
                                        .addComponent(txt_port, GroupLayout.PREFERRED_SIZE, 28, GroupLayout.PREFERRED_SIZE)
                                        .addComponent(btn_start, GroupLayout.PREFERRED_SIZE, 30, GroupLayout.PREFERRED_SIZE)
                                        .addComponent(btn_stop, GroupLayout.PREFERRED_SIZE, 30, GroupLayout.PREFERRED_SIZE))
                                .addGap(12, 12, 12)
                                .addComponent(jLabel3, GroupLayout.PREFERRED_SIZE, 22, GroupLayout.PREFERRED_SIZE)
                                .addGap(6, 6, 6)
                                .addComponent(jScrollPane1, GroupLayout.PREFERRED_SIZE, 260, GroupLayout.PREFERRED_SIZE)
                                .addGap(12, 12, 12)
                                .addComponent(lbl_status, GroupLayout.PREFERRED_SIZE, 24, GroupLayout.PREFERRED_SIZE)
                                .addContainerGap(18, Short.MAX_VALUE))
        );

        pack();
    }

    private void btn_startActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            int port = Integer.parseInt(txt_port.getText().trim());
            worker = new ServerWorker(port, this::log);
            worker.start();
            btn_start.setEnabled(false);
            btn_stop.setEnabled(true);
            lbl_status.setText("Đang chạy ở cổng " + port + ". " + HistoryDao.tryInsert("Server", "START " + port, "SUCCESS"));
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Không mở được cổng: " + ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_stopActionPerformed(java.awt.event.ActionEvent evt) {
        if (worker != null) {
            worker.stop();
        }
        btn_start.setEnabled(true);
        btn_stop.setEnabled(false);
        lbl_status.setText("Đã dừng server. " + HistoryDao.tryInsert("Server", "STOP", "SUCCESS"));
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
        java.awt.EventQueue.invokeLater(() -> new frm_socket_Server().setVisible(true));
    }
}
