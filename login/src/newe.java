import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.database.*;
import com.google.auth.oauth2.GoogleCredentials;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Scanner;

public class Login {
    private String email;
    private String phoneNumber;
    private String password;

    // Constructor
    public Login(String email, String phoneNumber, String password) {
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.password = password;
    }

    public static void main(String[] args) {
        try {
            // 🔧 Load service account key (replace with your actual path)
            FileInputStream serviceAccount = new FileInputStream(1:437440671397:web:ce45708566b3fbd900274c);

            // 🔧 Initialize Firebase
            FirebaseOptions options = new FirebaseOptions.Builder()
                    .setCredentials(GoogleCredentials.fromStream(serviceAccount))
                    .setDatabaseUrl("https://firebase.google.com/docs/web/setup#available-libraries/") // Replace with your Firebase project DB URL
                    .build();

            // Initialize Firebase only if not already initialized
            if (FirebaseApp.getApps().isEmpty()) {
                FirebaseApp.initializeApp(options);
            }

            // 🔗 Reference to 'users' node
            DatabaseReference ref = FirebaseDatabase.getInstance().getReference("users");

            // 📥 Get user input
            Scanner scanner = new Scanner(System.in);
            System.out.print("Enter email: ");
            String email = scanner.nextLine();

            System.out.print("Enter phone number: ");
            String phoneNumber = scanner.nextLine();

            System.out.print("Enter password: ");
            String password = scanner.nextLine();

            Login user = new Login(email, phoneNumber, password);

            // 🧾 Prepare user data
            HashMap<String, String> userData = new HashMap<>();
            userData.put("email", user.email);
            userData.put("phoneNumber", user.phoneNumber);
            userData.put("password", user.password); // ⚠️ Never store plain text passwords in real applications

            // 💾 Push to Firebase
            ref.push().setValueAsync(userData);

            System.out.println("✅ User data saved to Firebase!");

        } catch (IOException e) {
            System.err.println("❌ Failed to initialize Firebase: " + e.getMessage());
        }
    }
}
