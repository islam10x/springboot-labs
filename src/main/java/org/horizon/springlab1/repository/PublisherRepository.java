package org.horizon.springlab1.repository;


import org.horizon.springlab1.model.Publisher;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PublisherRepository extends JpaRepository<Publisher,Integer> {

}
