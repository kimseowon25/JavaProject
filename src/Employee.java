public class Employee {
    // 직원의 정보(상태). private으로 숨겨서 외부에서 마음대로 못 바꾸게 한다.
    private String id;          // 사번
    private String name;        // 이름
    private String department;  // 부서
    private int totalLeave;     // 총 연차 일수
    private int usedLeave;      // 사용한 연차 일수

    // 생성자: 객체를 만들 때 값을 넣어준다. 처음엔 사용한 연차가 0이다.
    public Employee(String id, String name, String department, int totalLeave) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.totalLeave = totalLeave;
        this.usedLeave = 0;
    }
}