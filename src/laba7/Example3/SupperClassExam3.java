package laba7.Example3;

public class SupperClassExam3 {
    public int int1;

    public SupperClassExam3(int _value){
        this.int1 = _value;
    }

    public SupperClassExam3() {
    }

    public void getMethod(int _value){
        this.int1 = _value;
    }

    @Override
    public String toString() {
        return "SupperClassExam3{" +
                "int1=" + int1 +
                '}';
    }
}
