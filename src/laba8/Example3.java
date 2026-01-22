package laba8;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Example3 {
    public static void main(String[] args) {
        String text = "Унылая пора! Очей очарованье!\n" +
                "Приятна мне твоя прощальная краса\n" +
                "—Люблю я пышное природы увяданье,\n" +
                "В багрец и в золото одетые леса,\n" +
                "В их сенях ветра шум и свежее дыханье,\n" +
                "И мглой волнистою покрыты небеса,\n" +
                "И редкий солнца луч, и первые морозы,\n" +
                "И отдаленные седой зимы угрозы.";
        char [] vowels = {'б', 'в', 'г', 'д', 'ж', 'з', 'й', 'к', 'л', 'м', 'н', 'п',
                'р', 'с', 'т', 'ф', 'х', 'ц', 'ч', 'ш', 'щ',
                'Б', 'В', 'Г', 'Д', 'Ж', 'З', 'Й', 'К', 'Л', 'М', 'Н', 'П',
                'Р', 'С', 'Т', 'Ф', 'Х', 'Ц', 'Ч', 'Ш', 'Щ'};
        try {
            File f1 = new File("E:\\FileOutTextEx3.txt");
            File f2 = new File("E:\\FileInTextInEx3.txt");
            if (!f1.exists()){
                f1.createNewFile();
            }
            if (!f2.exists()){
                f2.createNewFile();
            }
            PrintWriter pw1 = new PrintWriter(f1);
            pw1.println(text);
            pw1.flush();
            pw1.close();
            BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(f1.getAbsolutePath())));
            PrintWriter pw2 = new PrintWriter(f2);
            String line;
            int countLine =0;
            while ((line = br.readLine()) != null){
                countLine++;
                List<String> listWords = new ArrayList<>();
                String[] parts = line.split("\\s+");
                for (int i = 0; i < parts.length; i++) {
                    for (int j=0; j<vowels.length; j++){
                        char firstChar = parts[i].charAt(0);
                        if (firstChar == vowels[j]){
                            listWords.add(parts[i]);
                        }
                    }
                }
                if (!listWords.isEmpty()){
                    pw2.print("Строка №"+countLine+": ");
                    for (int i = 0; i < listWords.size(); i++) {
                        pw2.print(listWords.get(i)+", ");
                    }
                    pw2.println("(слов: "+(listWords.size())+")");
                }
            }
            br.close();
            pw2.flush();
            pw2.close();
            BufferedReader br2 = new BufferedReader(new InputStreamReader(new FileInputStream(f2.getAbsolutePath())));
            while ((line = br2.readLine()) !=null){
                System.out.println(line);
            }
        } catch (Exception e){
            System.out.println("Ошибка" +e);
        }
    }
}
