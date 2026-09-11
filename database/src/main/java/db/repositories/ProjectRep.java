package db.repositories;

import db.HibernateUtil;
import db.entities.ProjectEntity;
import org.hibernate.Session;

public class ProjectRep extends AbstractRep<ProjectEntity> {
    private final String FIND_BY_NAME = "from ProjectEntity where name = :name";

    public ProjectRep() {
        super(ProjectEntity.class);
    }

    public ProjectEntity findByName(String name) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(FIND_BY_NAME, ProjectEntity.class)
                    .setParameter("name", name).uniqueResult();
        }
    }

}
