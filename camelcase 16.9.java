public class CamelCaseExample {
    public static void main(String[] args) {
        String input = "java string program";
        String[] words = input.toLowerCase().split(" ");
        
        StringBuilder camelCase = new StringBuilder(words[0]);
        
        for(int i = 1; i < words.length; i++) {
            camelCase.append(words[i].substring(0, 1).toUpperCase())
                     .append(words[i].substring(1));
        }
        
        System.out.println("CamelCase: " + camelCase.toString());
    }
}

