

import model.MedicalRecord;
import java.util.*;

public class RecordService {

    private Map<String, List<MedicalRecord>> recordMap = new HashMap<>();

    public void addRecord(String patientId, MedicalRecord record){
        recordMap.putIfAbsent(patientId, new ArrayList<>());
        recordMap.get(patientId).add(record);
    }

    public void viewRecords(String patientId){
        List<MedicalRecord> list = recordMap.get(patientId);
        if(list == null){
            System.out.println("Không có hồ sơ");
            return;
        }
        list.forEach(MedicalRecord::display);
    }

    public void deleteRecord(String patientId, String recordId){
        List<MedicalRecord> list = recordMap.get(patientId);
        if(list == null) return;
        list.removeIf(r -> r.getRecordId().equalsIgnoreCase(recordId));
    }
}