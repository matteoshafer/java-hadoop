import org.apache.hadoop.io.*;
import org.apache.hadoop.mapreduce.*;
import java.io.*;
import java.lang.*;
import java.util.TreeSet;

public class Lab4Triple implements Writable, WritableComparable<Lab4Triple> {
    private LongWritable first = new LongWritable();
    private Text second = new Text();
    private DoubleWritable third = new DoubleWritable();
    public Lab4Triple() {};

    public Lab4Triple(LongWritable first, Text second, DoubleWritable third) {
        this.first = first;
        this.second = second;
        this.third = third;
    }

    public LongWritable getFirst() {
        return first;
    }

    public Text getSecond() {
        return second;
    }

    public DoubleWritable getThird() {
        return third;
    }

    public void write(DataOutput out) throws IOException {
        this.first.write(out);
        this.second.write(out);
        this.third.write(out);
    }
    public void readFields(DataInput in) throws IOException {
        this.first.readFields(in);
        this.second.readFields(in);
        this.third.readFields(in);
    }
    public int compareTo(Lab4Triple other) {
        if(this.getThird().equals(other.getThird())) {
            if(this.getSecond().equals(other.getSecond())) {
                return this.first.compareTo(other.getFirst());
            }
            return this.getSecond().compareTo(other.getSecond());
        }
        return this.third.compareTo(other.getThird());
    }

    @Override
    public String toString() {
        return first + ", " +
                second +
                ", " +
                third;
    }
}
