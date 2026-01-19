package laba7.Example4;

public class Example4 {
    public static void main(String[] args) {
        SubSubClassExam4 subSubClass = new SubSubClassExam4('U', "Текст", 459);
        System.out.println(subSubClass.toString());

        SupperClassExam4 obj = new SupperClassExam4(' ');
        obj.ch = subSubClass.ch;
        System.out.println("Копия SupperClassExam4:"+obj.ch);

        SubClassExam4 obj1 = new SubClassExam4(' ', "");
        obj1.str = subSubClass.str;
        System.out.println("Копия SubClassExam4:"+obj1.str);

        SubSubClassExam4 obj2 = new SubSubClassExam4(' ', "", 0);
        obj2.value = subSubClass.value;
        System.out.println("Копия SubSubClassExam4:"+obj2.value);
    }
}
