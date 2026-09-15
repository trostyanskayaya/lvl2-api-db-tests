package db.repositories;

import db.entities.ProjectEntity;

public class ProjectRep extends AbstractRep<ProjectEntity> {
    private static final String NAME_PARAM = "name";

    public ProjectRep() {
        super(ProjectEntity.class);
    }

    public ProjectEntity findByName(String name) {
        return findByField(NAME_PARAM, name);
    }

    public ProjectEntity getOrCreate(ProjectEntity project) {
        project = findByName(project.getName());
        return project != null ? project : save(project);
    }
}
