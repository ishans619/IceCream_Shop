package com.SweetTooth.IceCreamShop.service;

import com.SweetTooth.IceCreamShop.model.IceCream;
import com.SweetTooth.IceCreamShop.repository.IceCreamRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class IceCreamService {

    @Autowired
    private IceCreamRepo repo;

    public IceCream addIceCream(IceCream ic){
        return repo.save(ic);
    }

    public List<IceCream> getAll(){
        return repo.findAll();
    }

    public List<String> getAllCompanies(){
        List<IceCream> allIceCreams = repo.findAll();
        List<String> companies = new ArrayList<>();
        for(IceCream ic : allIceCreams){
            companies.add(ic.getCompany());
        }
        return companies;
    }

    public IceCream updateIceCream(Long id, IceCream iceCream){
        IceCream ic = repo.findById(id).orElse(null);
        ic.setName(iceCream.getName());
        ic.setFlavor(iceCream.getFlavor());
        ic.setCompany(iceCream.getCompany());
        ic.setPrice(iceCream.getPrice());
        return repo.save(ic);
    }

    public String deleteIceCream(Long id){
        repo.deleteById(id);
        return "Deleted";
    }
}
