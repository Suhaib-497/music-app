import java.util.ArrayList;
import java.util.LinkedList;

public class album {
    private String name;
    private String artist;
    private ArrayList<song> songs;
    public album(String name,String artist) {
        this.name = name;
        this.artist=artist;
        this.songs = new ArrayList<song>();
    }

    public song findsong(String title){
        for(song checksong: songs){
            if (checksong.gettitle().equals(title))
                return checksong;

        }
        return null;
    }
    public boolean addsong(String title, double duration){
       if (findsong(title)==null){
           songs.add(new song(title,duration));
           return true;
       }
        else {
            System.out.println("song with this title "+title+"already excit");
           return false;
       }


    }
    public boolean addToplaylist(int tracknumber, LinkedList<song> playlist){
       int index=tracknumber-1;
       if(index>0 && index<=this.songs.size()) {
           playlist.add(this.songs.get(index));
           return true;
       }
       System.out.println("this album does not have song with this tracknumber"+tracknumber);
       return false;
    }
    public boolean addToplaylist(String title,LinkedList<song> playlist){
        for(song check:this.songs){
            if (check.gettitle().equals(title)){
                playlist.add(check);
                return true;
            }
        }
        System.out.println("there is no such song in the album album "+title);

        return false;
    }

}
