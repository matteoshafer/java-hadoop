import org.apache.hadoop.io.*;

import java.lang.*;

public class Lab3Sorter extends WritableComparator {
    protected Lab3Sorter() {
        super(date_time.class, true);
    }

    @Override
    public int compare(WritableComparable wc1, WritableComparable wc2) {
        date_time pair1 = (date_time) wc1;
        date_time pair2 = (date_time) wc2;
        return pair1.compareTo(pair2);
    }
}
