package com.SweetTooth.IceCreamShop.repository;

import com.SweetTooth.IceCreamShop.model.IceCream;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IceCreamRepo extends JpaRepository<IceCream, Long> {
}
