package jsp.springboot.test.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import jsp.springboot.crud_operation.DTO.ResponseStructure;
import jsp.springboot.test.Entity.Shipment;
import jsp.springboot.test.Service.ShipmentService;

@RestController
@RequestMapping("/api/shipment")
public class ShipmentController 
{
	@Autowired
	ShipmentService shipService;
	
	@PostMapping
	public ResponseEntity<ResponseStructure<Shipment>> createShipment(@RequestBody Shipment shipment)
	{
		return new ResponseEntity<ResponseStructure<Shipment>>(shipService.createShipment(shipment),HttpStatus.CREATED);
	}
	
	@GetMapping("/all")
	public ResponseEntity<ResponseStructure<List<Shipment>>> getAllShipment()
	{
		return new ResponseEntity<ResponseStructure<List<Shipment>>>(shipService.getAllShipment(),HttpStatus.FOUND);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Shipment>> getShipmentByID(@PathVariable Integer id)
	{
		return new ResponseEntity<ResponseStructure<Shipment>>(shipService.getShipmentByID(id),HttpStatus.FOUND);
	}
	
	@GetMapping("/trackNum/{trackNumber}")
	public ResponseEntity<ResponseStructure<Shipment>> getShipmentByTrackNumber(@PathVariable String trackNumber)
	{
		return new ResponseEntity<ResponseStructure<Shipment>>(shipService.getShipmentByTrackNumber(trackNumber),HttpStatus.FOUND);
	}
	
	@PutMapping
	public ResponseEntity<ResponseStructure<Shipment>> updateShipment(@RequestBody Shipment shipment)
	{
		return new ResponseEntity<ResponseStructure<Shipment>>(shipService.updateShipment(shipment),HttpStatus.OK);
	}
	
	@DeleteMapping
	public ResponseEntity<ResponseStructure<String>> deleteShipment(@PathVariable Integer id)
	{
		return new ResponseEntity<ResponseStructure<String>>(shipService.deleteShipment(id),HttpStatus.OK);
	}
}





