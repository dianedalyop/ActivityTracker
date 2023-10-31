public class Activity {

    private String activity;
    private double duration;
    private String date;
    private  double averageHeartRate;

    public Activity(String activity, double duration, String date, double averageHeartRate) {
        this.activity = activity;
        this.duration = duration;
        this.date = date;
        this.averageHeartRate = averageHeartRate;
    }

    public Activity(){
        activity="";
        duration = 0;
        date="";
        averageHeartRate=0;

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

    @Override
    public String toString() {
        return "Activity{" +
                "activity='" + activity + '\'' +
                ", duration=" + duration +
                ", date='" + date + '\'' +
                ", averageHeartRate=" + averageHeartRate +
                '}';
    }
}
