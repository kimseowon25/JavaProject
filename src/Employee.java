// 직원 한 명의 정보를 담는 클래스(설계도)이고, new Employee(..)로 만들면 직원 한 명이 생긴다.
public class Employee {
    // === 상태(변수): 직원이 가진 정보이고, 밖에서 마음대로 바꾸지 못하게 모두 private으로 숨겼다. ===
    private String id;          // 직원을 구분하는 번호(사번)를 저장한다.
    private String name;        // 직원의 이름을 저장한다.
    private String department;  // 직원이 속한 부서를 저장한다.
    private int totalLeave;     // 직원이 받은 전체 연차 일수를 저장한다.
    private int usedLeave;      // 직원이 지금까지 사용한 연차 일수를 저장한다.

    // === 생성자: 객체를 만들 때(new) 실행되어 상태(변수)의 처음 값을 정한다. ===
    public Employee(String id, String name, String department, int totalLeave) {
        this.id = id;                       // this.id는 이 객체의 변수이고, id는 전달받은 값이다.
        this.name = name;                   // 전달받은 이름을 이 객체의 name에 저장한다.
        this.department = department;       // 전달받은 부서를 이 객체의 department에 저장한다.
        this.totalLeave = totalLeave;       // 전달받은 총 연차를 이 객체의 totalLeave에 저장한다.
        this.usedLeave = 0;                 // 새 직원은 아직 연차를 쓰지 않았으니 0으로 시작한다.
    }

    // === 행위(메서드): getter는 private 변수의 값을 밖에서 읽을 수 있게 알려주는 메서드이다. ===
    public String getId() { return id; }                    // 사번을 알려준다.
    public String getName() { return name; }                // 이름을 알려준다.
    public String getDepartment() { return department; }    // 부서를 알려준다.
    public int getTotalLeave() { return totalLeave; }       // 총 연차 일수를 알려준다.
    public int getUsedLeave() { return usedLeave; }         // 사용한 연차 일수를 알려준다.

    // === 행위(메서드): 직원의 상태(변수)를 이용해 계산하거나 바꾸는 동작이다. ===
    public int getRemainingLeave() {
        return totalLeave - usedLeave;   // 남은 연차 일수 값
    }

    // 연차를 사용한다. 성공하면 true, 규칙에 어긋나면 false를 돌려준다.
    public boolean useLeave(int days) {
        if (days <= 0 || days > getRemainingLeave()) {
            return false;   // 0일 이하이거나 잔여 연차보다 많으면 사용하지 않는다.
        }
        usedLeave = usedLeave + days;
        return true;
    }

    // 취소된 연차를 되돌려준다. 성공하면 true, 규칙에 어긋나면 false를 돌려준다.
    public boolean restoreLeave(int days) {
        if (days <= 0 || days > usedLeave) {
            return false;   // 0일 이하이거나 사용한 연차보다 많으면 복구하지 않는다.
        }
        usedLeave = usedLeave - days;
        return true;
    }
    // === 행위(메서드): 직원 정보를 한 줄의 문자열로 만들어 돌려준다. ===
    public String toString() {
        return "[" + id + "] " + name + " (" + department + ") " + "총 " + totalLeave + "일 / 사용 " + usedLeave + "일 / 잔여 " + getRemainingLeave() + "일";
        // 사번, 이름, 부서, 총 연차, 사용한 연차를 이어 붙이고, 잔여 연차는 위의 메서드로 계산해서 붙인다.
    }
}