import java.util.Scanner;

class Ride{
    String pickup;
    String drop;
    int distance;
    String driver[]={"dhoni","virat","rahul","kl rahul","Mr 360","allwin","vishnu","nikkil","vishal","kishor"};
    int generateDrivername(){
        int index=(int) Math.random()*10;
        return index;
    }
    int index=generateDrivername();
    String drive=driver[index]; 


    Ride(String pickup,String drop,int distance){
        this.pickup=pickup;
        this.drop=drop;
        this.distance=distance;
    }

}

class Car extends Ride{
    int price=20;
    Car(String pickup,String drop,int distance){
        super(pickup,drop,distance);
    }
    void carDetails()
    {   
        System.out.println("your car details is");
        System.out.println("pickup" +pickup);
        System.out.println("drop "+drop);
        System.out.println("distance "+distance);
        System.out.println("the total amount is "+price*distance);
        System.out.println("the drivername is "+drive);
    }
}

class Bike extends Ride{
    int price=10;
    Bike(String pickup,String drop,int distance){
        super(pickup,drop,distance);
    }
    void bikeDetails()
    {   
        System.out.println("your bike ride details ");
        System.out.println("pickup" + pickup);
        System.out.println("drop "+ drop);
        System.out.println("distance "+ distance);
        System.out.println("the total amount is "+price*distance);
        System.out.println("the drivername is "+drive);
    }
}

class Auto extends Ride{
    int price=50;
    Auto(String pickup,String drop,int distance){
        super(pickup,drop,distance);
    }
    void autoDetails()
    {   
        System.out.println("your auto ride details ");
        System.out.println("pickup" +pickup);
        System.out.println("drop "+drop);
        System.out.println("distance "+distance);
        System.out.println("the total amount is "+price*distance);
        System.out.println("the drivername is "+drive);
    }
}

class Travel{
    static Scanner sc=new Scanner(System.in);
    public static void main(String[] args) {
        //Auto a1=new Auto("koyambedu","arumbakkam", 25);
        System.out.println("1.auto\n2.bike\n3.car");
        System.out.println("enter any one option");
        String pickup;
        String drop;
        int distance;
        Ride r=null;
        int option=sc.nextInt();
        switch(option)
        {
            case 1: System.out.println("enter your picking location");
                    pickup=sc.next();
                    System.out.println("enter your drop point");
                    drop=sc.next();
                    System.err.println("enter the distance");
                    distance=sc.nextInt();
                    r=new Car(pickup, drop, distance);
                    break;

            case 2: System.out.println("enter your picking location");
                    pickup=sc.next();
                    System.out.println("enter your drop point");
                    drop=sc.next();
                    System.err.println("enter the distance");
                    distance=sc.nextInt();
                    r=new Bike(pickup, drop, distance);
                    break;
            

            case 3: System.out.println("enter your picking location");
                    pickup=sc.next();
                    System.out.println("enter your drop point");
                    drop=sc.next();
                    System.err.println("enter the distance");
                    distance=sc.nextInt();
                    r=new Auto(pickup, drop, distance);
                    break;
            default :System.out.println("invalid option");
        
        }
        if(r instanceof Bike){
            Bike b=(Bike) r;
            b.bikeDetails();
        }
        if(r instanceof Car){
            Car c=(Car) r;
            c.carDetails();
        }
        if(r instanceof Auto){
            Auto a=(Auto) r;
            a.autoDetails();
        }
     }
} 