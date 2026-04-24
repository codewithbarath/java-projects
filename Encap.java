java s Student{
    private String name;
    private int age;
    private String college;
    
    Student(String name,int age,String college){
        this.name=name;

        this.age=age;
        this.college=college;
    }
    public String getName(){
        return name;
    }
    public void SetName(String name){
        this.name=name;
    }
}



class Encap{
    public static void main(String[] args) {
        Student s1=new Student("barath", 21, "MEC");
        System.out.println(s1.getName());
        s1.SetName("kumar");
        System.out.println(s1.getName());

    }
}