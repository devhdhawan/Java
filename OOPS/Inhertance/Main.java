package OOPS.Inhertance;

// The super keyword: This is how a child class talks to its parent. 
// In the example above, super(name) passes the name up to the Source class so you don't have to 
// re-assign it.
public class Main {
    public static void main(String[] args){
        RdbmsSource rdbmsSource = new RdbmsSource("Oracle", "jdbc:oracle:thin:@//localhost:1521/xe");
        Source source  = new Source("General Source");

        rdbmsSource.connect();
        source.connect();

    }
}
