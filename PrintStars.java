/**
 * Provides methods to print a number of stars.
 */
public class PrintStars {

    /**
     * Prints 5 stars
     */
    public void print5Stars() {
        for (int i = 0; i < 5;i++) {
            System.out.print("*");
        }
        System.out.println();
    }

    public void printStars(int stars){
        for(int i = 0; i< stars; i++){
            System.out.print("*");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        PrintStars runner = new PrintStars();
        runner.print5Stars();
        int Starnumb = 12;
        PrintStars newconstellation = new PrintStars();
        newconstellation.printStars(Starnumb);
    }
}
