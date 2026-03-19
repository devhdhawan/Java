package Collections;
import java.util.*;

// ArrayList: 
// 1. index based search
// 2. Worst for delete element from ArrayList

public class ArrayListEx {
    public static void main(String[] args){
        List<String> dataSources = new ArrayList<>();

        dataSources.add("Oracle");
        dataSources.add("Kafka");
        dataSources.add("S3");

        System.out.println("FirstSource:"+dataSources.get(0));

        for(String source:dataSources){
            System.out.println("Processing:"+source);
        }
    }
}
