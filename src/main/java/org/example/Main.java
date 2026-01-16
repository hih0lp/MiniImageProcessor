package org.example;

import java.awt.Image;
import java.io.File;
import java.nio.file.Files;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;

public class Main {

    public static void main(String[] args) {
        File sourceImage = new File(IMG_FOLDER + "test.png");
        Image img = ImageIO.read(sourceImage);


    }
}
