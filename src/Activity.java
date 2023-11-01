public class Activity {

    private String activity;
    private double duration;
    private String date;
    private  double averageHeartRate;

    private int distance;




    public Activity(String activity, double duration, String date, double averageHeartRate , int distance) {
        this.activity = activity;
        this.duration = duration;
        this.date = date;
        this.averageHeartRate = averageHeartRate;
        this.distance = distance;
    }



    public Activity(){
        activity="";
        duration = 0;
        date="";
        averageHeartRate=0;
        distance=0;
    }

    public String getActivity() {
        return activity;
    }

    public double getDuration() {
        return duration;
    }

    public String getDate() {
        return date;
    }

    public double getAverageHeartRate() {
        return averageHeartRate;
    }

    public void setActivity(String activity) {
        this.activity = activity;
    }

    public void setDuration(double duration) {
        this.duration = duration;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public void setAverageHeartRate(double averageHeartRate) {
        this.averageHeartRate = averageHeartRate;
    }
    public int getDistance() {
        return distance;
    }

    public void setDistance(int distance) {
        this.distance = distance;
    }

    @Override
    public String toString() {
        return "Activity{" +
                "activity='" + activity + '\'' +
                ", duration=" + duration +
                ", date='" + date + '\'' +
                ", averageHeartRate=" + averageHeartRate + ", distance" +
                '}';
    }

    public double energyExpended( double averageKmph  ){

averageKmph = distance/ (duration/60);

return averageKmph;
    }
    public double caloriesBurned( double energyExpenditure){

        energyExpenditure = energyExpenditure;
        return energyExpenditure;


    }
}
