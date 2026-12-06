public class Main {
    public static void main(String[] args) {
        Employee e = new Employee("A01", "김서원", "개발팀", 15);
        e.useLeave(5);
        System.out.println(e.restoreLeave(10));   // false (사용한 5일보다 많음)
        System.out.println(e.restoreLeave(0));    // false (0일)
        System.out.println(e.restoreLeave(3));    // true
        System.out.println("사용: " + e.getUsedLeave() + " / 잔여: " + e.getRemainingLeave());
        System.out.println(e);
    }
}