
@FunctionalInterface
interface PlayerPrinter{
    void PrintDetails(int jercynum,String playername,String teamname);
};

public class SportsAcademy{
    public static void main(String[] args) {
        PlayerPrinter Printer = (int jercynum,String playername,String teamname) ->{
         System.out.println("----Player Details----");
         System.out.println("Player Jercy Number : " + jercynum);
         System.out.println("Player Name : " + playername);
         System.out.println("Player Team Name : " + teamname);
        };  
        Printer.PrintDetails(18,"Virat Kholi","India");
    }
}