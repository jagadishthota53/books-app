
package com.rtf.Service;

import java.util.List;

import com.rtf.Entity.Custmer;

public interface CustmerService {

	public Custmer insertCustmers(Custmer custmer); 
	
	

	public Custmer UpdateCustmers(Custmer custmer);
	public Custmer createdOrUpdateCustmers(Custmer custmer);

	public Custmer getByCustmersId(Long id);

	public List<Custmer> getByAllCustm();

}
