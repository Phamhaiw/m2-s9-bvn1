package bvn;

import java.util.Scanner;

public class main {
    static Student[] arrStudents = new Student[10];
    static int currentIndex = 0;
    public static void main(String[] args) {
        Scanner scanner =new Scanner(System.in);
        do{
            System.out.println("**************QUẢN LÝ SINH VIÊN*****************");
            System.out.println("1. Hiển thị danh sách sinh viên");
            System.out.println("2. Thêm sinh viên");
            System.out.println("3. Cập nhật thông tin sinh viên");
            System.out.println("4. Xóa sinh viên");
            System.out.println("5. Tìm sinh viên theo tên");
            System.out.println("6. Thoát");
            System.out.print("Lựa chọn của bạn:");
            int choice = Integer.parseInt(scanner.nextLine());
            switch(choice){
                case 1:displayListStudent();
                    break;
                case 2:inputListStudents(scanner);
                    break;
                case 3:updatelistStudents(scanner);
                    break;
                case 4:deleteListStudents(scanner);
                    break;
                case 5:SearchByName(scanner);
                    break;
                case 6: System.exit(0);
                    break;
                default:
                    System.err.println("Vui lòng nhập từ 1-6");
            }
        } while (true);
    }
    public static void displayListStudent(){
        for(int i = 0; i < currentIndex; i++){
            arrStudents[i].displayData();
        }
    }
    public static void inputListStudents(Scanner scanner){
        System.out.println("nhập số sinh viên cần thêm:");
        int n = Integer.parseInt(scanner.nextLine());
        for(int i = 0; i < n; i++){
            arrStudents[currentIndex] = new Student();
            arrStudents[currentIndex].inputData(scanner);
            currentIndex++;
        }
    }
    public static void updatelistStudents(Scanner  scanner){
        System.out.println("Nhập Id sinh viên cần sửa:");
        String studentId=  scanner.nextLine();
        int indexToUpdate = findIndexById(studentId);
        if(indexToUpdate == -1){
            System.out.println("Không tồn tại mã sinh viên " + studentId);
        } else {
            boolean isExit = true;
            do{
                System.out.println("1. Cập nhật tên sinh viên");
                System.out.println("2. Cập nhật tuổi sinh viên");
                System.out.println("3. Cập nhật chuyên ngành sinh viên");
                System.out.println("4. Thoát");
                System.out.print("Lựa chọn của bạn:");
                int choice = Integer.parseInt(scanner.nextLine());
                switch(choice){
                    case 1:
                        System.out.println("Nhập vào tên sinh viên mới:");
                        arrStudents[indexToUpdate].setStudentName(scanner.nextLine());
                        break;
                    case 2:
                        System.out.println("Nhập vào tuổi mới của sinh viên:");
                        arrStudents[indexToUpdate].setAge(Integer.parseInt(scanner.nextLine()));
                        break;
                    case 3:
                        System.out.println("Nhập vào chuyên ngành mới của sinh viên:");
                        arrStudents[indexToUpdate].setMajor(scanner.nextLine());
                        break;
                    case 4:
                        isExit = false;
                        break;
                    default: System.err.println("Vui lòng nhập 1-6");
                }
            } while (isExit);
        }
    }
    public static void deleteListStudents(Scanner  scanner){
        System.out.println("Nhập vào mã sinh viên cần xóa:");
        String  studentId=  scanner.nextLine();
        int indexToDelete = findIndexById(studentId);
        if(indexToDelete == -1){
            System.out.println("Không tồn tại mã sinh viên " + studentId);
        } else {
            for(int i = indexToDelete; i < currentIndex; i++){
                arrStudents[i]=arrStudents[i + 1];
            }
            currentIndex--;
        }
    }
    public static void SearchByName(Scanner  scanner){
        System.out.println("Nhập vào tên sinh viên cần tìm:");
        String studentName= scanner.nextLine();
        for(int i = 0; i < currentIndex; i++){
            if (arrStudents[i].getStudentName().toLowerCase().contains(studentName.toLowerCase())){
                arrStudents[i].displayData();
            } else {
                System.out.println("Không tìm thấy sinh viên nào có tên '" + studentName + "'");
            }
        }
    }
    public static int findIndexById(String studentId){
        for(int i = 0; i < currentIndex; i++){
            if(arrStudents[i].getStudentId().equals(studentId)){
                return i;
            }
        }
        return -1;
    }


}




