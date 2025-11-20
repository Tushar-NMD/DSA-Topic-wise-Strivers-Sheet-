public class OccurancesOfCharInStr {
    public static void main(String[] args) {
        String s = "Java oops progaramming questions";
        int totalcount = s.length();
        int totalcount_Afterremove = s.replace("q", "").length();
        int count = totalcount - totalcount_Afterremove;
        System.out.println("Total count After Remove is:"+count);
    }
}
