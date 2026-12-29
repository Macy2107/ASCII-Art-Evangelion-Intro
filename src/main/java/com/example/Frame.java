package com.example;

import javax.swing.*;
import java.awt.*;

public class Art extends JFrame {

    private int width;
    private int height;

//  No-arg constructor
    public Art() {

    }

//  Arg-constructor
    public Art(int width, int height) {
        this.width = width;
        this.height = height;
    }

    public void setUp() {
        setSize(new Dimension(width, height));
        setTitle("ASCII ART EVANGELION");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
        setBackground(Color.BLACK);
    }
}