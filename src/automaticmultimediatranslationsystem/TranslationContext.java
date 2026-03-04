/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package automaticmultimediatranslationsystem;

/**
 *
 * @author VICTUS
 */
public class TranslationContext {
    private TranslationStrategy strategy;

    // تعيين الاستراتيجية
    public void setStrategy(TranslationStrategy strategy) {
        this.strategy = strategy;
    }

    // تنفيذ الترجمة باستخدام الاستراتيجية المحددة
    public void executeTranslation(String content) {
        strategy.translate(content);
    }
}
