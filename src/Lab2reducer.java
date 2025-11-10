import org.apache.hadoop.io.DoubleWritable;
import org.apache.hadoop.io.LongWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.*;

import java.io.IOException;

public class Lab2reducer extends Reducer<Text, DoubleWritable, Text, DoubleWritable> {
    @Override
    public void reduce(Text key, Iterable<DoubleWritable> vals, Context context) throws IOException, InterruptedException {
        double sum = 0;
        for(DoubleWritable val: vals) {
            sum += val.get();
        }
        context.write(new Text(key), new DoubleWritable(sum));
    }
}