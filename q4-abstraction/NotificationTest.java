// Name: Attipoe Edmond Kojo
// Student ID: 22444378
// Question 4

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        service.add(new SmsNotification("0241234567", "Lab moves to Room 2 today."));
        service.add(new EmailNotification("ama@st.ug.edu.gh", "Assignment 1 has been posted on Sakai."));
        service.add(new PushNotification("tok_a1b2c3d4e5", "Quiz on Friday"));
        service.add(new SmsNotification("12345", "This number is invalid"));
        // 200 characters, so it is charged as 2 parts
        service.add(new SmsNotification("0209876543", "Reminder: ".repeat(20)));

        double total = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n", total);
        service.scheduleAll("2027-01-15 09:00");
    }
}
