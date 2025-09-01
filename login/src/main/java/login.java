import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.database.*;
import com.google.auth.oauth2.GoogleCredentials;


import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Scanner;

public class login {
    private final String email;
    private final String phoneNumber;
    private final String password;

    // Constructor
    public login(String email, String phoneNumber, String password) {
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.password = password;
    }

    public static void main(String[] args) throws IOException {
        // Initialize Firebase
        FileInputStream serviceAccount = new FileInputStream("path/to/serviceAccountKey.json");

        FirebaseOptions options = new FirebaseOptions.Builder()
                .setCredentials(GoogleCredentials.fromStream(serviceAccount))
                .setDatabaseUrl("https://<your-database-name>.firebaseio.com/")
                .build();

        FirebaseApp.initializeApp(options);
        DatabaseReference ref = FirebaseDatabase.getInstance().getReference("users");

        // Get user input
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter email: ");
        String email = scanner.nextLine();

        System.out.print("Enter phone number: ");
        String phoneNumber = scanner.nextLine();

        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        login user = new login(email, phoneNumber, password);

        // Store data in Firebase
        HashMap<String, String> userData = new HashMap<>();
        userData.put("email", user.email);
        userData.put("phoneNumber", user.phoneNumber);
        userData.put("password", user.password); // ⚠️ In real apps, store a hash instead

        // Push to Firebase (auto-generated unique key)
        ref.push().setValueAsync(userData);

        System.out.println("User data saved to Firebase!");
    }
}
