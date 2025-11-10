import org.apache.hadoop.io.*;

import java.lang.*;
public class Lab3GroupingComparator extends WritableComparator {
    public Lab3GroupingComparator() {
        super(date_time.class, true);
    }
    @Override
    public int compare(WritableComparable w1, WritableComparable w2) {
        date_time pair1 = (date_time) w1;
        date_time pair2 = (date_time) w2;

        return pair1.getDate().compareTo(pair2.getDate());
    }
}
