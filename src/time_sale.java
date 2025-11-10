import org.apache.hadoop.io.*;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;

public class time_sale implements Writable, WritableComparable<time_sale> {
    private Text time = new Text();
    private LongWritable saleID = new LongWritable();
    public time_sale()  {};
    public time_sale(Text time, LongWritable saleID) {
        this.time = time;
        this.saleID = saleID;
        this.time.set(time);
        this.saleID.set(saleID.get());
    }
    public void readFields(DataInput in) throws IOException {
        this.saleID.readFields(in);
        this.saleID.readFields(in);
    }
    public void write(DataOutput out) throws IOException {
        this.saleID.write(out);
        this.saleID.write(out);
    }
    public int compareTo(time_sale other) {
        return this.saleID.compareTo(other.saleID);
    }

    public String toString() {
        return time + " " + saleID;
    }

    public static void main(String[] args) {
        System.out.println("2022/10/09".compareTo("2022/10/10"));
    }
}

