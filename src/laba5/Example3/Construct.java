package laba5.Example3;

public class Construct {
    private int value1;
    private int value2;

    public Construct() {
        this.value1=50;
        this.value2=100;
        System.out.print("Конструктор без аргументов: " + "Значение 1-"+value1+" Значение 2-"+value2 + "\n");
    }
    public Construct(int _value) {
        this.value1=_value;
        System.out.print("Конструктор с одним аргументом: " + "Значение 1-"+value1+" Значение 2-"+value2 + "\n");
    }
    public Construct(int _value1, int _value2) {
        this.value1=_value1;
        this.value2=_value2;
        System.out.print("Конструктор с двумя аргументами: " + "Значение 1-"+value1+" Значение 2-"+value2 );
    }
}
