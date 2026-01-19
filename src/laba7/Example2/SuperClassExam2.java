package laba7.Example2;

public class SuperClassExam2 {
    private String str1;

    public SuperClassExam2(String text) {
        this.str1 = text;
    }

    // Метод для присваивания значения полю
    public void setTextField(String text) {
        this.str1 = text;
    }

    // Метод, возвращающий длину текстовой строки
    public int getTextLength() {
        return this.str1.length();
    }
}
