import java.util.Scanner;
public class HN_KS24_CNTT3_NguyenTuanDung {

    static class Student {
       private String id;
       private String name;
       private double score;

        public Student() {
         }

        public Student(String id, String name, double score) {
            this.id = id;
            this.name = name;
            this.score = score;
        
        }

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public double getScore() {
            return score;
        }

        public void setScore(double score) {
            this.score = score;
        }

        public String getRank() {
            if (score >= 8.0) {
                return "Gioi";
            } else if (score >= 6.5) {
                return "Kha";
            } else if (score >= 5.0) {
                return "Trung Binh";
            } else {
                return "Yeu";
            }
        }

        @Override 
        public String toString() {
            return "Ma: " + id +
                   " | Ten: " + name +
                   " | Diem: " + score +
                   " | Hoc luc: " + getRank();
        }
    }

      public static void main(String[] args) { 
            Scanner sc = new Scanner(System.in);
            Student[] students = new Student[100];
            int count = 0;
            int choice; 

            do{ 
                System.out.println("==== Quan Ly Diem Sinh Vien ====");
                System.out.println("1. Nhap danh sach sinh vien");
                System.out.println("2. Hien thi danh sach sinh vien");
                System.out.println("3. Tim kiem sinh vien theo Hoc luc");
                System.out.println("4. Sap xep theo Hoc luc giam dan");
                System.out.println("5. Thoat");
                System.out.print("=====================================");
                System.out.print("Chon chuc nang: ");
                choice = sc.nextInt();
                sc.nextLine();

                switch (choice){
                    case 1:
                        System.out.print("Nhap so luong sinh vien: ");
                        int n = sc.nextInt();
                        sc.nextLine(); 

                        for (int i = 0; i < n; i++) {
                            System.out.println("Nhap thong tin sinh vien thu " + (i + 1) + ":");
                            System.out.print("Ma sinh vien: ");
                            String id = sc.nextLine();
                            System.out.print("Ten sinh vien: ");
                            String name = sc.nextLine();
                            System.out.print("Diem so: ");
                            double score = sc.nextDouble();
                            sc.nextLine(); 

                            students[count++] = new Student(id, name, score);
                        }
                        break;

                    case 2:
                        System.out.println("==== Danh sach sinh vien ====");
                        for (int i = 0; i < count; i++) {
                            System.out.println(students[i]);
                        }
                        break;

                    case 3:
                        System.out.print("Nhap hoc Luc can tim (Gioi, Kha, Trung Binh, Yeu): ");
                        String rank = sc.nextLine();
                        System.out.println("==== Ket qua tim kiem ====");
                        for (int i = 0; i < count; i++) {
                            if (students[i].getRank().equalsIgnoreCase(rank)) {
                                System.out.println(students[i]);
                            }
                        }
                        break;
                    
                    case 4:
                        for (int i = 0; i < count - 1; i++) {
                            for (int j = i + 1; j < count; j++) {
                                if (students[i].getScore() < students[j].getScore()) {
                                    Student temp = students[i];
                                    students[i] = students[j];
                                    students[j] = temp;
                                }
                            }
                        } 
                        System.out.println("===== Danh sach sau khi sap xep =====");
                        for (int i = 0; i < count; i++) {
                            System.out.println(students[i]);
                        }
                        break;

                    case 5:
                        System.out.println("Thoat chuong trinh!");
                        break;
                    default:
                        System.out.println("Lua chon khong hop le. Vui long chon lai.");
                }


            } while (choice != 5);   sc.close();
        }

}

