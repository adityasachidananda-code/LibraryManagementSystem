package jsp.springboot.test.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import jsp.springboot.test.Entity.Shipment;

public interface ShipmentRepository extends JpaRepository<Shipment, Integer> 
{
	//Fetch Shipment By TrackNumber
	Optional<Shipment> findBytrackNumber(String track);
}
