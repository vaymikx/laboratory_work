package laba5.Example5;

public class Task5 {

    private int value;

    public void setValue() {
        this.value = 0;
        outConsole("Метод без аргумента: ",this.value);
    }
    public void setValue(int newValue) {
        if (newValue > 100) {
            this.value = 100;
        } else {
            this.value = newValue;
        }
        outConsole("Метод с аргументом: ",this.value);
    }
    public Task5(int newValue) {
        if (newValue > 100) {
            this.value = 100;
        } else {
            this.value = newValue;
        }
        outConsole("Конструктор: ",this.value);
    }
    public void outConsole (String text, int _value){

        System.out.println(text + _value);
    }
}
