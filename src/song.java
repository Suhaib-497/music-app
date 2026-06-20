public class song {
    private String title;
    private double duration;



    public song(String title, double duration) {
        this.title = title;
        this.duration=duration;
    }
public song(){

}
    public double getDuration() {
        return duration;
    }
    public String gettitle() {
        return title;
    }
    public String toString() {
        return "Song{" +
                "title='" + title + '\'' +
                ", duration=" + duration +
                '}';

}
   }

