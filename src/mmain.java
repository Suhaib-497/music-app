import java.util.ArrayList;
import java.util.LinkedList;

class ssong{
    private String name;


    private double duration;
    ssong(String name,double duration){
        this.name=name;
        this.duration=duration;
    }
    public String getName() {
        return name;
    }

}

class aalbum{
    private String name;
    private String artist;
    ArrayList<ssong> songs;

    aalbum(String name,String artist){
        this.name=name;
        this.artist=artist;
        songs=new ArrayList<>();
    }
    public ssong findsong(String title){
        for (ssong check:songs){
            if (check.getName().equals(title))
                return check;
        }
        return null;
    }
    public boolean adddsong(String title, double duration){
        if (findsong(title)==null){
            songs.add(new ssong(title,duration));
            return true;

        }else {
            System.out.println("this song is allready have");
        }
        return false;
    }
    public boolean addtoplaylist(String title,LinkedList<ssong> playlist){
        if (findsong(title)!=null){
            playlist.add(findsong(title));
            return true;
        }
        System.out.println("there is no such song in the album album "+title);
        return false;
    }
    
}

public class mmain{
    private static ArrayList<aalbum> aalbums=new ArrayList<>();
    public static void main(String args[]){
        var alb=new aalbum("50cent","eminem");
        alb.adddsong("ffff",5.54);
        alb.adddsong("aaaa",3.76);
        alb.adddsong("qqqq",4.98);
        alb.adddsong("zzz",2.98);
        aalbums.add(alb);

        var alb1=new aalbum("50cent","eminem");
        alb.adddsong("ssss",5.54);
        alb.adddsong("eee",3.76);
        alb.adddsong("lll",4.98);
        alb.adddsong("mmm",2.98);
        aalbums.add(alb1);
        LinkedList<ssong> playlist=new LinkedList<>();
        aalbums.get(0).addtoplaylist("ffff",playlist);
        aalbums.get(0).addtoplaylist("aaaa",playlist);
        playlist(playlist);

    }
}