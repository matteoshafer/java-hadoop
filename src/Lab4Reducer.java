import org.apache.hadoop.io.*;
import org.apache.hadoop.mapreduce.*;
import java.io.*;
import java.lang.*;
import java.util.Collections;
import java.util.SortedSet;
import java.util.TreeSet;

public class Lab4Reducer extends Reducer<LongWritable, Text, NullWritable, Text> {
    private static final int N = Lab4Mapper.N;
    private SortedSet<Lab4Triple> top = new TreeSet<Lab4Triple>();
    private int n;
    public void reduce(LongWritable key, Iterable<Text> values, Context context) throws IOException, InterruptedException {
        for(Text t: values) {
            String[] items = t.toString().split(", ");
            Lab4Triple l4t = new Lab4Triple(new LongWritable(Long.parseLong(items[0])), new Text(items[1]), new DoubleWritable(Double.parseDouble(items[2])));
            top.add(l4t);
            if(top.size() > N) {
                top.remove(top.last());
            }
        }
        SortedSet<Lab4Triple> topDescending = new TreeSet<Lab4Triple>(Collections.reverseOrder());
        topDescending.addAll(top);
        for(Lab4Triple t: topDescending) {
            context.write(NullWritable.get(), new Text(t.toString()));
        }
    }
    @Override
    public void setup(Context context) throws IOException, InterruptedException {
        this.n = context.getConfiguration().getInt("N", N);
    }
}
