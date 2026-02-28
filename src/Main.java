import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.geom.AffineTransform;
import java.util.Random;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class Main {


  public static void main(String[] args) {
    JFrame frame = new JFrame("Ant-ics");
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.setSize(470, 900);
    frame.setResizable(false);

    JPanel cardPanel = new JPanel();  // container for all screens
    CardLayout card = new CardLayout();
    cardPanel.setLayout(card);        // set the layout manager

// Create the screens
    Home home = new Home(cardPanel, card);
    Judging judging = new Judging(cardPanel, card);
    Gallery gallery = new Gallery(cardPanel, card);
    Garden garden = new Garden(cardPanel, card);

// Add screens to the container
    cardPanel.add(home, "HOME");
    cardPanel.add(judging, "JUDGING");
    cardPanel.add(gallery, "GALLERY");
    cardPanel.add(garden, "GARDEN");

// Add the card panel to the frame
    frame.add(cardPanel, BorderLayout.CENTER);

// Show a specific screen initially
    card.show(cardPanel, "HOME");

    frame.setVisible(true);
  }
}

