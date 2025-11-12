package kz.Asset.CRM.repository;

import jakarta.transaction.Transactional;
import kz.Asset.CRM.modal.ApplicationRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@Transactional
public interface CRMRepository extends JpaRepository<ApplicationRequest,Long> {
    List<ApplicationRequest> findAllByHandled(boolean handled);
    @Query(value = "select * from Applications where HANDLED = false",nativeQuery = true)
    List<ApplicationRequest> getNewApplicationRequests();
    @Query(value = "select * from Applications where HANDLED = true",nativeQuery = true)
    List<ApplicationRequest> getProcessedApplicationRequests();
}
