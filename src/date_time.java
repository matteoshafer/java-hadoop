import org.apache.hadoop.io.*;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;

public class date_time implements Writable, WritableComparable<date_time> {
    private Text date;
    private Text time;
    public date_time()  {};
    public date_time(Text date, Text time) {
        this.date = date;
        this.time = time;

    }
    public void readFields(DataInput in) throws IOException {
        this.date.readFields(in);
        this.time.readFields(in);
    }
    public void write(DataOutput out) throws IOException {
        this.date.write(out);
        this.time.write(out);
    }
    public int compareTo(date_time other) {
        if(this.date.compareTo(other.date) == 0) {
            return this.time.compareTo(other.time);
        }
        return this.date.compareTo(other.date);
    }

    public Text getDate() {
        return date;
    }

    public static void main(String[] args) {
        System.out.println("2022/10/09".compareTo("2022/10/10"));
    }
}

