;
import org.apache.hadoop.io.*;
import org.apache.hadoop.mapreduce.*;
import java.io.*;
import java.lang.*;
import java.util.TreeSet;

public class Record implements Comparable<Record>{
    private long id;
    private String product;
    private double price;

    public Record(long id, String product, double price){
        this.id = id;
        this.product = product;
        this.price = price;
    }

    public long getId() {
        return id;
    }

    public String getProduct() {
        return product;
    }

    public double getPrice() {
        return price;
    }

    public int compareTo(Record other) {
        if(this.price == other.price) {
            if(this.product.equals(other.product)) {
                if(this.id > other.id) {
                    return 1;
                }
                return -1;
            }
            return this.product.compareTo(other.product);
        }
        if(this.price > other.price) {
            return -1;
        }
        return 1;
    }

    @Override
    public String toString() {
        return id + ", " +
                product +
                ", " +
                price;
    }
}
