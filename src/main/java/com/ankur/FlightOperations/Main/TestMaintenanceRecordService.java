
package com.ankur.FlightOperations.Main;

import com.ankur.FlightOperations.Entity.Aircraft;
import com.ankur.FlightOperations.Entity.MaintenanceRecord;
import com.ankur.FlightOperations.Service.MaintenanceRecordService;
import com.ankur.Util.HibernateUtil;
import jakarta.persistence.EntityManager;
import java.time.LocalDate;
import java.util.List;
public class TestMaintenanceRecordService {
    public static void main(String[] args) {
        MaintenanceRecordService service =new MaintenanceRecordService();
        Long maintenanceId = null;
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        try {
            Aircraft aircraft = em.find(Aircraft.class, 1L);
            if (aircraft == null) {
                System.out.println("Aircraft not found!");
                return;
            }
            MaintenanceRecord record = new MaintenanceRecord(
                    "ENGINE INSPECTION",
                    "Routine engine inspection completed",
                    LocalDate.now(),
                    LocalDate.now().plusMonths(6),
                    "COMPLETED"
            );
            record.setAircraft(aircraft);
            service.addMaintenanceRecord(record);
            System.out.println("Maintenance Record added successfully!");
        } finally {
            em.close();
        }
        System.out.println("\nAll Maintenance Records:");
        List<MaintenanceRecord> records =service.getAllMaintenanceRecords();
        for (MaintenanceRecord r : records) {
            System.out.println(
                    "ID: " + r.getMaintenanceId()
                            + " | Type: " + r.getMaintenanceType()
                            + " | Description: " + r.getDescription()
                            + " | Date: " + r.getMaintenanceDate()
                            + " | Next Date: " + r.getNextMaintenanceDate()
                            + " | Status: " + r.getStatus()
            );
        }
        if (!records.isEmpty()) {

            maintenanceId =
                    records.get(records.size() - 1)
                            .getMaintenanceId();

            MaintenanceRecord existing =
                    service.getMaintenanceRecordById(maintenanceId);

            System.out.println("\nMaintenance Record Found:");
            System.out.println(existing);

            // Delete and update methods need a complete entity.
            // Your entity currently has getter methods only.
            // Therefore, update is not tested here.

            // 5. Delete Record
            // Uncomment to test deletion.
            // service.deleteMaintenanceRecord(maintenanceId);
        }
    }
}
