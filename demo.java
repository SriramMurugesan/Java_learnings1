import java.util.Scanner;
class demo{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int num1 = sc.nextInt();
        System.out.print("Enter second number: ");
        int num2 = sc.nextInt();
        if(num1>num2)
        {
            System.out.println(num1+" is greater than "+num2);
        }
        else
        {
            System.out.println(num1+" is not greater than "+num2);
        }
    }
}


class ForLoopExample {
    public static void main(String[] args) {
        int sum = 0;
        for (int i = 0; i <= 10; i++) {
             sum = sum + i;
        
    }
                System.out.println(sum);

}
}

class WhileLoopExample {
    public static void main(String[] args) {
        while (true) {
            System.out.println("This is an infinite loop.");
            break; // This will break the loop after the first iteration to prevent it from running indefinitely.
        }
    }
}

class demo2{
        public static void main(String[] args) {
           // String[] playlists = {"song1", "Song2","song3"}
            String[] playlists1 = new String[3];
            playlists1[0]= "song1";
            System.out.println(playlists1[0]);
            playlists1[1] = "song2";
            System.out.println(playlists1[1]);


        }
 }
        



//find the max of array = {10,30,60,80}
class ArrayMax{
    public static void main(String[] args){

        String txt = "We are the so-called \"Vikings\" from the north.";
        System.out.println(txt);
    }
}