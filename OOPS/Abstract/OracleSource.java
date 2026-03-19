package OOPS.Abstract;

import OOPS.Inhertance.Source;

public class OracleSource extends Source implements Ingestible {
    public OracleSource(String source){
        super(source);
    
    }

    @Override
    public void ingest(){
        System.out.println("Connsume data from oracle database");
    }

}
