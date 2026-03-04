/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package automaticmultimediatranslationsystem;

/**
 *
 * @author VICTUS
 */
public class AutomaticMultimediaTranslationSystem {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        // سياق الترجمة
        TranslationContext context = new TranslationContext();

        // اختيار استراتيجية الترجمة النصية
        context.setStrategy(new TextTranslation());
        context.executeTranslation("Hello, this is a text to be translated.");

        // اختيار استراتيجية الترجمة الصوتية
        context.setStrategy(new AudioTranslation());
        context.executeTranslation("Audio content to be translated.");

        // اختيار استراتيجية الترجمة الفيديو والصور
        context.setStrategy(new VideoImageTranslation());
        context.executeTranslation("Video content to be translated.");
    }
    
}
