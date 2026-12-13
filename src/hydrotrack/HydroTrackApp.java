package hydrotrack;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/** HydroTrack: a small, self-contained Java desktop demo of a daily water tracker. */
public final class HydroTrackApp {
    private static final int DAILY_GOAL_ML = 2000;
    private static final Color NAVY = new Color(16, 42, 67);
    private static final Color BLUE = new Color(31, 119, 180);
    private static final Color PALE = new Color(238, 247, 251);
    private static final List<Integer> entries = new ArrayList<>();

    private final JFrame frame = new JFrame("HydroTrack — Daily Hydration");
    private final JLabel totalLabel = new JLabel();
    private final JLabel statusLabel = new JLabel("Small sips add up. Track your water today.");
    private final JProgressBar progress = new JProgressBar(0, DAILY_GOAL_ML);
    private final DefaultListModel<String> entryModel = new DefaultListModel<>();
    private final JList<String> entryList = new JList<>(entryModel);

    private HydroTrackApp() {
        frame.setTitle("SR HydroTrack — Daily Hydration");
        try {
            java.net.URL logoUrl = HydroTrackApp.class.getResource("/sr-hydrotrack-logo.png");
            if (logoUrl != null) frame.setIconImage(new ImageIcon(logoUrl).getImage());
        } catch (RuntimeException ignored) {
            // The app remains usable if the optional window icon is unavailable.
        }
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        frame.setMinimumSize(new Dimension(390, 650));
        frame.setSize(430, 720);
        frame.setLocationRelativeTo(null);
        frame.setContentPane(buildScreen());
        refresh();
    }

    private JPanel buildScreen() {
        JPanel screen = new JPanel(new BorderLayout(0, 16));
        screen.setBackground(PALE);
        screen.setBorder(new EmptyBorder(24, 22, 22, 22));

        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        JLabel title = new JLabel("SR HydroTrack");
        title.setFont(new Font("SansSerif", Font.BOLD, 30));
        title.setForeground(NAVY);
        JLabel date = new JLabel(LocalDate.now().format(DateTimeFormatter.ofPattern("EEEE, MMM d")));
        date.setFont(new Font("SansSerif", Font.PLAIN, 14));
        date.setForeground(new Color(82, 105, 122));
        header.add(title, BorderLayout.NORTH);
        header.add(date, BorderLayout.SOUTH);

        JPanel center = new JPanel();
        center.setOpaque(false);
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));
        center.add(goalCard());
        center.add(Box.createVerticalStrut(18));
        JLabel logTitle = new JLabel("Today's water log");
        logTitle.setFont(new Font("SansSerif", Font.BOLD, 18));
        logTitle.setForeground(NAVY);
        logTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        center.add(logTitle);
        center.add(Box.createVerticalStrut(8));
        entryList.setVisibleRowCount(7);
        entryList.setFont(new Font("SansSerif", Font.PLAIN, 15));
        entryList.setFixedCellHeight(38);
        entryList.setSelectionBackground(new Color(213, 235, 246));
        JScrollPane scroll = new JScrollPane(entryList);
        scroll.setAlignmentX(Component.LEFT_ALIGNMENT);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(218, 230, 237)));
        center.add(scroll);

        JPanel bottom = new JPanel(new BorderLayout(0, 12));
        bottom.setOpaque(false);
        statusLabel.setForeground(new Color(82, 105, 122));
        statusLabel.setFont(new Font("SansSerif", Font.PLAIN, 13));
        bottom.add(statusLabel, BorderLayout.NORTH);
        JPanel buttons = new JPanel(new GridLayout(1, 3, 9, 0));
        buttons.setOpaque(false);
        buttons.add(amountButton("+150 ml", 150));
        buttons.add(amountButton("+250 ml", 250));
        buttons.add(amountButton("+500 ml", 500));
        bottom.add(buttons, BorderLayout.CENTER);
        JButton undo = new JButton("Undo last entry");
        undo.addActionListener(e -> {
            if (!entries.isEmpty()) {
                entries.remove(entries.size() - 1);
                statusLabel.setText("Last entry removed.");
                refresh();
            } else {
                statusLabel.setText("There is no entry to undo yet.");
            }
        });
        bottom.add(undo, BorderLayout.SOUTH);

        screen.add(header, BorderLayout.NORTH);
        screen.add(center, BorderLayout.CENTER);
        screen.add(bottom, BorderLayout.SOUTH);
        return screen;
    }

    private JPanel goalCard() {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(218, 230, 237)),
                new EmptyBorder(18, 18, 18, 18)));
        JLabel caption = new JLabel("DAILY GOAL");
        caption.setFont(new Font("SansSerif", Font.BOLD, 12));
        caption.setForeground(BLUE);
        totalLabel.setFont(new Font("SansSerif", Font.BOLD, 28));
        totalLabel.setForeground(NAVY);
        progress.setStringPainted(false);
        progress.setForeground(BLUE);
        progress.setBackground(new Color(226, 236, 242));
        progress.setBorderPainted(false);
        progress.setPreferredSize(new Dimension(300, 13));
        card.add(caption);
        card.add(Box.createVerticalStrut(8));
        card.add(totalLabel);
        card.add(Box.createVerticalStrut(12));
        card.add(progress);
        return card;
    }

    private JButton amountButton(String label, int amount) {
        JButton button = new JButton(label);
        button.setFont(new Font("SansSerif", Font.BOLD, 14));
        button.setForeground(Color.WHITE);
        button.setBackground(BLUE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(12, 4, 12, 4));
        button.addActionListener(e -> {
            entries.add(amount);
            statusLabel.setText(amount + " ml added to today's log.");
            refresh();
        });
        return button;
    }

    private void refresh() {
        int total = entries.stream().mapToInt(Integer::intValue).sum();
        totalLabel.setText(String.format("%,d ml  /  %,d ml", total, DAILY_GOAL_ML));
        progress.setValue(Math.min(total, DAILY_GOAL_ML));
        entryModel.clear();
        for (int i = entries.size() - 1; i >= 0; i--) {
            entryModel.addElement(String.format("  💧  %d ml", entries.get(i)));
        }
        if (total >= DAILY_GOAL_ML) statusLabel.setText("Daily goal reached. Great job staying hydrated!");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new HydroTrackApp().frame.setVisible(true));
    }
}
