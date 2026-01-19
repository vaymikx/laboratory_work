package laba7.Example2;

public class Example2 {
    public static void main(String[] args) {
        SubClassExam2 subClass = new SubClassExam2("текстовое поле", 56);

        System.out.println("Символов в тексте: " + subClass.getTextLength());
        System.out.println("Число: " + subClass.value);
    }
}
