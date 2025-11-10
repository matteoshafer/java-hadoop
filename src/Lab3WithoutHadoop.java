import java.util.*;
import java.io.*;
import org.apache.hadoop.io.*;

public class Lab3WithoutHadoop {
    public static void main(String[] args) throws FileNotFoundException {
        File file = new File("sales.txt");
        Scanner scanner = new Scanner(file);
        TreeMap<String, ArrayList<time_sale>> hashTable = new TreeMap<String, ArrayList<time_sale>>();
        while(scanner.hasNext()) {
            String[] line = scanner.nextLine().split(", ");
            String date = line[1];
            String time = line[2];
            String sale = line[0];
            if(hashTable.get(date) == null) {
                hashTable.put(date, new ArrayList<time_sale>());
            }else{
                time_sale tsp = new time_sale(new Text(time), new LongWritable(Long.parseLong(sale)));
                hashTable.get(date).add(tsp);
            }
        }
        System.out.println(hashTable.toString());
    }
}
