
package com.rtf.ServiceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.rtf.Entity.Custmer;
import com.rtf.Repositary.CustmerRepo;
import com.rtf.Service.CustmerService;

@Service
public class CustmerServiceImpl implements CustmerService {

	@Autowired
	private CustmerRepo custmerRepo;

	@Override
	public Custmer insertCustmers(Custmer custmer) {
		Custmer cus = custmerRepo.save(custmer);
		return cus;
	}

	@Override
	public Custmer UpdateCustmers(Custmer custmer) {
         Custmer cus=custmerRepo.save(custmer);
		return cus;
	}

	@Override
	public Custmer createdOrUpdateCustmers(Custmer custmer) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Custmer getByCustmersId(Long id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Custmer> getByAllCustm() {
		// TODO Auto-generated method stub
		return null;
	}

}
