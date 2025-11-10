import org.apache.hadoop.conf.Configured;
import org.apache.hadoop.fs.Path;
import org.apache.hadoop.io.LongWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Job;
import org.apache.hadoop.mapreduce.lib.input.FileInputFormat;
import org.apache.hadoop.mapreduce.lib.output.FileOutputFormat;
import org.apache.hadoop.util.Tool;
import org.apache.hadoop.util.ToolRunner;
import org.apache.log4j.*;

public class Lab3Driver extends Configured
        implements Tool {
    private static final Logger THE_LOGGER =
            Logger.getLogger(Lab3Driver.class);

    //@Override
    public int run(String[] args) throws Exception {
        Job job = Job.getInstance();
        job.setJarByClass(Lab3Driver.class);
        job.setJobName("Lab 3 Driver");
        job.setOutputKeyClass(LongWritable.class);
        job.setOutputValueClass(Text.class);
        job.setMapOutputKeyClass(date_time.class);
        job.setMapOutputValueClass(time_sale.class);
        job.setMapperClass(Lab3Mapper.class);
        job.setReducerClass(Lab3Reducer.class);
        job.setPartitionerClass(Lab3Partitioner.class);
        job.setSortComparatorClass(Lab3Sorter.class);
        FileInputFormat.setInputPaths(job, new Path(args[0]));
        FileOutputFormat.setOutputPath(job, new Path(args[1]));
        boolean status = job.waitForCompletion(true);
        THE_LOGGER.info("run(): status=" + status);
        return status ? 0 : 1;

    }
    public static void main(String[] args) throws Exception {
        if (args.length != 2) {
            throw new IllegalArgumentException
                    ("usage: <input> <output>");
        }

        THE_LOGGER.info("inputDir = " + args[0]);
        THE_LOGGER.info("outputDir = " + args[1]);
        int returnStatus = ToolRunner.
                run(new Lab3Driver(), args);
        THE_LOGGER.info("returnStatus=" + returnStatus);
        System.exit(returnStatus);
    }
}