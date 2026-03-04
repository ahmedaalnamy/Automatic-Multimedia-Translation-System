/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package automaticmultimediatranslationsystem;

/**
 *
 * @author VICTUS
 */
public class AudioTranslation implements TranslationStrategy {
    @Override
    public void translate(String content) {
        System.out.println("Converting audio to text and translating: " + content);
        // منطق تحويل الصوت إلى نص ثم ترجمته
    }
}