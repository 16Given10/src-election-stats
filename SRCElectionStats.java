
 // Voting Project
 
import java.util.Scanner; //importing Scanner class for input

public class SRCElectionStats {
    public static void main(String[] args) {
        
        String[] partynames = new String[3]; //array to store 3 names of parties
        int[] partyVotes = new int[3]; //array to store 3 votes of each party

        //calling a method to collect party names and votes and store results in arrays partyNames and partyVotes
        namesOfParties(partynames, partyVotes);

        //calling a method that calculates votes and displays percentages of each party
        electionStats(partynames, partyVotes);
    }

    /* Method to collect names of parties
     * also the number of votes received in the past three years by each part
     * The below for loop collects both party names and votes
     */
    public static void namesOfParties(String[] partyNames, int[] partyVotes)
    {
        Scanner inputString = new Scanner(System.in); //opening input for String tokens
        Scanner inputInt = new Scanner(System.in); //opening input for String tokens
        for(int i=0; i<partyNames.length; i++)
        {
            System.out.print("Enter name of party "+ (i+1)+ " : "); //prompt for party 1/ party 2/ party 3
            partyNames[i] = inputString.nextLine().toUpperCase();
            
            System.out.print("Enter past votes for "+ partyNames[i] +" : "); //prompt for vote 1/ vote 2/ vote 3
            partyVotes[i] = inputInt.nextInt();
        }
        inputString.close(); //closing inputs for tokens
        inputInt.close();
    }

    /* Method for displaying votes in percentages 
     * This method first finds the sum of the votes then display percentage of each party 
     */
    public static void electionStats(String[] names, int[] votes)
    {
        double sum = 0;
        for(int b=0; b<votes.length; b++) //accumulating average of size votes
        {
            sum+= votes[b];
        }
        
        System.out.println("\nName of Party\tNo of past Votes\tVotes(%)");
        for(int c=0; c<votes.length; c++)
        {
            double voteInPercent = (votes[c]/sum)*100;
            //displaying name, votes and votes in % that are runded to two decimals
            System.out.println((c+1)+ ". "+ names[c]+"\t\t"+ votes[c]+ "\t\t\t"+ roundOff(voteInPercent) + "%");
        }
    }

    //method for rounding to two decimal places
    public static String roundOff(double v)
    {
        return String.format("%.2f", v);
    }

}
