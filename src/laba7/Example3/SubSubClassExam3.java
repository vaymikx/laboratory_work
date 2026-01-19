package laba7.Example3;

public class SubSubClassExam3 extends SubClassExam3{
    public String str;
    public SubSubClassExam3(int _value, char _ch, String _str){
        super(_value, _ch);
        this.str = _str;
    }
    public void getMethod(int _value, char _ch, String _str){
        super.getMethod(_value, _ch);
        this.str = _str;
    }

    @Override
    public String toString() {
        return "SubSubClassExam3{" +
                "str='" + str + '\'' +
                '}' +"\n"+ super.toString();
    }
}
