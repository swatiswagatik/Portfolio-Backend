package Service;

import java.util.List;

import Entity.Project;

public interface ProjectService {

    Project save(Project project);

    List<Project> getAll();

    void delete(Long id);
}
