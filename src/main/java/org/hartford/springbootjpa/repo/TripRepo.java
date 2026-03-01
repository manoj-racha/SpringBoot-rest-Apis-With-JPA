package org.hartford.springbootjpa.repo;

import org.hartford.springbootjpa.model.Trip;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TripRepo extends JpaRepository<Trip,Long> {

}
