package Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import Entity.Project;
import Service.ProjectService;

@RestController
@RequestMapping("/admin/projects")
@CrossOrigin
public class Admin {

    @Autowired
    private ProjectService service;

    @PostMapping
    public Project addProject(@RequestBody Project project) {
        return service.save(project);
    }

    @DeleteMapping("/{id}")
    public void deleteProject(@PathVariable Long id) {
        service.delete(id);
    }
}
