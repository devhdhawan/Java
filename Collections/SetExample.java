package Collections;
import java.util.*;
public class SetExample {
    public static void main(String[] args){
        Set<String> tables = new HashSet<>();

        tables.add("Customer");
        tables.add("Orders");
        tables.add("Sales");
        tables.add("Orders"); //Duplicate

        System.out.println("Table Size:"+tables.size());

        for (String table:tables){
            System.out.println(table);
        }
    }
}
