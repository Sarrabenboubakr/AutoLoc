package tn.esprit.autoloc.autolocapi.service;

import tn.esprit.autoloc.autolocapi.calcul.VehiculeOffre;
import tn.esprit.autoloc.autolocapi.domain.Vehicule;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeService extends IGenericService<Vehicule, Long> {
    double calculTarif(Vehicule vehicule, int nombreJours, VehiculeOffre offre);

    Vehicule desaffecter(Long id);
    Vehicule affecterAgence(Long idVehicule, Long idAgence);
    Vehicule affecterEquipement(Long idVehicule, Long idEquipement);
    List<Vehicule> findByPrixParJourGreaterThanEqualOrderByPrixParJourDesc(BigDecimal prix);
}