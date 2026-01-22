package laba8;

import java.io.*;

public class Example2 {
    public static void main(String[] args){
        String [] str = {"Первая строка", "Вторая строка", "-45.56", "94.43", "-193.3", "958.003", "-0.09"};
        try {
            File f1 = new File("E:\\FileOutEx2.txt");
            File f2 = new File("E:\\FileInEx2.txt");
            if (!f1.exists()){
                f1.createNewFile();
            }
            if (!f2.exists()){
                f2.createNewFile();
            }
            PrintWriter pw1 = new PrintWriter(f1.getAbsolutePath());
            BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(f1.getAbsolutePath())));
            BufferedReader br2 = new BufferedReader(new InputStreamReader(new FileInputStream(f1.getAbsolutePath())));
           for (int i=0; i< str.length;i++){
                pw1.println(str[i]);
           }
           pw1.flush();
           pw1.close();
           System.out.println("Содержимое файла№1:");
           String line;
           while ((line = br.readLine()) !=null){
               System.out.println(line);
           }
           PrintWriter pw2 = new PrintWriter(f2);
           int countLine =0;
           while ((line = br2.readLine()) !=null){
               countLine++;
               if (countLine == 2){
                   pw2.println(line);
               }
              if (countLine>2){
                   double num = Double.parseDouble(line);
                   if (num >0){
                        pw2.println(num);
                   }
              }
           }
           pw2.flush();
           pw2.close();
           BufferedReader br3 = new BufferedReader(new InputStreamReader(new FileInputStream(f2.getAbsolutePath())));
           System.out.println("Содержимое файла№2:");
           while ((line = br3.readLine()) !=null){
               System.out.println(line);
           }
        } catch (Exception e) {
            System.out.println("Ошибка !" + e);
        }
    }
}
