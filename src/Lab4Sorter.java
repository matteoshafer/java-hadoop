import org.apache.hadoop.io.*;
import org.apache.hadoop.mapreduce.*;
import java.io.*;
import java.lang.*;

public class Lab4Sorter extends WritableComparator {
    protected Lab4Sorter() {
        super(Lab4Triple.class, true);
    }

    @Override
    public int compare(WritableComparable wc1, WritableComparable wc2) {
        Lab4Triple pair1 = (Lab4Triple) wc1;
        Lab4Triple pair2 = (Lab4Triple) wc2;
        return pair1.getThird().compareTo(pair2.getThird());
    }
}