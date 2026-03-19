package OOPS.Encapsulation;

class IngestionJob {
    String jobName;
    Integer priority;

    public IngestionJob(String jobName,Integer priority){
        this.jobName = jobName;
        this.priority = priority;
    }

    public String getJobName(){
        return this.jobName;
    }

    public Integer getPriority(){
        return this.priority;
    }

    public void setPriority(Integer newPriority){
        if (newPriority>0){
            this.priority = newPriority;
            System.out.println("New Priority Is Set");
        }else{
            System.out.println("Error: Invalid Priority");
        }
    }

}