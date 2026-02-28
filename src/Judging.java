import java.awt.*;
import java.awt.event.*;
import java.util.Random;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class Judging extends JPanel implements ActionListener {

  JButton guilty;
  JButton notGuilty;
  JLabel reason;
  JLabel label;
  String app = "Instagram";
  String name;
  JPanel center;
  JLabel adaLabel;
  JLabel beckyLabel;
  JLabel anikaLabel;
  Image backgroundImage;

  public Judging(JPanel cardPanel, CardLayout card) {

    this.setLayout(new BorderLayout());
    this.setBackground(new Color(255,255,255));


    // Top menu buttons
    JButton gallery = new JButton("Gallery");
    gallery.setBackground(new Color(255,255,255));
    gallery.setOpaque(true);
    gallery.addActionListener(e -> card.next(cardPanel));

    JButton judge = new JButton("Judge");
    judge.setBackground(new Color(255,255,255));
    judge.setOpaque(true);

    JButton home = new JButton("Home"); // assign to class field
    home.setBackground(new Color(255,255,255));
    home.setOpaque(true);
    home.addActionListener(e -> card.previous(cardPanel));

    JPanel buttonBar = new JPanel();
    buttonBar.setLayout(new GridLayout(1, 3));
    buttonBar.setBackground(new Color(255,255,255));
    buttonBar.add(gallery);
    buttonBar.add(home);
    buttonBar.add(judge);

    this.add(buttonBar, BorderLayout.NORTH);

    // South panel with accusation and buttons
    JPanel south = new JPanel();
    south.setLayout(new GridLayout(2, 1));
    south.setBackground(new Color(255,255,255));
    south.setBorder(new EmptyBorder(50, 50, 50, 50));

    center = new JPanel();
    center.setLayout(new GridLayout(2,1));
    center.setBackground(new Color(255,255,255));

    String accusation = getAccusation(); // sets app
    label = new JLabel(accusation, SwingConstants.CENTER);
    label.setFont(new Font("Arial Black", Font.PLAIN, 25));
    label.setHorizontalAlignment(SwingConstants.CENTER);

    ImageIcon adaIcon = new ImageIcon("/Users/adajayne_a/IdeaProjects/untitled/src/IMG_8029_2.jpg");
    Image adaImage = adaIcon.getImage().getScaledInstance(300, 300, Image.SCALE_SMOOTH);
    ImageIcon scaledAda = new ImageIcon(adaImage);
    adaLabel = new JLabel(scaledAda);
    adaLabel.setBorder(new EmptyBorder(100,10,10,10));

    ImageIcon beckyIcon = new ImageIcon("/Users/adajayne_a/IdeaProjects/untitled/src/IMG_2633.jpg");
    Image beckyImage = beckyIcon.getImage().getScaledInstance(300, 300, Image.SCALE_SMOOTH);
    ImageIcon scaledBecky = new ImageIcon(beckyImage);
    beckyLabel = new JLabel(scaledBecky);
    beckyLabel.setBorder(new EmptyBorder(100,10,10,10));

    ImageIcon anikaIcon = new ImageIcon("/Users/adajayne_a/IdeaProjects/untitled/src/28D73DEA-3E94-433D-8EA2-7DB9E105DC07 2.jpg");
    Image anikaImage = anikaIcon.getImage().getScaledInstance(300, 300, Image.SCALE_SMOOTH);
    ImageIcon scaledAnika = new ImageIcon(anikaImage);
    anikaLabel = new JLabel(scaledAnika);
    anikaLabel.setBorder(new EmptyBorder(100,10,10,10));

    center.add(label);
    center.add(adaLabel);

    reason = new JLabel(getReasonForApp(app), SwingConstants.CENTER);
    reason.setFont(new Font("Arial", Font.PLAIN, 15));

    JPanel guiltyNotGuilty = new JPanel();
    guiltyNotGuilty.setLayout(new GridLayout(1, 2, 20, 0));
    guiltyNotGuilty.setBackground(new Color(255,255,255));

    guilty = new JButton("GUILTY");
    guilty.addActionListener(this);
    guilty.setBackground(new Color(255,163,165));
    guilty.setFont(new Font("Arial", Font.BOLD, 15));
    guilty.setOpaque(true);
    guilty.setContentAreaFilled(true);


    notGuilty = new JButton("NOT GUILTY");
    notGuilty.addActionListener(this);
    notGuilty.setBackground(new Color(131,203,235));
    notGuilty.setOpaque(true);
    notGuilty.setFont(new Font("Arial", Font.BOLD, 15));
    notGuilty.setContentAreaFilled(true);

    guiltyNotGuilty.add(guilty);
    guiltyNotGuilty.add(notGuilty);

    south.add(reason);
    south.add(guiltyNotGuilty);
    south.setBorder(new EmptyBorder(100,100,150,100));

    this.add(center, BorderLayout.CENTER);
    this.add(south, BorderLayout.SOUTH);


    buttonBar.setOpaque(false);
    center.setOpaque(false);
    south.setOpaque(false);
    guiltyNotGuilty.setOpaque(false);
    backgroundImage = new ImageIcon("/Users/adajayne_a/IdeaProjects/untitled/src/FlowerBackground2.png").getImage();

  }

  // Action listener for GUILTY / NOT GUILTY buttons
  @Override
  public void actionPerformed(ActionEvent e) {
    if (e.getSource() == guilty || e.getSource() == notGuilty) {
      String accusation = getAccusation(); // updates app
      label.setText(accusation);
      reason.setText(getReasonForApp(app));
      if (name.equals("Becky")){
        center.remove(adaLabel);
        center.remove(anikaLabel);
        center.add(beckyLabel);
        center.revalidate();
        center.repaint();
      }
      if (name.equals("Ada")){
        center.remove(beckyLabel);
        center.remove(anikaLabel);
        center.add(adaLabel);
        center.revalidate();
        center.repaint();
      }
      if (name.equals("Anika")){
        center.remove(adaLabel);
        center.remove(beckyLabel);
        center.add(anikaLabel);
        center.revalidate();
        center.repaint();
      }
    }
  }

  // Random reason matching the app
  public String getReasonForApp(String app) {
    Random rand = new Random();
    String[] reasons;

    switch (app) {
      case "TikTok":
        reasons = new String[]{
            "I was doomscrolling",
            "I was watching funny short videos",
            "I lost track of time scrolling memes"
        };
        break;
      case "Instagram":
        reasons = new String[]{
            "I was stalking my friends",
            "I was posting photos",
            "I was checking stories"
        };
        break;
      case "YouTube":
        reasons = new String[]{
            "I was learning something new",
            "I was watching tutorials",
            "I was catching up on videos"
        };
        break;
      case "Twitter":
        reasons = new String[]{
            "I was checking the news",
            "I was reading threads",
            "I was following trending topics"
        };
        break;
      case "Snapchat":
        reasons = new String[]{
            "I was keeping in touch with friends",
            "I was sending snaps",
            "I was chatting with people"
        };
        break;
      default:
        reasons = new String[]{"I was doing something"};
    }

    return reasons[rand.nextInt(reasons.length)];


  }

  // Random accusation
  public String getAccusation() {
    String[] names = {"Ada", "Anika", "Becky"};
    String[] apps = {"TikTok", "Instagram", "YouTube", "Twitter", "Snapchat"};
    Random rand = new Random();

    app = apps[rand.nextInt(apps.length)]; // update app

    name = names[rand.nextInt(names.length)];
    int hours = rand.nextInt(5) + 1;

    return "<html>" + name + " spent " + hours + " hours<br>on " + app + " today</html>";
  }

  @Override
  protected void paintComponent(Graphics g) {
    super.paintComponent(g);

    g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
    g.setColor(new Color(255,255,255));
    g.fillRect(50,650,350,100);
    g.fillRect(50,120,350,100);
  }
}