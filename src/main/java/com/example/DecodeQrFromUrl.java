package com.example;

import com.google.zxing.*;
import com.google.zxing.client.j2se.BufferedImageLuminanceSource;
import com.google.zxing.common.HybridBinarizer;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;

public class DecodeQrFromUrl {
    public static void main(String[] args) throws Exception {
        // Replace with your actual local file path
        String qrImagePath = "C:\\Users\\ASUS\\Downloads\\frame.png";

        // Read image from local file
        BufferedImage bufferedImage = ImageIO.read(new File(qrImagePath));

        // Convert image to binary bitmap for ZXing
        LuminanceSource source = new BufferedImageLuminanceSource(bufferedImage);
        BinaryBitmap bitmap = new BinaryBitmap(new HybridBinarizer(source));

        try {
            Result result = new MultiFormatReader().decode(bitmap);
            System.out.println("Decoded text: " + result.getText());
        } catch (NotFoundException e) {
            System.out.println("QR code not found/decodable in image.");
 }
}
}