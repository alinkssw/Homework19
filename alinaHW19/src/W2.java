import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class W2 {

    public static void main(String[] args) throws IOException {
        Map<String, Integer> frequencyMap = new HashMap<>();

        FileReader reader = new FileReader("other\\r.txt");
        BufferedReader br = new BufferedReader(reader);


        while (br.ready()) {
            String line = br.readLine();
            if (frequencyMap.containsKey(line)){
                frequencyMap.put(line,frequencyMap.get(line)+1);
            }
            else {
                frequencyMap.put(line, 1);
            }
        }

        br.close();
        for (Map.Entry item : frequencyMap.entrySet()){
            System.out.printf("%s: %d\n", item.getKey(),item.getValue());
        }
        // читайте файл построчно и сразу обновляйте frequencyMap.

        // выведите результат в формате "<буква>: <количество>".

    }
}