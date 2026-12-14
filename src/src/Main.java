
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class Main extends JFrame {

    private final Color BG = new Color(235, 245, 232);
    private final Color GREEN = new Color(107, 158, 112);
    private final Color DARK = new Color(55, 91, 60);
    private final Color WHITE = Color.WHITE;

    private CardLayout cardLayout;
    private JPanel mainPanel;

    private ArrayList<String> selectedAnimals = new ArrayList<>();

    private JLabel timerLabel;
    private JPanel animalPanel;
    private JLabel statusLabel;

    private Timer timer;
    private int seconds = 0;
    private boolean running = false;

    private String nickname = "MY STUDY ROOM";

    public Main() {

        setTitle("MODI");
        setSize(1100, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        mainPanel.add(createStartPanel(), "start");
        mainPanel.add(createSelectPanel(), "select");
        mainPanel.add(createStudyPanel(), "study");

        add(mainPanel);
        setVisible(true);
    }

    // 시작 화면
    private JPanel createStartPanel() {

        JPanel panel = new JPanel();
        panel.setBackground(BG);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("MODI");
        title.setFont(new Font("맑은 고딕", Font.BOLD, 75));
        title.setForeground(DARK);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("Study with your little friends");
        subtitle.setFont(new Font("맑은 고딕", Font.PLAIN, 22));
        subtitle.setForeground(DARK);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton startButton = createButton("공부 시작하기");
        startButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        startButton.addActionListener(e -> {

            String name = JOptionPane.showInputDialog(
                    this, "닉네임을 입력해 주세요.");

            if (name != null && !name.trim().isEmpty()) {
                nickname = name.trim();
                cardLayout.show(mainPanel, "select");
            }
        });

        panel.add(Box.createVerticalGlue());
        panel.add(title);
        panel.add(Box.createVerticalStrut(15));
        panel.add(subtitle);
        panel.add(Box.createVerticalStrut(50));
        panel.add(startButton);
        panel.add(Box.createVerticalGlue());

        return panel;
    }

    // 동물 선택 화면
    private JPanel createSelectPanel() {

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(BG);

        JLabel title = new JLabel(
                "함께 공부할 친구를 선택해 주세요!",
                SwingConstants.CENTER);

        title.setFont(new Font("맑은 고딕", Font.BOLD, 30));
        title.setForeground(DARK);

        JPanel animals = new JPanel(new GridLayout(1, 3, 25, 0));
        animals.setBackground(BG);
        animals.setBorder(BorderFactory.createEmptyBorder(
                60, 60, 60, 60));

        String[] names = {"dog", "hamster", "duck"};
        String[] labels = {"강아지", "햄스터", "오리"};

        selectedAnimals.clear();

        for (int i = 0; i < names.length; i++) {

            String animal = names[i];

            JPanel card = new JPanel();
            card.setBackground(WHITE);
            card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));

            card.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(GREEN, 2),
                    BorderFactory.createEmptyBorder(20, 10, 20, 10)));

            JLabel image = new JLabel(
                    new ImageIcon("src/images/" + animal + ".gif"));

            image.setAlignmentX(Component.CENTER_ALIGNMENT);

            JLabel name = new JLabel(labels[i]);
            name.setFont(new Font("맑은 고딕", Font.BOLD, 23));
            name.setForeground(DARK);
            name.setAlignmentX(Component.CENTER_ALIGNMENT);

            JCheckBox checkBox = new JCheckBox("선택하기");
            checkBox.setFont(new Font("맑은 고딕", Font.PLAIN, 16));
            checkBox.setBackground(WHITE);
            checkBox.setAlignmentX(Component.CENTER_ALIGNMENT);

            checkBox.addActionListener(e -> {

                if (checkBox.isSelected()) {
                    selectedAnimals.add(animal);
                } else {
                    selectedAnimals.remove(animal);
                }
            });

            card.add(Box.createVerticalGlue());
            card.add(image);
            card.add(Box.createVerticalStrut(20));
            card.add(name);
            card.add(Box.createVerticalStrut(15));
            card.add(checkBox);
            card.add(Box.createVerticalGlue());

            animals.add(card);
        }

        JButton enterButton = createButton("스터디룸 입장");

        enterButton.addActionListener(e -> {

            if (selectedAnimals.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "동물을 한 마리 이상 선택해 주세요!");
                return;
            }

            updateAnimals();
            cardLayout.show(mainPanel, "study");
        });

        panel.add(title, BorderLayout.NORTH);
        panel.add(animals, BorderLayout.CENTER);
        panel.add(enterButton, BorderLayout.SOUTH);

        return panel;
    }

    // 스터디룸 화면
    private JPanel createStudyPanel() {

        JPanel panel = new JPanel(new BorderLayout(20, 20));
        panel.setBackground(BG);
        panel.setBorder(BorderFactory.createEmptyBorder(
                25, 35, 25, 35));

        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(BG);

        JLabel logo = new JLabel("MODI");
        logo.setFont(new Font("맑은 고딕", Font.BOLD, 35));
        logo.setForeground(DARK);

        JLabel nicknameLabel = new JLabel(nickname);
        nicknameLabel.setFont(new Font("맑은 고딕", Font.BOLD, 18));
        nicknameLabel.setForeground(DARK);

        top.add(logo, BorderLayout.WEST);
        top.add(nicknameLabel, BorderLayout.EAST);

        JPanel room = new JPanel(new BorderLayout());
        room.setBackground(new Color(215, 234, 211));
        room.setBorder(BorderFactory.createLineBorder(GREEN, 3));

        JLabel roomTitle = new JLabel(
                "오늘도 함께 공부해요!",
                SwingConstants.CENTER);

        roomTitle.setFont(new Font("맑은 고딕", Font.BOLD, 27));
        roomTitle.setForeground(DARK);

        animalPanel = new JPanel(new FlowLayout(
                FlowLayout.CENTER, 30, 30));
        animalPanel.setBackground(new Color(215, 234, 211));

        room.add(roomTitle, BorderLayout.NORTH);
        room.add(animalPanel, BorderLayout.CENTER);

        JPanel bottom = new JPanel();
        bottom.setBackground(WHITE);
        bottom.setLayout(new BoxLayout(bottom, BoxLayout.Y_AXIS));

        bottom.setBorder(BorderFactory.createEmptyBorder(
                15, 15, 15, 15));

        statusLabel = new JLabel("● 공부 준비 완료");
        statusLabel.setFont(new Font("맑은 고딕", Font.BOLD, 17));
        statusLabel.setForeground(GREEN);
        statusLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        timerLabel = new JLabel("00:00:00");
        timerLabel.setFont(new Font("맑은 고딕", Font.BOLD, 45));
        timerLabel.setForeground(DARK);
        timerLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton start = createButton("시작");
        JButton pause = createButton("일시정지");
        JButton reset = createButton("초기화");
        JButton exit = createButton("종료");

        JPanel buttons = new JPanel();
        buttons.setBackground(WHITE);

        buttons.add(start);
        buttons.add(pause);
        buttons.add(reset);
        buttons.add(exit);

        timer = new Timer(1000, e -> {
            seconds++;
            updateTimer();
        });

        start.addActionListener(e -> {

            if (!running) {
                timer.start();
                running = true;
                statusLabel.setText("● 공부 중");
            }
        });

        pause.addActionListener(e -> {

            timer.stop();
            running = false;
            statusLabel.setText("● 잠시 쉬는 중");
        });

        reset.addActionListener(e -> {

            timer.stop();
            running = false;
            seconds = 0;

            updateTimer();
            statusLabel.setText("● 공부 준비 완료");
        });

        exit.addActionListener(e -> {

            timer.stop();
            running = false;

            JOptionPane.showMessageDialog(this,
                    "오늘의 공부 시간: " + timerLabel.getText());

            seconds = 0;
            updateTimer();
            statusLabel.setText("● 공부 준비 완료");

            cardLayout.show(mainPanel, "start");
        });

        bottom.add(statusLabel);
        bottom.add(Box.createVerticalStrut(8));
        bottom.add(timerLabel);
        bottom.add(Box.createVerticalStrut(10));
        bottom.add(buttons);

        panel.add(top, BorderLayout.NORTH);
        panel.add(room, BorderLayout.CENTER);
        panel.add(bottom, BorderLayout.SOUTH);

        return panel;
    }

    // 선택한 동물 표시
    private void updateAnimals() {

        animalPanel.removeAll();

        for (String animal : selectedAnimals) {

            String path = "src/src/images/" + animal + ".gif";

            java.io.File file = new java.io.File(path);

            if (!file.exists()) {
                System.out.println("GIF 파일을 찾을 수 없습니다: "
                        + file.getAbsolutePath());
                continue;
            }

            ImageIcon icon = new ImageIcon(path);

            JLabel image = new JLabel(icon);
            animalPanel.add(image);
        }

        animalPanel.revalidate();
        animalPanel.repaint();
    }

    // 타이머 표시
    private void updateTimer() {

        int hours = seconds / 3600;
        int minutes = (seconds % 3600) / 60;
        int sec = seconds % 60;

        timerLabel.setText(String.format(
                "%02d:%02d:%02d",
                hours, minutes, sec));
    }

    // 버튼 디자인
    private JButton createButton(String text) {

        JButton button = new JButton(text);

        button.setFont(new Font("맑은 고딕", Font.BOLD, 16));
        button.setBackground(GREEN);
        button.setForeground(WHITE);
        button.setFocusPainted(false);

        button.setBorder(BorderFactory.createEmptyBorder(
                12, 25, 12, 25));

        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return button;
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> new Main());
    }
}
