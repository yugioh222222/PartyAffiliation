public class PartyAffiliationLab5 {
}
public static void main(String[] args)
{
    String party ;
    Scanner in = new Scanner(System.in);
    System.out.print("\nPlease enter your political party.[D R I] ");
    party = in.nextLine();
    party = party.toUpperCase();
    if (party.equals("D"))
        System.out.println("You are a Democratic Donkey");
    else if (party.equals("R")) {
        System.out.println("You are a Republican Elephant");
    }
    else if (party.equals("I")){
        System.out.println("You are a Independent");
    }
    else{
        System.out.println("Party unrecognized");
    }



}


