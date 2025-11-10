import java.io.*;
import java.util.*;
public class Lab2withouthadoop {
    public static void main(String[] args) throws FileNotFoundException {
        File file = new File("sales.txt");
        Scanner scanner = new Scanner(file);
        TreeMap<String, Integer> hashTable = new TreeMap<String, Integer>();
        while(scanner.hasNext()) {
            String[] vals = scanner.nextLine().trim().split(",");
            String date = vals[1];
            if(hashTable.get(date) == null) {
                hashTable.put(date, 1);
            }else{
                hashTable.put(date, hashTable.get(date)+1);
            }
        }
        System.out.println(hashTable.toString());
    }
}
