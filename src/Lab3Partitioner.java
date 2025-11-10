import org.apache.hadoop.mapreduce.*;

import java.lang.*;

public class Lab3Partitioner extends Partitioner<date_time, time_sale> {
    @Override
    public int getPartition(date_time d_t, time_sale t_s, int nPartitions) {
        return Math.abs(d_t.getDate().hashCode() % nPartitions);
    }
}
