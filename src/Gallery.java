import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class Gallery extends JPanel {

  public Gallery(JPanel cardPanel, CardLayout card) {

    this.setLayout(new BorderLayout());
    this.setBackground(Color.WHITE);

    // ===== TOP BUTTON BAR =====
    JButton gallery = new JButton("Gallery");
    gallery.setBackground(Color.WHITE);
    gallery.setOpaque(true);

    JButton judge = new JButton("Judge");
    judge.setBackground(Color.WHITE);
    judge.setOpaque(true);
    judge.addActionListener(e -> card.previous(cardPanel));

    JButton home = new JButton("Home");
    home.setBackground(Color.WHITE);
    home.setOpaque(true);
    home.addActionListener(e -> {
      card.next(cardPanel);
      card.next(cardPanel);
    });

    JPanel buttonBar = new JPanel(new GridLayout(1, 3));
    buttonBar.setBackground(Color.WHITE);
    buttonBar.add(gallery);
    buttonBar.add(home);
    buttonBar.add(judge);

    JLabel title = new JLabel("My Gallery", SwingConstants.CENTER);
    title.setForeground(new Color(50, 50, 50));
    title.setFont(new Font("Arial", Font.BOLD, 18));
    title.setBorder(new EmptyBorder(10, 0, 10, 0));

    JPanel topPanel = new JPanel(new BorderLayout());
    topPanel.setBackground(Color.WHITE);
    topPanel.add(buttonBar, BorderLayout.NORTH);
    topPanel.add(title, BorderLayout.CENTER);

    this.add(topPanel, BorderLayout.NORTH);

    // ===== CENTER GALLERY GRID =====
    JPanel center = new JPanel(new GridLayout(0, 3, 0, 0)); // 3 per row
    center.setBackground(Color.WHITE);

    // Load and add images
    center.add(createImageLabel(loadImage("IMG_9634.JPG")));
    center.add(createImageLabel(loadImage("IMG_9635.JPG")));
    center.add(createImageLabel(loadImage("IMG_9636.JPG")));
    center.add(createImageLabel(loadImage("IMG_9638.JPG")));
    center.add(createImageLabel(loadImage("IMG_9639.JPG")));
    center.add(createImageLabel(loadImage("IMG_9640.JPG")));
    center.add(createImageLabel(loadImage("IMG_9641.JPG")));
    center.add(createImageLabel(loadImage("IMG_9642.JPG")));
    center.add(createImageLabel(loadImage("IMG_9643.JPG")));
    center.add(createImageLabel(loadImage("IMG_9634.JPG")));
    center.add(createImageLabel(loadImage("IMG_9635.JPG")));
    center.add(createImageLabel(loadImage("IMG_9636.JPG")));
    center.add(createImageLabel(loadImage("IMG_9638.JPG")));
    center.add(createImageLabel(loadImage("IMG_9639.JPG")));
    center.add(createImageLabel(loadImage("IMG_9640.JPG")));

    // OPTIONAL: Add scroll support
    JScrollPane scrollPane = new JScrollPane(center);
    scrollPane.setBorder(null);
    scrollPane.getVerticalScrollBar().setUnitIncrement(16);

    this.add(scrollPane, BorderLayout.CENTER);
  }

  // ===== Helper: Load and scale image =====
  private Image loadImage(String fileName) {
    String basePath = "/Users/adajayne_a/IdeaProjects/untitled/src/";
    ImageIcon icon = new ImageIcon(basePath + fileName);
    return icon.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH);
  }

  // ===== Helper: Create styled image label =====
  private JLabel createImageLabel(Image image) {
    JLabel label = new JLabel(new ImageIcon(image));
    label.setHorizontalAlignment(SwingConstants.CENTER);
    label.setBorder(BorderFactory.createLineBorder(
        new Color(255,255,255)));
    return label;
  }
}