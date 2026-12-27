package week_04;

import java.awt.Font;
import java.net.Socket;
import javax.swing.GroupLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.UIManager;
import javax.swing.WindowConstants;

/**
 * Bài 4.2 - Giao diện TCP Socket Client (Diffie-Hellman + AES-GCM).
 */
public class frm_socket_Client extends JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(frm_socket_Client.class.getName());

    private SocketProtocol.Channel channel; // null = chưa kết nối

    private JLabel jLabel1;
    private JLabel jLabel2;
    private JTextField txt_host;
    private JLabel jLabel3;
    private JTextField txt_port;
    private JButton btn_connect;
    private JButton btn_disconnect;
    private JLabel jLabel4;
    private JScrollPane jScrollPane1;
    private JTextArea txt_message;
    private JButton btn_send;
    private JLabel jLabel5;
    private JScrollPane jScrollPane2;
    private JTextArea txt_log;
    private JLabel lbl_status;

    public frm_socket_Client() {
        initComponents();
        setLocationRelativeTo(null);
        btn_send.setEnabled(false);
        btn_disconnect.setEnabled(false);
    }

    @Override
    public void dispose() {
        if (channel != null) {
            try {
                channel.close();
            } catch (Exception ignored) {
            }
            channel = null;
        }
        super.dispose();
    }

    private void initComponents() {
        jLabel1 = new JLabel();
        jLabel2 = new JLabel();
        txt_host = new JTextField();
        jLabel3 = new JLabel();
        txt_port = new JTextField();
        btn_connect = new JButton();
        btn_disconnect = new JButton();
        jLabel4 = new JLabel();
        jScrollPane1 = new JScrollPane();
        txt_message = new JTextArea();
        btn_send = new JButton();
        jLabel5 = new JLabel();
        jScrollPane2 = new JScrollPane();
        txt_log = new JTextArea();
        lbl_status = new JLabel();

        setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Socket Client - DH + AES-GCM");

        jLabel1.setFont(new Font("Segoe UI", Font.BOLD, 18));
        jLabel1.setText("TCP SOCKET CLIENT (DIFFIE-HELLMAN + AES-GCM)");

        jLabel2.setText("Server IP:");
        txt_host.setText("127.0.0.1");

        jLabel3.setText("Port:");
        txt_port.setText("12345");

        btn_connect.setText("Connect");
        btn_connect.addActionListener(this::btn_connectActionPerformed);

        btn_disconnect.setText("Disconnect");
        btn_disconnect.addActionListener(this::btn_disconnectActionPerformed);

        jLabel4.setText("Thông điệp:");
        txt_message.setLineWrap(true);
        txt_message.setRows(3);
        jScrollPane1.setViewportView(txt_message);

        btn_send.setText("Send to Server");
        btn_send.addActionListener(this::btn_sendActionPerformed);

        jLabel5.setText("Nhật ký phía Client:");
        txt_log.setLineWrap(true);
        txt_log.setRows(3);
        txt_log.setEditable(false);
        jScrollPane2.setViewportView(txt_log);

        lbl_status.setText("Chưa kết nối.");

        GroupLayout layout = new GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
                layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                                .addGap(20, 20, 20)
                                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                                        .addComponent(jLabel1, GroupLayout.PREFERRED_SIZE, 640, GroupLayout.PREFERRED_SIZE)
                                        .addGroup(layout.createSequentialGroup()
                                                .addComponent(jLabel2, GroupLayout.PREFERRED_SIZE, 70, GroupLayout.PREFERRED_SIZE)
                                                .addGap(8, 8, 8)
                                                .addComponent(txt_host, GroupLayout.PREFERRED_SIZE, 150, GroupLayout.PREFERRED_SIZE)
                                                .addGap(16, 16, 16)
                                                .addComponent(jLabel3, GroupLayout.PREFERRED_SIZE, 40, GroupLayout.PREFERRED_SIZE)
                                                .addGap(6, 6, 6)
                                                .addComponent(txt_port, GroupLayout.PREFERRED_SIZE, 80, GroupLayout.PREFERRED_SIZE)
                                                .addGap(16, 16, 16)
                                                .addComponent(btn_connect, GroupLayout.PREFERRED_SIZE, 110, GroupLayout.PREFERRED_SIZE)
                                                .addGap(12, 12, 12)
                                                .addComponent(btn_disconnect, GroupLayout.PREFERRED_SIZE, 120, GroupLayout.PREFERRED_SIZE))
                                        .addComponent(jLabel4, GroupLayout.PREFERRED_SIZE, 640, GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jScrollPane1, GroupLayout.PREFERRED_SIZE, 640, GroupLayout.PREFERRED_SIZE)
                                        .addComponent(btn_send, GroupLayout.PREFERRED_SIZE, 160, GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jLabel5, GroupLayout.PREFERRED_SIZE, 640, GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jScrollPane2, GroupLayout.PREFERRED_SIZE, 640, GroupLayout.PREFERRED_SIZE)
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
                                        .addComponent(txt_host, GroupLayout.PREFERRED_SIZE, 28, GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jLabel3, GroupLayout.PREFERRED_SIZE, 22, GroupLayout.PREFERRED_SIZE)
                                        .addComponent(txt_port, GroupLayout.PREFERRED_SIZE, 28, GroupLayout.PREFERRED_SIZE)
                                        .addComponent(btn_connect, GroupLayout.PREFERRED_SIZE, 30, GroupLayout.PREFERRED_SIZE)
                                        .addComponent(btn_disconnect, GroupLayout.PREFERRED_SIZE, 30, GroupLayout.PREFERRED_SIZE))
                                .addGap(12, 12, 12)
                                .addComponent(jLabel4, GroupLayout.PREFERRED_SIZE, 22, GroupLayout.PREFERRED_SIZE)
                                .addGap(6, 6, 6)
                                .addComponent(jScrollPane1, GroupLayout.PREFERRED_SIZE, 70, GroupLayout.PREFERRED_SIZE)
                                .addGap(10, 10, 10)
                                .addComponent(btn_send, GroupLayout.PREFERRED_SIZE, 30, GroupLayout.PREFERRED_SIZE)
                                .addGap(12, 12, 12)
                                .addComponent(jLabel5, GroupLayout.PREFERRED_SIZE, 22, GroupLayout.PREFERRED_SIZE)
                                .addGap(6, 6, 6)
                                .addComponent(jScrollPane2, GroupLayout.PREFERRED_SIZE, 130, GroupLayout.PREFERRED_SIZE)
                                .addGap(12, 12, 12)
                                .addComponent(lbl_status, GroupLayout.PREFERRED_SIZE, 24, GroupLayout.PREFERRED_SIZE)
                                .addContainerGap(18, Short.MAX_VALUE))
        );

        pack();
    }

    private void btn_connectActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            String host = txt_host.getText().trim();
            int port = Integer.parseInt(txt_port.getText().trim());
            Socket socket = new Socket(host, port);
            channel = SocketProtocol.client(socket); // bắt tay Diffie-Hellman
            txt_log.append("Đã kết nối " + host + ":" + port + " | vân tay khóa AES = " + channel.keyFingerprint() + "\n");
            btn_connect.setEnabled(false);
            btn_send.setEnabled(true);
            btn_disconnect.setEnabled(true);
            lbl_status.setText("Đã kết nối. " + HistoryDao.tryInsert("Client", "CONNECT " + host + ":" + port, "SUCCESS"));
        } catch (Exception ex) {
            HistoryDao.tryInsert("Client", "CONNECT", "FAIL");
            JOptionPane.showMessageDialog(this, "Không kết nối được (Server đã Start chưa?): " + ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_sendActionPerformed(java.awt.event.ActionEvent evt) {
        String message = txt_message.getText();
        if (message.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Hãy nhập thông điệp.");
            return;
        }
        try {
            String ciphertext = channel.send(message);
            txt_log.append("Đã gửi ciphertext: " + ciphertext + "\n");
            lbl_status.setText("Đã gửi " + message.length() + " ký tự. " + HistoryDao.tryInsert("Client", "SEND", "SUCCESS"));
        } catch (Exception ex) {
            HistoryDao.tryInsert("Client", "SEND", "FAIL");
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_disconnectActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            channel.close();
        } catch (Exception ex) {
            // bỏ qua lỗi khi đóng
        }
        channel = null;
        txt_log.append("Đã ngắt kết nối.\n");
        btn_connect.setEnabled(true);
        btn_send.setEnabled(false);
        btn_disconnect.setEnabled(false);
        lbl_status.setText("Đã ngắt kết nối. " + HistoryDao.tryInsert("Client", "DISCONNECT", "SUCCESS"));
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
        java.awt.EventQueue.invokeLater(() -> new frm_socket_Client().setVisible(true));
    }
}
