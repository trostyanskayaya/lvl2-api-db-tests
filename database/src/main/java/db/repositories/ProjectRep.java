package db.repositories;

import db.HibernateUtil;
import db.entities.AuthorEntity;
import db.entities.ProjectEntity;
import org.hibernate.Session;

public class ProjectRep extends AbstractRep<ProjectEntity> {
    public ProjectRep() {
        super(ProjectEntity.class);
    }

    public ProjectEntity findByName(String name) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from ProjectEntity where name = :name", ProjectEntity.class)
                    .setParameter("name", name).uniqueResult();
        }
    }

}
