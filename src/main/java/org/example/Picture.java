package org.example;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.Random;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Picture{
    int width;
    int height;
    String imgName;
    BufferedImage bufImage;
    String IMG_FOLDER = "C:/Studying/Java/ImageProcessor/src/main/resources/Images";


    public Picture(String name){
        imgName = name;

        try{
            bufImage = ImageIO.read(new File(imgName));
        } catch (IOException ex){
            Logger.getLogger(Picture.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public Picture(int w, int h){
        height = h;
        width = w;
        bufImage = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
    }

    public int width(){
        width = bufImage.getWidth();
        return width;
    }

    public int height(){
        height = bufImage.getHeight();
        return height;
    }

    public Color get(int col, int row){
        Color color = new Color(bufImage.getRGB(col, row));
        return color;
    }

    public void set(int col, int row, Color color){
        bufImage.setRGB(col, row, color.getRGB());
    }

    public void show(){
        try {
            File saveAs = new File(IMG_FOLDER + "/" + new Random().nextInt() + ".png");
            ImageIO.write(bufImage, "png", saveAs);

            Desktop.getDesktop().open(saveAs);
        } catch (IOException ex) {
            Logger.getLogger(Picture.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
/// Обещаю вернуться к тебе, чувачок :)
}
