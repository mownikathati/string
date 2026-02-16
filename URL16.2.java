public class URLValidator {
    public static void main(String[] args) {
        String url = "https://example.com";

        if (url.startsWith("http://") || url.startsWith("https://")) {
            System.out.println("Valid URL");
        } else {
            System.out.println("Invalid URL");
        }
    }
}


