import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class BootStatusDetector extends JFrame {

    private JProgressBar progressBar;
    private JLabel statusLabel;
    private JButton startButton;
    private Timer timer;
    private int progress = 0;

    private static final String[] STATUS_MESSAGES = {
        "5%   初始化检测环境...",
        "10%  连接中...",
        "15%  读取系统信息...",
        "20%  检查CPU状态...",
        "25%  检查内存模块...",
        "30%  扫描磁盘分区...",
        "35%  验证引导记录...",
        "40%  加载驱动列表...",
        "45%  检测网络适配器...",
        "50%  检查外设连接...",
        "55%  读取BIOS信息...",
        "60%  验证系统文件...",
        "65%  检查启动项...",
        "70%  扫描注册表...",
        "75%  检测显卡状态...",
        "80%  检查电源管理...",
        "85%  验证安全策略...",
        "90%  整理检测报告...",
        "95%  生成结果摘要...",
        "100% 检测完毕。"
    };

    public BootStatusDetector() {
        setTitle("开机状态检测器");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(420, 200);
        setLocationRelativeTo(null);
        setResizable(false);
        setLayout(new BorderLayout(12, 12));

        JPanel mainPanel = new JPanel(new BorderLayout(8, 8));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(16, 20, 16, 20));

        progressBar = new JProgressBar(0, 100);
        progressBar.setStringPainted(true);
        progressBar.setString("0%");
        progressBar.setPreferredSize(new Dimension(360, 28));
        mainPanel.add(progressBar, BorderLayout.NORTH);

        statusLabel = new JLabel("点击按钮开始检测", SwingConstants.CENTER);
        statusLabel.setFont(new Font("SansSerif", Font.PLAIN, 14));
        mainPanel.add(statusLabel, BorderLayout.CENTER);

        startButton = new JButton("开始检测");
        startButton.setFont(new Font("SansSerif", Font.PLAIN, 14));
        startButton.addActionListener(this::startDetection);

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(startButton);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);
    }

    private void startDetection(ActionEvent e) {
        startButton.setEnabled(false);
        progress = 0;
        progressBar.setValue(0);
        progressBar.setString("0%");
        statusLabel.setText("正在准备...");

        timer = new Timer(80, evt -> {
            progress++;
            if (progress > 100) {
                progress = 100;
                timer.stop();
                startButton.setEnabled(true);
                JOptionPane.showMessageDialog(this, "现在是开机状态！", "检测完成", JOptionPane.INFORMATION_MESSAGE);
            }

            progressBar.setValue(progress);
            progressBar.setString(progress + "%");

            String msg = getStatusMessage(progress);
            if (msg != null) {
                statusLabel.setText(msg);
            }
        });
        timer.start();
    }

    private String getStatusMessage(int p) {
        for (int i = STATUS_MESSAGES.length - 1; i >= 0; i--) {
            String entry = STATUS_MESSAGES[i];
            int threshold = Integer.parseInt(entry.substring(0, entry.indexOf('%')));
            if (p >= threshold) {
                return entry.substring(entry.indexOf(' ') + 1);
            }
        }
        return null;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) {
            }
            new BootStatusDetector().setVisible(true);
        });
    }
}
