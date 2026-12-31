package com.example;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class Art {
//  Source: https://github.com/thluiz/scholion/blob/main/clippings/2022-08/levelup-gitconnected-com--how-to-convert-an-image-to-ascii-art-with-python.md
//  Source: https://github.com/prabhatsingh1iitd-cell/ASCII-Art-Generator/blob/main/ASCIIArt.java#L20
    private static final String pixelCode = "`^\",:;Il!i~+_-?][}{1)(|/tfjrxnuvczXYUJCLQ0OZmwqpdbkhao*#MW&8%B@$";
    public static Color[][] colors;

    // Fixed: String -> Buffered Image for param source
    String[] ASCIIGenerator(BufferedImage source) {
//
//      Set numbers to ASCII code coordinates showing on the GUI
        int width = 130;
        int height = 100;
        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        double aspectRatio = image.getHeight() / (double) image.getWidth();
        double fontRatio = 0.55;
        int newHeight = Math.max(1, (int) (aspectRatio * width * fontRatio));

//      Fixed: Convert in 2D graphic
        Graphics2D graphics = image.createGraphics();
        graphics.drawImage(source, 0, 0, width, newHeight, null);
        graphics.dispose();

//      Fixed: Added Color
        colors = new Color[newHeight][width];   // before the loops

//      Refactored: Arrays to String instead of using normal String
//      Fixed: String[]
        String[] asciiConverter = new String[newHeight];
        for (int y = 0; y < newHeight; y++) {
            StringBuilder lines = new StringBuilder();
            int i;
            for (i = 0; i < width; i++) {
                int rgb = image.getRGB(i, y);
                colors[y][i] = new Color(rgb);          // inside the x loop
                int r = (rgb >> 16) & 0xFF; // Define color red formula
                int g = (rgb >> 8) & 0xFF;  // Define color green formula
                int b = rgb & 0xFF; // Define color blue formula
                int brightness = (r + g + b) / 3;
                int index = (brightness * (pixelCode.length() - 1)) / 255;
                lines.append(pixelCode.charAt(index));

            }
            asciiConverter[y] = lines.toString();
        }
        return asciiConverter;
    }

//  Fixed: generate for picture instead of pixel code
    public static void main(String[] args) throws IOException{
            Art art = new Art();
            BufferedImage picture = javax.imageio.ImageIO.read(new java.io.File("/Users/mac/Downloads/ASCII Art Evangelion/yt-dlp"));
            String[] output = art.ASCIIGenerator(picture);
//          Print pixel code
            for (String lines : output) {
                System.out.println(lines);
            }
    }
}
