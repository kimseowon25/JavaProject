import java.util.ArrayList; // 여러 개를 순서대로 담는 리스트를 쓰기 위해 불러옴
import java.util.List; // 리스트 타입을 쓰기 위해 불러옴

public class LeaveManager { // 직원과 연차 신청을 관리하는 클래스 시작
    private List<Employee> employees; // 등록된 직원들을 담아둘 목록
    private List<LeaveRequest> requests; // 들어온 연차 신청들을 담아둘 목록
    private int nextRequestId; // 다음 연차 신청에 줄 번호 (1부터 시작)

    public LeaveManager() { // LeaveManager 객체가 만들어질 때 실행되는 생성자
        this.employees = new ArrayList<>(); // 빈 직원 목록 생성
        this.requests = new ArrayList<>(); // 빈 연차 신청 목록 생성
        this.nextRequestId = 1; // 첫 신청 번호를 1로 설정
    }

    public boolean addEmployee(Employee employee) { // 새 직원을 목록에 추가하는 메서드
        if (employee == null) { // 직원 객체가 비어 있으면
            return false; // 추가하지 않고 false 돌려줌
        } // if 끝
        if (findEmployee(employee.getId()) != null) { // 이미 같은 사번의 직원이 있으면
            return false; // 중복 등록을 막고 false 돌려줌
        } // if 끝
        employees.add(employee); // 직원 목록에 새 직원 추가
        return true; // 등록 성공으로 true 돌려줌
    } // addEmployee 끝

    public Employee findEmployee(String employeeId) { // 사번으로 직원을 찾는 메서드
        for (Employee e : employees) { // 직원 목록을 처음부터 끝까지 하나씩 확인
            if (e.getId().equals(employeeId)) { // 찾는 사번과 같으면
                return e; // 해당 직원 객체를 돌려줌
            } // if 끝
        } // for 끝
        return null; // 못 찾으면 null 돌려줌
    }

    public List<Employee> getEmployees() { // 전체 직원 목록을 꺼내주는 메서드
        return employees; // 직원 목록 돌려줌
    } // getEmployees 끝
} 