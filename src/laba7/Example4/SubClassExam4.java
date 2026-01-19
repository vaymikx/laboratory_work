package laba7.Example4;

public class SubClassExam4 extends SupperClassExam4{
    public String str;
    public SubClassExam4(char _ch, String _str){
        super(_ch);
        this.str = _str;
    }
    public SubClassExam4(SubClassExam4 other){
        super(other);
        this.str = other.str;
    }

    @Override
    public String toString() {
        return "SubClassExam4{" +
                "str='" + str + '\'' +
                '}' + "\n"+ super.toString();
    }
}
