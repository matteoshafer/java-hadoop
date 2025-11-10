import org.apache.hadoop.io.*;
import org.apache.hadoop.mapreduce.*;
// import sun.misc.REException;

import java.io.*;
import java.lang.*;
import java.util.TreeSet;

// data: product.txt
public class Lab4Mapper extends Mapper<LongWritable, Text, LongWritable, Text>{
    private int n;
    public static final int N = 10;
    private TreeSet<Record> top = new TreeSet<Record>();
    public void map(LongWritable key, Text value, Context context) {
        String[] things = value.toString().split(", ");
        long productID = Long.parseLong(things[0]);
        String product = things[1];
        double price = Double.parseDouble(things[2]);
        Record lab4record = new Record(productID, product, price);
        top.add(lab4record);
        if(top.size() > N) {
            top.remove(top.last());
        }
    }
    @Override
    public void setup(Context context) throws IOException, InterruptedException {
        this.n = context.getConfiguration().getInt("N", N);
    }
    @Override
    public void cleanup(Context context) throws IOException, InterruptedException {
        for(Record t: top) {
            context.write(new LongWritable(0), new Text(t.toString()));
        }
    }
}
