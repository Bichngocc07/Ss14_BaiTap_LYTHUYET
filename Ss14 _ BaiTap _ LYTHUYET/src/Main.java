import model.*;
import service.*;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        PatientService ps = new PatientService();
        RecordService rs = new RecordService();

        while(true){

            System.out.println("\n========= QUẢN LÝ PHÒNG KHÁM =========");
            System.out.println("1. Thêm bệnh nhân");
            System.out.println("2. Cập nhật bệnh nhân");
            System.out.println("3. Xóa bệnh nhân");
            System.out.println("4. Hiển thị danh sách bệnh nhân");
            System.out.println("------------------------------------");
            System.out.println("5. Thêm hồ sơ khám");
            System.out.println("6. Xem hồ sơ theo bệnh nhân");
            System.out.println("7. Xóa hồ sơ khám");
            System.out.println("------------------------------------");
            System.out.println("8. Tìm bệnh nhân");
            System.out.println("9. Sắp xếp bệnh nhân");
            System.out.println("0. Thoát");

            System.out.print("Chọn: ");
            String input = sc.nextLine();

            if(!input.matches("\\d+")){
                System.out.println("Vui lòng nhập số!");
                continue;
            }

            int choice = Integer.parseInt(input);

            switch(choice){

                case 1:
                    System.out.print("ID: ");
                    String id = sc.nextLine();
                    System.out.print("Tên: ");
                    String name = sc.nextLine();
                    System.out.print("Tuổi: ");
                    int age = Integer.parseInt(sc.nextLine());
                    System.out.print("Phone: ");
                    String phone = sc.nextLine();

                    ps.add(new Patient(id,name,age,phone));
                    break;

                case 2:
                    System.out.print("Nhập ID cần sửa: ");
                    String uid = sc.nextLine();
                    System.out.print("Tên mới: ");
                    String uname = sc.nextLine();
                    System.out.print("Tuổi mới: ");
                    int uage = Integer.parseInt(sc.nextLine());
                    System.out.print("Phone mới: ");
                    String uphone = sc.nextLine();

                    ps.update(uid,uname,uage,uphone);
                    break;

                case 3:
                    System.out.print("Nhập ID cần xóa: ");
                    ps.delete(sc.nextLine());
                    break;

                case 4:
                    ps.displayAll();
                    break;

                case 5:
                    System.out.print("Patient ID: ");
                    String pid = sc.nextLine();
                    System.out.print("Record ID: ");
                    String rid = sc.nextLine();
                    System.out.print("Diagnosis: ");
                    String d = sc.nextLine();
                    System.out.print("Date: ");
                    String date = sc.nextLine();

                    rs.addRecord(pid,new MedicalRecord(rid,d,date));
                    break;

                case 6:
                    System.out.print("Patient ID: ");
                    rs.viewRecords(sc.nextLine());
                    break;

                case 7:
                    System.out.print("Patient ID: ");
                    String dp = sc.nextLine();
                    System.out.print("Record ID: ");
                    String dr = sc.nextLine();
                    rs.deleteRecord(dp,dr);
                    break;

                case 8:
                    System.out.print("Nhập tên: ");
                    ps.searchByName(sc.nextLine());
                    break;

                case 9:
                    System.out.println("1.Tên  2.Tuổi  3.ID");
                    int s = Integer.parseInt(sc.nextLine());
                    if(s==1) ps.sortByName();
                    else if(s==2) ps.sortByAge();
                    else ps.sortById();
                    break;

                case 0:
                    System.out.println("Thoát chương trình...");
                    return;
            }
        }
    }
}