public class RemoveHtmlTags {
    public static void main(String[] args) {
        String input = "<h1>hello</h1>-hello";
        
        // Remove HTML tags
        String output = input.replaceAll("<[^>]*>", "");
        
        System.out.println("After removing HTML tags:");
        System.out.println(output);
    }
}

