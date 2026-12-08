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
}