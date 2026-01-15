import java.util.Arrays;

public class FindNameLambda {
    public static void main(String[] args) {
        String[] names = {"Ali", "Sara", "Ahmed", "Ayesha", "Zain"};
        String searchName = "Shiza";
        boolean found = Arrays.stream(names)
                              .anyMatch(name -> name.equals(searchName));
        if (found) {
            System.out.println(searchName + " is found in the array.");
        } else {
            System.out.println(searchName + " is not found in the array.");
        }
    }
}
