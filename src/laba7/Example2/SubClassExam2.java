package laba7.Example2;

public class SubClassExam2 extends SuperClassExam2{
    public int value;

    public SubClassExam2(String text, int number) {
        super(text);           // передаём текст в конструктор суперкласса
        this.value = number;
    }

    public void setFields(String text) {
        super.setTextField(text);
    }
    public void setFields(int number) {
        this.value = number;
    }
    public void setFields(String text, int number) {
        super.setTextField(text);
        this.value = number;
    }
}
