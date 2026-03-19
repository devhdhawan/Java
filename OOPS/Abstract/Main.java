package OOPS.Abstract;

public class Main {
    public static void main(String [] args){
        KafkaSource kafkaSource = new KafkaSource("Kafka");
        OracleSource oracleSource = new OracleSource("Oracle");

        kafkaSource.ingest();
        oracleSource.ingest();
    }
}
