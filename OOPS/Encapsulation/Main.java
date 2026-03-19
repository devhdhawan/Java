package OOPS.Encapsulation;

public class Main {

    public static void main(String[] args){
        IngestionJob ingestionJob = new IngestionJob("Ingestion", 1);

       System.out.println(
            ingestionJob.getJobName() + " " + ingestionJob.getPriority()
        );

        ingestionJob.setPriority(2);
        ingestionJob.setPriority(-5);

        System.out.println(
            ingestionJob.getJobName() + " " + ingestionJob.getPriority()
        );
    }
    
}
