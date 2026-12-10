public class SwitchDemo {
    public static void main(String[] args) {
        String day = "SATURDAY";

        String workStatus = switch (day) {
            case "MONDAY", "TUESDAY", "WEDNESDAY", "THURSDAY", "FRIDAY" -> "Working Day";
            case "SATURDAY", "SUNDAY" -> {
                System.out.println("Checking weekend schedule...");
                yield "Weekend Holiday"; // Returns value from multi-line block
            }
            default -> "Invalid Day";
        };

        System.out.println("Status: " + workStatus);
    }
}