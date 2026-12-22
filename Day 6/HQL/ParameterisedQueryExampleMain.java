package example.hibernate.main;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;

import example.hibernate.bean.HibernateUtils;


public class ParameterisedQueryExampleMain {

    public static void main(String[] args) {

        try (
            SessionFactory factory = HibernateUtils.getSessionFactory();
            Session session = factory.openSession()
        )
        {
            /* String hqlQuery =
                    """
                    select rb.title, rb.price from ReadingBook rb
                    where rb.price between ?1 and ?2


                    """; */


            String hqlQuery =
                    """
                    select rb.title, rb.price from ReadingBook rb
                    where rb.price between :minPrice and :maxPrice

                    """;

            Query<Object[]> qrRef = session.createQuery(hqlQuery, Object[].class);

            /* qrRef.setParameter(1, 500);
               qrRef.setParameter(2, 800); */

            qrRef.setParameter("minPrice", 500);
            qrRef.setParameter("maxPrice", 800);

            List<Object[]> readingBookData = qrRef.list();

            // Using Stream and Lambda Expression
            readingBookData.stream().
            forEach(data -> System.out.println(data[0] + " => " + data[1])

            );
        }
        catch(Exception ex)
        {
            ex.printStackTrace();
        }

    }

}