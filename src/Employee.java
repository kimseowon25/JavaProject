public class Employee {
    // 직원의 정보(상태). private으로 숨겨서 외부에서 마음대로 못 바꾸게 한다.
    private String id;          // 사번
    private String name;        // 이름
    private String department;  // 부서
    private int totalLeave;     // 총 연차 일수
    private int usedLeave;      // 사용한 연차 일수
}