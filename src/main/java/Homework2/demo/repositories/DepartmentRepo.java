package Homework2.demo.repositories;

import Homework2.demo.entities.DepartmentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DepartmentRepo extends JpaRepository<DepartmentEntity, Long> {

}
