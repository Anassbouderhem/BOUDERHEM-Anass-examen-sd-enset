package net.bouderhem.anass.beneficiaryservice.query.repository;

import net.bouderhem.anass.beneficiaryservice.query.entities.Beneficiary;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BeneficiaryRepository extends JpaRepository<Beneficiary,String> {
}
