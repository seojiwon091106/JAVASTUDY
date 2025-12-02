public class Student {
    //멤버 변수: 클래   스가 가진 속성
	//학생의 학번, 이름, 학년, 사는 곳
    int studentId; //낙타체(소문자로 시작해서 단어가 바뀔때 대문자)
    String name;
    int grade;
    String address;
    //메서드: 클래스가 가진 행동
    void introduce() { 
		System.out.println("저는 " + grade + "학년 " + name + "입니다.");
    }
public static void main(String[] args) {
         Student s1 = new Student(); //생성자: 클래스 사용하려면 클래스를 생성해야
         // 클래스가 메모리 공간에 생성된 상태 
		 s1.name = "김하늘"; //인스턴스 :실제로 사용할 수 있도록 
		 s1.grade = 2;
		 s1.introduce(); //실행

         Student s2 = new Student();
        s2.name = "서지원";
        s2.grade = 1; 
        s2.introduce();                 
        
        Student s3 = new Student();
        s3.name = "송성문";
        s3.grade = 3;
        s3.introduce();
        }
    }        