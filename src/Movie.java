public class Movie {
    String title;
    String genre;
    int rating;
    void playit(){
        System.out.println("playing the movie " + title + " which is " + genre + " and a rating of "+ rating);
    }
}
class MovieTestDrive{
    public static void main(String[] args) {
        Movie one = new Movie();
        one.title = "gone with the stock";
        one.genre = "Tragic";
        one.rating = -2;
        Movie two = new Movie();
        two.title = "lost in cubicle space";
        two.genre = "Comdey";
        two.rating = 5;
        Movie three = new Movie();
        three.title = "Byte Club";
        three.genre = "tragic but utlimately uplifting";
        three.rating = 127;
        one.playit();
        two.playit();
        three.playit();
    }
}