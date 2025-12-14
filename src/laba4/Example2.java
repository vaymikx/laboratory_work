package laba4;

public class Example2 {
    public static void main(String[] args) {
        int weight = 8, height = 8, coiunt_weight = 1;
        for (int i=0; i<=height; i++){
            for (int j = 0;  j<coiunt_weight; j++) {
                System.out.print("+");

            }
            if (coiunt_weight<=weight){
                coiunt_weight++;
            }
            System.out.print("\n");
        }
    }
}
