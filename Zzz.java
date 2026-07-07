import java.util.Arrays;
class DataSet{
    private double [] data;
    private int dataSize;
    private double sum;
    public DataSet() {
        data = new double[100];
        dataSize = 0;
        sum = 0;

    }
    public void add(double value) {
        if (dataSize == data.length) {
            System.out.println("Data set is full. Cannot add more values.");
            return;

        }
        data[dataSize] = value;
        dataSize++;
        sum += value;

    }
    public double getAverage() {
        return(dataSize == 0 ? 0 : sum / dataSize);

    }
    public double getStandardDeviation() {
        if (dataSize == 0) {
            return 0;
        }
        double mean = getAverage();
        double sumOfSquares = 0;
        for (int i = 0; i < dataSize; i++) {
            sumOfSquares += Math.pow(data[i] - mean, 2);
        }
        return Math.sqrt(sumOfSquares / dataSize);
    }
    public static double calculateAverage(DataSet[] dataSets) {
        double totalSum = 0;
        int totalCount = 0;
        for (DataSet ds : dataSets) {
            totalSum += ds.sum;
            totalCount += ds.dataSize;
        }
        return (totalCount == 0 ? 0 : totalSum / totalCount);
    }
    @Override
    public String toString() {
        return "DataSet{" +
                "data=" + Arrays.toString(Arrays.copyOf(data, dataSize)) +
                ", dataSize=" + dataSize +
                ", sum=" + sum +
                '}';
    }
}
public class Zzz {
    public static void main(String[] args) {
        DataSet dataSet1 = new DataSet();
        dataSet1.add(10);
        dataSet1.add(20);
        dataSet1.add(30);

        DataSet dataSet2 = new DataSet();
        dataSet2.add(40);
        dataSet2.add(50);

        DataSet[] dataSets = {dataSet1, dataSet2};

        System.out.println("Average of all datasets: " + DataSet.calculateAverage(dataSets));
        System.out.println("Standard Deviation of dataset 1: " + dataSet1.getStandardDeviation());
        System.out.println("Standard Deviation of dataset 2: " + dataSet2.getStandardDeviation());
    }
}