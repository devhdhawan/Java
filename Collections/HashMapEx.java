package Collections;
import java.util.*;

public class HashMapEx {
    public static void main(String[] args){
        Map<String,String> dbConnections  = new HashMap<>();

        dbConnections.put("Oracle","jdbc:oracle:thin:@prod_host:1521");
        dbConnections.put("MySQL","jdbc:mysql://localhost:3306/dev");
        dbConnections.put("PostGre","jdbc:postgresql://db_server:5432");

        String oracleJDBCUrl = dbConnections.get("Oracle");
        System.out.println("Oracle Connection URL:"+oracleJDBCUrl);

        if(dbConnections.containsKey("Kafka")){
            System.out.println("Kafka Source is present");
        }else{
            System.out.println("Kafka source is not present");
        }

        for (Map.Entry<String,String> entry:dbConnections.entrySet()){
            System.out.println(entry.getKey()+" "+entry.getValue());
        }
    }
}
