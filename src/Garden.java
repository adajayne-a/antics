import java.awt.*;
import java.awt.geom.Path2D;
import java.util.Random;
import javax.swing.*;
import javax.swing.border.LineBorder;
public class Garden extends JPanel{
  public Garden(JPanel cardPanel, CardLayout card) {
    // Top menu buttons
    JButton gallery = new JButton("Gallery");
    gallery.setBackground(new Color(255,255,255));
    gallery.setOpaque(true);
    gallery.addActionListener(e -> { card.previous(cardPanel); });

    JButton judge = new JButton("Judge");
    judge.setBackground(new Color(255,255,255));
    judge.setOpaque(true);
    judge.addActionListener(e -> {card.previous(cardPanel); card.previous(cardPanel); });

    JButton home = new JButton("Home");
    home.setBackground(new Color(255,255,255));
    home.setOpaque(true);
    home.addActionListener(e -> { card.next(cardPanel); });
    JPanel buttonBar = new JPanel();

    buttonBar.setLayout(new GridLayout(1, 3));
    buttonBar.setBackground(new Color(255,255,255));
    buttonBar.add(gallery);
    buttonBar.add(home);
    buttonBar.add(judge);

    this.setLayout( new BorderLayout());
    this.add(buttonBar, BorderLayout.NORTH);

    JLayeredPane layered = new JLayeredPane();
    layered.setPreferredSize(new Dimension(460, 900));

    JPanel background = new JPanel() {
      @Override
      protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;

        // Gradient sky
        GradientPaint skyGrad = new GradientPaint(
            0, 0, new Color(201, 247, 255),
            0, 200, new Color(161, 195, 223));
        g2.setPaint(skyGrad);
        g2.fillRect(0, 0, getWidth(), getHeight());

        g2.setColor(new Color(160, 82, 45));
        g2.fillRect(0,800,getWidth(),100);
      }

    };

    background.setBounds(0, 0, 470, 900);
    layered.add(background, Integer.valueOf(0)); // bottom layer


    String[] flowerPaths = {
        "/Users/adajayne_a/IdeaProjects/untitled/src/Flower1.png",
        "/Users/adajayne_a/IdeaProjects/untitled/src/Flower5.png",
        "/Users/adajayne_a/IdeaProjects/untitled/src/Flower4.png",
        "/Users/adajayne_a/IdeaProjects/untitled/src/Flower6.png",
        "/Users/adajayne_a/IdeaProjects/untitled/src/Flower2.png",
        "/Users/adajayne_a/IdeaProjects/untitled/src/Flower3.png",
        "/Users/adajayne_a/IdeaProjects/untitled/src/Flower6.png",
        "/Users/adajayne_a/IdeaProjects/untitled/src/Flower2.png",
        "/Users/adajayne_a/IdeaProjects/untitled/src/Flower5.png",
        "/Users/adajayne_a/IdeaProjects/untitled/src/Flower3.png",
        "/Users/adajayne_a/IdeaProjects/untitled/src/Flower3.png",
        "/Users/adajayne_a/IdeaProjects/untitled/src/Flower1.png",
        "/Users/adajayne_a/IdeaProjects/untitled/src/Flower5.png",
        "/Users/adajayne_a/IdeaProjects/untitled/src/Flower2.png",
        "/Users/adajayne_a/IdeaProjects/untitled/src/Flower6.png",
        "/Users/adajayne_a/IdeaProjects/untitled/src/Flower3.png",
        "/Users/adajayne_a/IdeaProjects/untitled/src/Flower3.png",
        "/Users/adajayne_a/IdeaProjects/untitled/src/Flower1.png"
    };

    JPanel flowers = new JPanel(new GridLayout(4, 5, 10, 10));
    flowers.setBackground(new Color(160, 82, 45) ); // brown
    for (String path : flowerPaths) flowers.add(createFlower(path, 50, 50));
    layered.add(flowers, Integer.valueOf(1)); // layer above grass
    layered.setPreferredSize(new Dimension(470, 900));
    Dimension flowerPref = flowers.getPreferredSize();
    flowers.setBounds(0, 800 - flowerPref.height, 470, flowerPref.height);

// Make the image span the full width
    int paneWidth = 470;                     // same as layered pane width
    int imageHeight = 200;                   // you can adjust height
    int imageY = 800 - flowerPref.height - imageHeight;  // place above flower bed

    ImageIcon iIcon = new ImageIcon("/Users/adajayne_a/IdeaProjects/untitled/src/Unknown.png");
    Image iScaled = iIcon.getImage().getScaledInstance(paneWidth, imageHeight, Image.SCALE_SMOOTH);
    JLabel fullWidthImage = new JLabel(new ImageIcon(iScaled));
    fullWidthImage.setBounds(0, imageY, paneWidth, imageHeight);

    layered.add(fullWidthImage, Integer.valueOf(2));


    // Add layered pane to main panel
    this.add(layered, BorderLayout.CENTER);
  }
  private JPanel createFlower(String path, int width, int height) {

    int containerSize = 70;   // bigger than 50
    JPanel panel = new JPanel(null);
    panel.setPreferredSize(new Dimension(containerSize, containerSize));
    panel.setOpaque(false);

    ImageIcon icon = new ImageIcon(path);
    Image scaled = icon.getImage()
        .getScaledInstance(width, height, Image.SCALE_SMOOTH);

    JLabel label = new JLabel(new ImageIcon(scaled));

    Random rand = new Random();
    int x = rand.nextInt(containerSize - width);
    int y = rand.nextInt(containerSize - height);

    label.setBounds(x, y, width, height);
    panel.add(label);

    return panel;
  }

}