package laba7.Example4;

public class SupperClassExam4 {
    public char ch;

    public SupperClassExam4(char _ch){
        this.ch = _ch;
    }
    public SupperClassExam4(SupperClassExam4 other){
        this.ch = other.ch;
    }

    @Override
    public String toString() {
        return "SupperClassExam4{" +
                "ch=" + ch +
                '}' ;
    }
}
