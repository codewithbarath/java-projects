class Webseries{
    private String name;
    private int episodes;
    private double rating;
    private boolean acertified;
    Webseries(String name , int episodes , double rating ,boolean acertified){
        this.name=name;
        this.episodes=episodes;
        this.rating=rating;
        this.acertified=acertified;
    }
    public String getName(){
        return name;
    }
    public int getEpisodes(){
        return episodes;
    }
    public void SetName(String name,int episodes){
        this.name=name;
        this.episodes=episodes;
    }
    
    
}
public class Main {
    public static void main(String[] args) {
        Webseries s1=new Webseries("stranger things", 21, 5, true);
        System.out.println(s1.getName());
        System.out.println(s1.getEpisodes());
        s1.SetName("dark",19);
        System.out.println(s1.getName());
        System.out.println(s1.getEpisodes());

        
    }
}
