import org.apache.hadoop.io.*;
import org.apache.hadoop.mapreduce.*;

import java.io.*;
import java.lang.*;

public class Lab3Reducer extends Reducer<date_time, time_sale, Text, Text> {
    @Override
    public void reduce(date_time key, Iterable<time_sale> values, Context context) throws IOException, InterruptedException {
        String str = "";
        for(time_sale t_s: values) {
            str += t_s.toString() + " ";
        }
        context.write(key.getDate(), new Text(str));
    }
}
