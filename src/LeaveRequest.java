import java.time.LocalDate;   // 날짜를 다루는 LocalDate를 사용하기 위해 가져온다.

// 연차 신청 한 건의 정보를 담는 클래스(설계도)이고, new LeaveRequest(..)로 만들면 신청 한 건이 생긴다.
public class LeaveRequest {
    // === 상태(변수): 신청 한 건이 가진 정보이고, 밖에서 마음대로 바꾸지 못하게 모두 private으로 숨겼다. ===
    private int requestId;        // 신청을 구분하는 번호를 저장한다.
    private String employeeId;    // 신청한 직원의 사번을 저장한다.
    private LocalDate startDate;  // 연차를 시작하는 날짜를 저장한다.
    private LocalDate endDate;    // 연차가 끝나는 날짜를 저장한다.
    private int days;             // 신청한 연차 일수를 저장한다.
    private String status;        // 신청의 처리 상태(대기, 승인, 반려, 취소)를 저장한다.

    // === 생성자: 신청을 만들 때(new) 실행되어 상태(변수)의 처음 값을 정한다. ===
    public LeaveRequest(int requestId, String employeeId, LocalDate startDate, LocalDate endDate) {
        this.requestId = requestId;         // this.requestId는 이 객체의 변수이고, requestId는 전달받은 값이다.
        this.employeeId = employeeId;       // 전달받은 사번을 이 객체의 employeeId에 저장한다.
        this.startDate = startDate;         // 전달받은 시작일을 이 객체의 startDate에 저장한다.
        this.endDate = endDate;             // 전달받은 종료일을 이 객체의 endDate에 저장한다.
        this.days = (int) (endDate.toEpochDay() - startDate.toEpochDay()) + 1;   // 날짜를 숫자로 바꿔 빼면 날짜 차이가 나오고, 시작일도 하루로 세어 1을 더한다.
        this.status = "대기";                // 새로 신청하면 아직 처리 전이니 "대기"로 시작한다.
    }
    public int getRequestId() { // 신청 번호를 꺼내주는 메서드
        return requestId; // 저장된 신청 번호를 돌려줌
    }

    public String getEmployeeId() { // 신청한 직원 사번을 꺼내주는 메서드
        return employeeId; // 저장된 사번을 돌려줌
    }

    public LocalDate getStartDate() { // 연차 시작일을 꺼내주는 메서드
        return startDate; // 저장된 시작일을 돌려줌
    }

    public LocalDate getEndDate() { // 연차 종료일을 꺼내주는 메서드
        return endDate; // 저장된 종료일을 돌려줌
    }

    public int getDays() { // 연차 일수를 꺼내주는 메서드
        return days; // 계산된 연차 일수를 돌려줌
    }

    public String getStatus() { // 처리 상태를 꺼내주는 메서드
        return status; // 현재 상태 문자열을 돌려줌
    }

    public void setStatus(String status) { // 처리 상태를 바꾸는 메서드, 돌려주는 값 없음
        this.status = status; // 새 상태로 변수 값을 덮어씀
    }

    public String toString() { // 객체 정보를 한 줄 글자로 만들어주는 메서드
        return requestId + "번 | 사번:" + employeeId + " | " + startDate + "~" + endDate + " (" + days + "일) | " + status; // 항목들을 이어 붙여 문자열로 돌려줌
    }
}