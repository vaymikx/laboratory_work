package laba7.Example1;

public class Example1 {
    public static void main(String[] args) {
        SupperClassTest superClassObject =
                new SupperClassTest("передал в конструктор суперкласса");
        String className = superClassObject.toString();
        System.out.println(className);

        SubClasstest subClassObject1 =
                new SubClasstest( "передал в конструктор подкласса");
        String subClassName = subClassObject1.toString();
        System.out.println(subClassName);

        SubClasstest subClassObject2 =
                new SubClasstest("передал в конструктор подкласса",  "где два параметра");
        String subClassName2 = subClassObject2.toString();
        System.out.println(subClassName2);
    }
}
