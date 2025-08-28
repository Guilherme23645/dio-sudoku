package depaula.sudoku;

import depaula.sudoku.ui.custom.frame.MainFrame;
import depaula.sudoku.ui.custom.panel.MainPanel;

import javax.swing.*;
import java.awt.*;

public class UIMain {
    public static void main(String[] args) {
        Dimension dimension = new Dimension(600,600);
        JPanel mainPanel = new MainPanel(dimension);
        JFrame mainFrame = new MainFrame(dimension, mainPanel);
        mainFrame.revalidate();
        mainFrame.repaint();
    }

}
