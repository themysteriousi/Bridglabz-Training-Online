import java.util.Scanner;

public class AccessRightsChecker {
    private static final int VIEW_FLAG = 1;
    private static final int EDIT_FLAG = 2;
    private static final int DELETE_FLAG = 4;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter permission code: ");
        int code = sc.nextInt();

        String view = (code & VIEW_FLAG) != 0 ? "Yes" : "No";
        String edit = (code & EDIT_FLAG) != 0 ? "Yes" : "No";
        String delete = (code & DELETE_FLAG) != 0 ? "Yes" : "No";

        System.out.printf("Code %d -> View: %s | Edit: %s | Delete: %s%n", code, view, edit, delete);

        sc.close();
    }
}
