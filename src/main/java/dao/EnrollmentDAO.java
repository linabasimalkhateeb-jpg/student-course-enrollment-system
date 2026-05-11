package dao;

import jakarta.persistence.EntityManager;
import models.Enrollment;
import models.EnrollmentId;

import java.util.List;

public class EnrollmentDAO {

    public boolean addEnrollment(Enrollment enrollment) {
        EntityManager em = JPAUtil.getEntityManager();

        try {
            EnrollmentId id = new EnrollmentId(enrollment.getStudentId(), enrollment.getCourseId());

            if (em.find(Enrollment.class, id) != null) {
                return false;
            }

            em.getTransaction().begin();
            em.persist(enrollment);
            em.getTransaction().commit();
            return true;
        } catch (Exception ex) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            ex.printStackTrace();
            return false;
        } finally {
            em.close();
        }
    }

    public boolean updateEnrollment(Enrollment enrollment) {
        EntityManager em = JPAUtil.getEntityManager();

        try {
            EnrollmentId id = new EnrollmentId(enrollment.getStudentId(), enrollment.getCourseId());
            Enrollment existing = em.find(Enrollment.class, id);

            if (existing == null) {
                return false;
            }

            em.getTransaction().begin();
            existing.setEnrollmentDate(enrollment.getEnrollmentDate());
            em.getTransaction().commit();
            return true;
        } catch (Exception ex) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            ex.printStackTrace();
            return false;
        } finally {
            em.close();
        }
    }

    public boolean deleteEnrollment(int studentId, int courseId) {
        EntityManager em = JPAUtil.getEntityManager();

        try {
            Enrollment enrollment = em.find(Enrollment.class, new EnrollmentId(studentId, courseId));

            if (enrollment == null) {
                return false;
            }

            em.getTransaction().begin();
            em.remove(enrollment);
            em.getTransaction().commit();
            return true;
        } catch (Exception ex) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            ex.printStackTrace();
            return false;
        } finally {
            em.close();
        }
    }

    public List<Enrollment> getAllEnrollments() {
        EntityManager em = JPAUtil.getEntityManager();

        try {
            return em.createQuery("SELECT e FROM Enrollment e", Enrollment.class).getResultList();
        } finally {
            em.close();
        }
    }
}
