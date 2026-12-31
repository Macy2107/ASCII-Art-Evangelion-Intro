package com.example;

import javax.swing.*;
import javax.swing.text.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class Frame extends JFrame {
    public static void main(String[] args) throws BadLocationException, IOException {
//      Fixed: video to video.mp4
        String video = args.length > 0 ? args[0] : "video/video.mp4";

        JFrame frame = new JFrame();
        frame.setSize(new Dimension(930, 820));
        frame.setTitle("ASCII ART EVANGELION");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        frame.getContentPane().setBackground(Color.BLACK);
        frame.setForeground(Color.BLACK);

        // Show the ASCII art inside the frame, one color per character
        JTextPane textArea = new JTextPane();
        textArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        textArea.setBackground(Color.BLACK);
        textArea.setEditable(false);
        frame.add(new JScrollPane(textArea));
        frame.setVisible(true);

        // Added: Sound
        Process audio = new ProcessBuilder("ffplay", "-nodisp", "-autoexit", "-loglevel", "quiet", video).start();
        Runtime.getRuntime().addShutdownHook(new Thread(audio::destroy));

        int width = 320, height = 180; // size of each video frame

        // Fixed: picture: "-re" makes ffmpeg send frames at normal video speed
        Process ffmpeg = new ProcessBuilder("ffmpeg", "-loglevel", "error", "-re", "-i", video,
                "-vf", "fps=15,scale=" + width + ":" + height,
                "-f", "rawvideo", "-pix_fmt", "rgb24", "-")
                .redirectError(ProcessBuilder.Redirect.INHERIT)
                .start();

//      Image type must be RGB (Used in Buffer Image)
        Art art = new Art();
        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        byte[] data;

//      Read Bytes in RGB
        while ((data = ffmpeg.getInputStream().readNBytes(width * height * 3)).length == width * height * 3) {
            for (int i = 0; i < width * height; i++) {
                image.setRGB(i % width, i / width, new Color(
                        data[i * 3] & 0xFF,
                        data[i * 3 + 1] & 0xFF,
                        data[i * 3 + 2] & 0xFF)
                        .getRGB());
            }


            // Added: Convert the frame and put it in the text pane
            // Fixed: Added image for the output
            StyledDocument document = new DefaultStyledDocument();
//          Fixed: String[] with array in output
            String[] output = art.ASCIIGenerator(image);
            for (int y = 0; y < output.length; y++) {
                for (int x = 0; x < output[y].length(); x++) {

//                  Customize colors and style from Art class
                    SimpleAttributeSet style = new SimpleAttributeSet();
//                  Color of the character at row y, column x
                    StyleConstants.setForeground(style, Art.colors[y][x]);
//                  Font family: Monospace
                    StyleConstants.setFontFamily(style, Font.MONOSPACED);
                    document.insertString(document.getLength(), String.valueOf(output[y].charAt(x)), style);
                }
                document.insertString(document.getLength(), "\n", null);
            }
            SwingUtilities.invokeLater(() -> textArea.setStyledDocument(document)); // ADJUSTED
        }
    }
}

