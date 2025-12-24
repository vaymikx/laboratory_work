package laba5.Example6;

public class Task6 {
    private int max =0;
    private int min =0;

    public void oneArgument(int value){
        max = Math.max(max, Math.max(value,min));
        min = Math.min(min, Math.min(value,max));
        System.out.println("Метод с одним аргументом:");
        outConsole();
    }
    public void twoArgument(int value1, int value2){
        max = Math.max(value1, value2);
        min = Math.min(value1, value2);
        System.out.println("Метод с двумя аргументом:");
        outConsole();
    }
    public Task6(int value) {
        max = Math.max(max, Math.max(value,min));
        min = Math.min(min, Math.min(value,max));
        System.out.println("Конструктор с одним аргументом:");
        outConsole();
    }
    public Task6(int value1, int value2){
        max = Math.max(value1, value2);
        min = Math.min(value1, value2);
        System.out.println("Конструктор с двумя аргументом:");
        outConsole();
    }
    public void outConsole()
    {
        System.out.println("Max: " + this.max + "\nMin: " + this.min);
    }
}
