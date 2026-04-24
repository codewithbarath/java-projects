class OLA{
    String pickup;
    String drop;
    int kilometer;
    OLA(String pickup,String drop,int kilometer){
        this.pickup=pickup;
        this.drop=drop;
        this.kilometer=kilometer;
    }
    void display(){
        System.out.println("the pick up spote is " +pickup);
        System.out.println("the dropping area is "+drop);
        System.out.println("the kilometers are "+kilometer);
    }

    
}

class auto extends OLA{
    
    int x=20;
    auto(String pickup,String drop,int kilometer){
       super(pickup,drop,kilometer);
       System.out.println("yiu selected auto");
    }
    void autoprice(){
        System.out.println("the total amout is "+kilometer*x);
    }
}
class bike extends OLA{

    int x=30;
    bike(String pickup,String drop,int kilometer){
       super(pickup,drop,kilometer);
       System.out.println("you have selected bike");
       System.out.println("the total ampount is "+kilometer*x);
    }
}

public class Inherit {
    public static void main(String[] args) {
        auto one=new auto("arumbakkam", "vadapalani", 2);
        one.display();
        one.autoprice();

        bike b1=new bike("chennai", "chengalpat", 15);
        b1.display();
        
     
    }
}
