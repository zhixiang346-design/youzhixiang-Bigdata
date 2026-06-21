import org.apache.hadoop.io.NullWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Mapper;

import java.io.IOException;

public class DedupMapper extends Mapper<Object, Text, Text, NullWritable> {

    private Text record = new Text();

    @Override
    protected void map(Object key, Text value, Context context)
            throws IOException, InterruptedException {
        // 将每一行内容作为 Key，Value 置空
        record.set(value.toString());
        context.write(record, NullWritable.get());
    }
}