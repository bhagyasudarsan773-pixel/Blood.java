public class TestExtract {
    public static void main(String[] args) {
        String json = "{\"role\":\"Hospital\",\"name\":\"A\",\"blood_group\":\"A+\",\"contact\":\"B\",\"email\":\"C\",\"address\":\"D\",\"username\":\"E\",\"password\":\"F\"}";
        String search = ""name":"";
        int start = json.indexOf(search);
        start += search.length();
        int end = json.indexOf("", start);
        System.out.println("name: " + json.substring(start, end));

        search = ""username":"";
        start = json.indexOf(search);
        start += search.length();
        end = json.indexOf("", start);
        System.out.println("username: " + json.substring(start, end));
    }
}
