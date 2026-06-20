import java.util.*;

public class Main {
    private static ArrayList<album> albums=new ArrayList<>();
    public static void main(String[] args) {

        var album=new album("al","eminem");
        album.addsong("hihgh way",4.5);
        album.addsong("winn",3.5);
        album.addsong("low",5.0);
        albums.add(album);

         album=new album("ddk","tenation");
        album.addsong("long",3.3);
        album.addsong("lose",2.7);
        album.addsong("high",6.6);
        albums.add(album);

        LinkedList<song> playlis1=new LinkedList<>();
        albums.get(0).addToplaylist("hihgh way",playlis1);
        albums.get(0).addToplaylist("winn",playlis1);
//        albums.get(1).addToplaylist("low",playlis1);
        play(playlis1);

    }
    private static void play(LinkedList<song> playlist) {
        Scanner sc = new Scanner(System.in);
        boolean quite = false;
        boolean forward = true;
        ListIterator<song> lisiterator = playlist.listIterator();
        if (playlist.size() == 0) {
            System.out.println("this play list have no song");
        } else {
            lisiterator.next().toString();
            printMenu();
        }
        while (!quite) {
            int action = sc.nextInt();
            sc.nextLine();
            switch (action) {
                case 0:
                    System.out.println("Playlist complete");
                    quite = true;
                    break;
                case 1:
                    if (!forward) {
                        if (lisiterator.hasNext())
                            lisiterator.next();
                        forward = true;
                    }
                    if (lisiterator.hasNext()) {
                        System.out.println("Now playing " + lisiterator.next().toString());
                    } else {
                        System.out.println("no song availble, reached to the end of the list");
                        forward = false;
                    }
                    break;
                case 2:
                    if (forward) {
                        if (lisiterator.hasPrevious())
                            lisiterator.previous();
                        forward = false;
                    }
                    if (lisiterator.hasPrevious()) {
                        System.out.println("Now playing " + lisiterator.previous().toString());
                        forward = false;
                    } else {
                        System.out.println("no song availble, reached to the end of the list");
                        forward = false;
                    }
                    break;
                case 3:
                    if (forward) {
                        if (lisiterator.hasPrevious()) {
                            System.out.println("now we are in the" + lisiterator.previous().toString());
                            forward = false;
                        } else {
                            System.out.println("we are at the start of the list");
                        }

                    }else {
                        if (lisiterator.hasNext()){
                            System.out.println("now we are in the" + lisiterator.next().toString());
                            forward = true;
                        }else  System.out.println("we have reached to the end of list");
                    }break;
                case 4:
                    printList(playlist);
                    break;
                case 5:
                    printMenu();
                    break;
                case 6:
                    if (playlist.size()>0){
                        lisiterator.remove();
                        if (lisiterator.hasNext()){
                            System.out.println("now playing "+lisiterator.next().toString());
                        }else {
                            if (lisiterator.hasPrevious()){
                                System.out.println("now playing "+lisiterator.previous().toString());
                            }
                        }
                    }
            }
        }
    }
        private static void printMenu () {
            System.out.println("Available options\n press");
            System.out.println("0 - to quit\n" +
                    "1 - to play next song\n" +
                    "2 - to play previous song\n" +
                    "3 - to replay the current song\n" +
                    "4 - list of all songs \n" +
                    "5 - print all available options\n" +
                    "6 - delete current song");
        }

    private static void printList(LinkedList<song> playList){
        Iterator<song> iterator = playList.iterator();
        System.out.println("-----------------");

        while (iterator.hasNext()){
            System.out.println(iterator.next());
        }

        System.out.println("-----------------");
    }
    }

