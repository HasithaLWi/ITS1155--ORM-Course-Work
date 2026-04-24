package com.serenity.dao;

import com.serenity.entity.User;
import com.serenity.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.query.Query;

public class UserDao extends GenericDao<User> {

    public UserDao() {
        super(User.class);
    }

    public User findByUsername(String username) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "FROM User u WHERE u.username = :username";
            Query<User> query = session.createQuery(hql, User.class);
            query.setParameter("username", username);
            return query.uniqueResult();
        }
    }
}
