import org.apache.hadoop.io.*;
import org.apache.hadoop.mapreduce.*;
import org.apache.log4j.Logger;

import java.io.*;
import java.lang.*;
// data: sales.txt
public class Lab3Mapper extends Mapper<LongWritable, Text, date_time, time_sale> {
    private static final Logger THE_LOGGER = Logger.getLogger(Lab3Driver.class);
    public void map(LongWritable key, Text value, Context context) throws IOException, InterruptedException {
        Logger.getLogger(Lab3Driver.class);
        String[] things = value.toString().split(", ");
        Text date = new Text(things[1]);
        Text time = new Text(things[2]);
        date_time d_t = new date_time(date, time);
        time_sale t_s = new time_sale(new Text(things[2]), new LongWritable(Long.parseLong(things[0])));
        context.write(d_t, t_s);
    }
}