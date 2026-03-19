error id: file:///C:/Users/tanya/Desktop/Himanshu/Coding/Github/Java/OOPS/Abstract/KafkaSource.java:java/lang/System#
file:///C:/Users/tanya/Desktop/Himanshu/Coding/Github/Java/OOPS/Abstract/KafkaSource.java
empty definition using pc, found symbol in pc: java/lang/System#
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 201
uri: file:///C:/Users/tanya/Desktop/Himanshu/Coding/Github/Java/OOPS/Abstract/KafkaSource.java
text:
```scala
package OOPS.Abstract;
import OOPS.Inhertance.Source;

public class KafkaSource extends Source implements Ingestible {
    
    public KafkaSource(String source){
        super(source);
        @@System.out.println(source);
        
    }

    @Override
    public void ingest(){
        System.out.println("Consume data from topic....");
    }
}

```


#### Short summary: 

empty definition using pc, found symbol in pc: java/lang/System#