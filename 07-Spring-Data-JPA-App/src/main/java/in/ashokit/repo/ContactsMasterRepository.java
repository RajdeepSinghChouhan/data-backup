package in.ashokit.repo;

import java.io.Serializable;

import org.springframework.data.repository.CrudRepository;

import in.ashokit.entities.ContactMasterEntitiy;
public interface ContactsMasterRepository extends CrudRepository<ContactMasterEntitiy,Serializable>
{
	
}
