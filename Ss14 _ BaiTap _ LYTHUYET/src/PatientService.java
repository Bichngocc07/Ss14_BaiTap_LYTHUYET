
import model.Patient;
import java.util.*;

public class PatientService implements Manageable<Patient> {

    private Set<Patient> patients = new LinkedHashSet<>();
    private Scanner sc = new Scanner(System.in);

    private Patient findById(String id){
        for(Patient p : patients)
            if(p.getId().equalsIgnoreCase(id))
                return p;
        return null;
    }

    @Override
    public void add(Patient p) {
        if(findById(p.getId()) != null){
            System.out.println("ID đã tồn tại!");
            return;
        }
        patients.add(p);
        System.out.println("Thêm thành công");
    }

    @Override
    public void update(String id) {
        Patient p = findById(id);
        if(p == null){
            System.out.println("Không tìm thấy");
            return;
        }

        System.out.print("Tên mới: ");
        p.setName(sc.nextLine());
        System.out.print("Tuổi mới: ");
        p.setAge(Integer.parseInt(sc.nextLine()));
        System.out.print("SĐT mới: ");
        p.setPhone(sc.nextLine());
    }

    @Override
    public void delete(String id) {
        Patient p = findById(id);
        if(p != null){
            patients.remove(p);
            System.out.println("Đã xóa");
        }
    }

    @Override
    public void displayAll() {
        patients.forEach(Patient::displayInfo);
    }

    public Set<Patient> getPatients() {
        return patients;
    }

    // SEARCH
    public void searchByName(String keyword){
        patients.stream()
                .filter(p -> p.getName().toLowerCase().contains(keyword.toLowerCase()))
                .forEach(Patient::displayInfo);
    }

    // SORT
    public void sortByAge(){
        List<Patient> list = new ArrayList<>(patients);
        list.sort(Comparator.comparingInt(Patient::getAge));
        list.forEach(Patient::displayInfo);
    }

    public void sortById(){
        List<Patient> list = new ArrayList<>(patients);
        list.sort(Comparator.comparing(Patient::getId));
        list.forEach(Patient::displayInfo);
    }
}