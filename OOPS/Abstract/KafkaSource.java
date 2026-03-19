package OOPS.Abstract;
import OOPS.Inhertance.Source;

public class KafkaSource extends Source implements Ingestible {
    
    public KafkaSource(String source){
        super(source);
        
    }

    @Override
    public void ingest(){
        System.out.println("Consume data from topic....");
    }
}
