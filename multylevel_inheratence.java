class Person{
    String name;
    String DOB;

    Person(String name,String DOB){
        this.name = name;
        this.DOB = DOB;
    }
}

class Faculty extends Person{
    int employID;
    String Subject;

    Faculty(String name,String DOB,int employID,String Subject){
        super(name,DOB);
        this.employID = employID;
        this.Subject = Subject;
    }
}

class Profecer extends Faculty{
    String ResearchArea;
    Profecer(String name,String DOB,int employID,String Subject,String ResearchArea){
      super(name,DOB,employID,Subject);  
      this.ResearchArea = ResearchArea; 
    }

    void display(){
        System.out.println("Name : "+ name);
        System.out.println("Date Of Birth : " + DOB);
        System.out.println("employID : " + employID);
        System.out.println("Subject : " + Subject);
        System.out.println("Research Area : " + ResearchArea);
    }
}


public class multylevel_inheratence {
    public static void main(String[] args) {
        Profecer p = new Profecer("Bharat Shishodia", "05/11/2006", 001, "AI", "Machine learning");
        p.display();
    }
}
