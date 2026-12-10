
package com.ankur.FlightOperations.Service;

import com.ankur.FlightOperations.DAO.GateDAO;
import com.ankur.FlightOperations.Entity.Gate;

import java.util.List;

public class GateService {

    private final GateDAO gateDAO = new GateDAO();

    public void addGate(Gate gate) {

        if (gate == null) {
            System.out.println("Gate cannot be null!");
            return;
        }

        if (gate.getGateNo() == null ||
                gate.getGateNo().isBlank()) {
            System.out.println("Gate number is required!");
            return;
        }

        if (gate.getAirport() == null) {
            System.out.println("Airport is required!");
            return;
        }

        gateDAO.saveGate(gate);
    }

    public Gate getGateById(Long id) {
        return gateDAO.getGateById(id);
    }

    public List<Gate> getAllGates() {
        return gateDAO.getAllGates();
    }

    public void updateGate(Gate gate) {

        if (gate == null || gate.getGateId() == null) {
            System.out.println("Invalid gate details!");
            return;
        }

        gateDAO.updateGate(gate);
    }

    public void deleteGate(Long id) {

        if (id == null) {
            System.out.println("Gate ID is required!");
            return;
        }

        gateDAO.deleteGate(id);
    }
}
