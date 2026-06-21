package in.ashokit.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import in.ashokit.entities.UserInfo;
@Repository
public interface UserInfoRepository extends JpaRepository<UserInfo,Integer>{
//	***************** findBy(XX) Queries *****************
	//select * from user_info where country=?
	public List<UserInfo> findByCountry(String country);
	
	//select * from user_info where gender=?
	public List<UserInfo> findByGender(String gender);
	
	//select * from user_info where age=?
	public List<UserInfo> findByAge(Integer age);
	
	//select * from user_info where age>=?
	public List<UserInfo> findByAgeGreaterThanEqual(Integer age);
	
	//select * from user_info where country=? and gender=?
	public List<UserInfo> findByCountryAndGender(String country,String gender);
	
//	***************** Custom Queries (DQl) *****************
	
	//SQL Queries 
	@Query(value="select * from user_info" , nativeQuery=true)
	public List<UserInfo> getData();
	
	//HQL Queries
	@Query(value="From UserInfo")
	public List<UserInfo> getData1();
	
//	***************** Custom Queries (DQl) *****************
	
	@Modifying
	@Transactional
	@Query("delete from UserInfo where id=:userId")
	public void deleteUserDQL(Integer userId);
	
}
