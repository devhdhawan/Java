package OOPS.Inhertance;

public class RdbmsSource extends Source {
    protected String connectionString;
    public RdbmsSource(String source,String connectionString){
        super(source);
        this.connectionString = connectionString;
    }

    public void connect(){
        System.out.println(
            "Connected to the Source:"+this.source + 
            " Connection String:"+ this.connectionString
        );
    }
    
}
