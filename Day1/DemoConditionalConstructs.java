package Day1;

public class DemoConditionalConstructs {
    public static void main(String[] args) {
        int age; //create a age intiger variable
        age=17;
        char nationality='I';
        if(age>19 && nationality=='I'){
            System.out.println("Eligible for voting");
        }
        else{
            System.out.println("not Eligible");
        }
    }
}
