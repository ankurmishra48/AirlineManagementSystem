
package com.ankur.FlightOperations.Service;

import com.ankur.FlightOperations.DAO.LicenceDAO;
import com.ankur.FlightOperations.Entity.Licence;

import java.util.List;

public class LicenceService {

    private final LicenceDAO licenceDAO = new LicenceDAO();

    public void addLicence(Licence licence) {

        if (licence == null ||
                licence.getPilot() == null ||
                licence.getAircraftModel() == null ||
                licence.getAircraftModel().isBlank() ||
                licence.getExpiryDate() == null) {

            System.out.println("Invalid licence details!");
            return;
        }

        licenceDAO.saveLicence(licence);
    }

    public Licence getLicenceById(Long id) {
        return id == null ? null : licenceDAO.getLicenceById(id);
    }

    public List<Licence> getAllLicences() {
        return licenceDAO.getAllLicences();
    }

    public void updateLicence(Licence licence) {
        if (licence == null || licence.getLicenceId() == null) {
            System.out.println("Invalid licence details!");
            return;
        }

        licenceDAO.updateLicence(licence);
    }

    public void deleteLicence(Long id) {
        if (id == null) {
            System.out.println("Licence ID is required!");
            return;
        }

        licenceDAO.deleteLicence(id);
    }
}
