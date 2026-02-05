package Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import Entity.Project;
import Service.ProjectService;

@RestController
@RequestMapping("/api/projects")
@CrossOrigin
public class Client {

    @Autowired
    private ProjectService service;

    @GetMapping
    public List<Project> getProjects() {
        return service.getAll();
    }
}
