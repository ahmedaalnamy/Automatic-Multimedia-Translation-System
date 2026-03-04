/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package automaticmultimediatranslationsystem;

/**
 *
 * @author VICTUS
 */
public class VideoImageTranslation implements TranslationStrategy {
    @Override
    public void translate(String content) {
        System.out.println("Extracting text from video/image and translating: " + content);
        // منطق الترجمة من الفيديو والصور هنا
    }
}