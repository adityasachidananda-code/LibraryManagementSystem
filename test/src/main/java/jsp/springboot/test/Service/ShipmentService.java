package jsp.springboot.test.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import jsp.springboot.crud_operation.DTO.ResponseStructure;
import jsp.springboot.test.Entity.Shipment;
import jsp.springboot.test.Exception.IdNotFoundException;
import jsp.springboot.test.Exception.NoRecordAvailableException;
import jsp.springboot.test.Repository.ShipmentRepository;

@Service
public class ShipmentService 
{
	@Autowired
	ShipmentRepository shipR;
	
	public ResponseStructure<Shipment> createShipment(Shipment ship)
	{
		ResponseStructure<Shipment> rs = new ResponseStructure<Shipment>();
		rs.setStatusCode(HttpStatus.CREATED.value());
		rs.setMessage("Shipment record Created");
		rs.setData(shipR.save(ship));
		return rs;
	}
	
	
	public ResponseStructure<List<Shipment>> getAllShipment()
	{
		ResponseStructure<List<Shipment>> rs = new ResponseStructure<List<Shipment>>();
		List<Shipment> ships = shipR.findAll();
		if(!ships.isEmpty())
		{
			rs.setStatusCode(HttpStatus.FOUND.value());
			rs.setMessage("All Shipment Record Displayed");
			rs.setData(ships);
			return rs;
		}
		else
		{
			throw new NoRecordAvailableException("Shipment Record Doen't Exist");
		}
	}
	
	
	public ResponseStructure<Shipment> getShipmentByID(Integer id)
	{
		ResponseStructure<Shipment> rs = new ResponseStructure<Shipment>();
		Optional<Shipment> opt = shipR.findById(id);
		if(opt.isPresent())
		{
			rs.setStatusCode(HttpStatus.FOUND.value());
			rs.setMessage("Shipment Details Displayed By ID");
			rs.setData(opt.get());
			return rs;
		}
		else
		{
			throw new NoRecordAvailableException("Shipment doesn't exist in this id");
		}
	}
	
	
	public ResponseStructure<Shipment> getShipmentByTrackNumber(String trackNumber)
	{
		ResponseStructure<Shipment> rs = new ResponseStructure<Shipment>();
		Optional<Shipment> opt = shipR.findBytrackNumber(trackNumber);
		if(opt.isPresent())
		{
			rs.setStatusCode(HttpStatus.FOUND.value());
			rs.setMessage("Shipment Details Displayed By Track Number");
			rs.setData(opt.get());
			return rs;
		}
		else
		{
			throw new IdNotFoundException("Shipment Track Number is Invalid or Doesn't Exist");
		}
	}
	
	
	public ResponseStructure<Shipment> updateShipment(Shipment shipment)
	{
		ResponseStructure<Shipment> rs = new ResponseStructure<Shipment>();
		if(shipment.getId()==null)
		{
			throw new IdNotFoundException("ID must be passed to Update a Record");
		}
		
		Optional<Shipment> opt = shipR.findById(shipment.getId());
		
		if(opt.isPresent())
		{
			rs.setStatusCode(HttpStatus.OK.value());
			rs.setMessage("Record Updated");
			rs.setData(shipR.save(shipment));
			return rs;
		}
		else
		{
			throw new IdNotFoundException("Book record with ID"+shipment.getId()+"Does not Exist");
		}
	}
	
	
	public ResponseStructure<String> deleteShipment(Integer id)
	{
		ResponseStructure<String> rs = new ResponseStructure<String>();
		Optional<Shipment> opt = shipR.findById(id);
		if(opt.isPresent())
		{
			shipR.deleteById(id);
			rs.setStatusCode(HttpStatus.OK.value());
			rs.setMessage("Shipment Record has been deleted");
			rs.setData("Success");
			return rs;
		}
		else
		{
			throw new IdNotFoundException("Shipment record hasn't been Deleted");
		}
	}
}
