public class Main {
    public static void main(String[] args) {
        Employee e = new Employee("A01", "김서원", "개발팀", 15);
        System.out.println(e.useLeave(20));   // false (잔여 15일보다 많음)
        System.out.println(e.useLeave(0));    // false (0일)
        System.out.println(e.useLeave(5));    // true
        System.out.println("사용: " + e.getUsedLeave() + " / 잔여: " + e.getRemainingLeave());
    }
}