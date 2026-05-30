package Homework2.demo.controller;

import Homework2.demo.dto.DepartmentDto;
import Homework2.demo.entities.DepartmentEntity;
import Homework2.demo.repositories.DepartmentRepo;
import org.springframework.web.bind.annotation.*;

import java.sql.Timestamp;
import java.util.List;


@RestController
@RequestMapping(path="/department")
public class DepartMentController {

    private DepartmentRepo departmentRepo;
    public DepartMentController(DepartmentRepo departmentRepo) {
        this.departmentRepo = departmentRepo;
    }
@GetMapping("/{departmentId}")
public DepartmentEntity GetDepartmentData(@PathVariable Long departmentId)
{
    //return new DepartmentDto("CSE",departmentId,true,new Timestamp(System.currentTimeMillis()));
    return departmentRepo.findById(departmentId).orElse(null);

}
@GetMapping
    public List<DepartmentEntity> getalldepartment(@RequestParam(required = false) String title,
                                   @RequestParam(required = false) Long id)
{
    return departmentRepo.findAll();
}
@PostMapping
    public DepartmentEntity createDepartment(@RequestBody DepartmentEntity department)
{
    return departmentRepo.save(department);
}
}
