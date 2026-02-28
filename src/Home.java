import java.awt.*;
import java.awt.geom.*;
import java.util.Random;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class Home extends JPanel {
  private String accusation = getAccusation();
  Image backgroundImage;

  public Home(JPanel cardPanel, CardLayout card) {
    this.setLayout(new BorderLayout());
    this.setBackground(new Color(255, 255, 255));

    // --- TOP MENU BUTTONS ---
    JButton gallery = new JButton("Gallery");
    gallery.setBackground(new Color(255,255,255));
    gallery.setOpaque(true);
    gallery.addActionListener(e -> { card.next(cardPanel); card.next(cardPanel); });

    JButton judge = new JButton("Judge");
    judge.setBackground(new Color(255,255,255));
    judge.setOpaque(true);
    judge.addActionListener(e -> card.next(cardPanel));

    JButton garden = new JButton("Garden");
    garden.setBackground(new Color(255,255,255));
    garden.setOpaque(true);
    garden.addActionListener(e -> { card.next(cardPanel); card.next(cardPanel); card.next(cardPanel); });

    JPanel buttonBar = new JPanel();
    buttonBar.setLayout(new GridLayout(1, 3));
    buttonBar.setBackground(new Color(255,255,255));
    buttonBar.add(gallery);
    buttonBar.add(garden);
    buttonBar.add(judge);

    this.add(buttonBar, BorderLayout.NORTH);

    // --- CENTER PANEL WITH ANT AND INPUT ---
    JPanel centerPanel = new JPanel(null); // precise placement
    centerPanel.setOpaque(false);

    // Ant image
    ImageIcon antIcon = new ImageIcon("/Users/adajayne_a/IdeaProjects/untitled/src/ANT2.png");
    Image antImage = antIcon.getImage().getScaledInstance(100, 200, Image.SCALE_SMOOTH);
    JLabel antLabel = new JLabel(new ImageIcon(antImage));
    antLabel.setBounds(180, 610, 100, 200);
    centerPanel.add(antLabel);

    // Input text field
    JTextField reasonInput = new JTextField();
    reasonInput.setBounds(110, 540, 240, 30);
    reasonInput.setHorizontalAlignment(SwingConstants.CENTER);
    reasonInput.setFont(new Font("Calibri", Font.PLAIN, 13));
    reasonInput.setBorder(BorderFactory.createCompoundBorder(
        BorderFactory.createLineBorder(new Color(180,180,180), 1, true),
        new EmptyBorder(5,10,5,10)
    ));
    centerPanel.add(reasonInput);

    this.add(centerPanel, BorderLayout.CENTER);
    backgroundImage = new ImageIcon("/Users/adajayne_a/IdeaProjects/untitled/src/FlowerBackground2.png").getImage();
  }

  @Override
  protected void paintComponent(Graphics g) {
    super.paintComponent(g);
    Graphics2D g2 = (Graphics2D) g;

    g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);



    // --- BACKGROUND GRADIENT ---
    GradientPaint grassGrad = new GradientPaint(0, 285, new Color(201, 247, 255), 0, 900, new Color(119, 158, 207));
    g2.setPaint(grassGrad);
    g2.fillRect(0, 285, 470, 750);

    // --- SCREEN TIME CHART ---
    g2.setColor(new Color(210, 210, 210));
    g2.drawRect(0, 20, 470, 264);

    g2.setColor(new Color(255,255,255));
    g2.fillRect(20,50,110,50);

    // Labels
    g2.setFont(new Font("Calibri", Font.PLAIN, 11));
    g2.setColor(new Color(28, 27, 28));
    g2.drawString("Daily Average", 18, 65);

    g2.setFont(new Font("Calibri", Font.BOLD, 28));
    g2.setColor(Color.BLACK);
    g2.drawString("6h 52m", 18, 97);

    g2.setFont(new Font("Calibri", Font.PLAIN, 11));
    g2.setColor(new Color(28, 27, 28));
    g2.drawString("\u2193 5% from last week", 265, 100);

    // Bar chart
    int chartX = 18, chartY = 108, chartW = 375, chartH = 100;
    g2.setColor(new Color(245, 245, 245));
    g2.fillRect(chartX, chartY, chartW, chartH);

    String[] days = {"S", "M", "T", "W", "T", "F", "S"};
    float[][] bars = {
        {0.28f, 0.10f, 0.28f},
        {0.18f, 0.13f, 0.32f},
        {0.12f, 0.00f, 0.22f},
        {0f, 0f, 0f},
        {0f, 0f, 0f},
        {0f, 0f, 0f},
        {0f, 0f, 0f}
    };

    int barW = 28, barGap = chartW / 7;
    for (int i = 0; i < 7; i++) {
      int bx = chartX + i * barGap + (barGap - barW) / 2;
      int bottom = chartY + chartH;
      int blueH = (int) (bars[i][2] * chartH);
      int orangeH = (int) (bars[i][1] * chartH);
      int grayH = (int) (bars[i][0] * chartH);

      g2.setColor(new Color(202, 238, 251));
      g2.fillRect(bx, bottom - blueH, barW, blueH);
      g2.setColor(new Color(246, 161, 236));
      g2.fillRect(bx, bottom - blueH - orangeH, barW, orangeH);
      g2.setColor(new Color(246, 198, 173));
      g2.fillRect(bx, bottom - blueH - orangeH - grayH, barW, grayH);

      g2.setColor(new Color(11, 11, 11));
      g2.setFont(new Font("Calibri", Font.PLAIN, 10));
      g2.drawString(days[i], bx + barW / 2 - 4, chartY + chartH + 15);
    }

    // --- TREES FILLED ONLY ---
    g2.setColor(new Color(60, 35, 10));
    g2.fillRect(30, 760, 18, 85);
    g2.setColor(new Color(15, 70, 20));
    int[] tx1 = {-5, 39, 83};
    int[] ty1 = {820, 750, 820};
    g2.fillPolygon(tx1, ty1, 3);
    g2.setColor(new Color(20, 90, 30));
    int[] tx2 = {5, 39, 73};
    int[] ty2 = {795, 730, 795};
    g2.fillPolygon(tx2, ty2, 3);
    g2.setColor(new Color(25, 110, 35));
    int[] tx3 = {15, 39, 63};
    int[] ty3 = {770, 705, 770};
    g2.fillPolygon(tx3, ty3, 3);

    g2.setColor(new Color(60, 35, 10));
    g2.fillRect(410, 760, 18, 85);
    g2.setColor(new Color(15, 70, 20));
    int[] tx4 = {375, 419, 463};
    int[] ty4 = {820, 750, 820};
    g2.fillPolygon(tx4, ty4, 3);
    g2.setColor(new Color(20, 90, 30));
    int[] tx5 = {385, 419, 453};
    int[] ty5 = {795, 730, 795};
    g2.fillPolygon(tx5, ty5, 3);
    g2.setColor(new Color(25, 110, 35));
    int[] tx6 = {395, 419, 443};
    int[] ty6 = {770, 705, 770};
    g2.fillPolygon(tx6, ty6, 3);

    // --- GRASS ---
    g2.setColor(new Color(45, 155, 45));
    int[] grassPositions = {50, 90, 130, 165, 210, 255, 295, 335, 375};
    for (int gx : grassPositions) {
      Path2D leftBlade = new Path2D.Float();
      leftBlade.moveTo(gx, 845);
      leftBlade.lineTo(gx + 4, 845);
      leftBlade.curveTo(gx + 4, 825, gx - 8, 810, gx - 10, 795);
      leftBlade.curveTo(gx - 12, 798, gx - 6, 815, gx, 845);
      g2.fill(leftBlade);

      Path2D midBlade = new Path2D.Float();
      midBlade.moveTo(gx + 4, 845);
      midBlade.lineTo(gx + 8, 845);
      midBlade.curveTo(gx + 8, 825, gx + 10, 805, gx + 8, 790);
      midBlade.curveTo(gx + 4, 800, gx + 4, 823, gx + 4, 845);
      g2.fill(midBlade);

      Path2D rightBlade = new Path2D.Float();
      rightBlade.moveTo(gx + 8, 845);
      rightBlade.lineTo(gx + 12, 845);
      rightBlade.curveTo(gx + 12, 825, gx + 18, 810, gx + 22, 795);
      rightBlade.curveTo(gx + 18, 798, gx + 10, 815, gx + 8, 845);
      g2.fill(rightBlade);
    }

    // --- SPEECH BUBBLE ---
    g2.setColor(new Color(255, 255, 255));
    g2.fillRoundRect(60, 430, 320, 180, 50, 50);


    // Tail
    g2.setColor(new Color(255, 255, 255));
    int[] tailX = {210, 230, 245};
    int[] tailY = {610, 635, 610};
    g2.fillPolygon(tailX, tailY, 3);

    // Accusation text
    g2.setColor(Color.BLACK);
    g2.setFont(new Font("Calibri", Font.PLAIN, 16));
    drawCenteredString(g2, accusation, 220, 510);

    drawCenteredString(g2, "EXPLAIN YOURSELF!", 220, 540);

    g2.setColor(new Color(25, 110, 35));
    g2.fillRect(0,830,getWidth(),50);

  }

  private void drawCenteredString(Graphics2D g2, String text, int cx, int y) {
    FontMetrics fm = g2.getFontMetrics();
    g2.drawString(text, cx - fm.stringWidth(text) / 2, y);
  }

  public String getAccusation() {
    String[] apps = {"TikTok", "Instagram", "YouTube", "Twitter", "Snapchat"};
    Random rand = new Random();
    String app = apps[rand.nextInt(apps.length)];
    int hours = rand.nextInt(5) + 1;
    return "You spent " + hours + " hours on " + app + " today";
  }

}