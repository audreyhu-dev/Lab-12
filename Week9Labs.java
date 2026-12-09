import java.util.Arrays;

public class Week9Labs {
    private int[] twos = new int[50];

    public Week9Labs() {
        for(int i = 0; i <twos.length;i++) {
            twos[i]= 2*(i+1);
        }
    }
    public static void main(String[] args) {
        Week9Labs runner =new Week9Labs();
        System.out.println(Arrays.toString(runner.twos));
    }
}
