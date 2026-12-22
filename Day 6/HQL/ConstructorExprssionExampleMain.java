package example.hibernate.main;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;

import example.hibernate.bean.HibernateUtils;
import example.hibernate.bean.PlayerAndTeam;


public class ConstructorExprssionExampleMain {

    public static void main(String[] args) {

        try (
            SessionFactory factory = HibernateUtils.getSessionFactory();
            Session session = factory.openSession()

        )

        {

            String hqlQuery = """

                    select new example.hibernate.bean.PlayerAndTeam(cp.name, ct.name)

                    from

                    CricketTeam ct

                    inner join

                    ct.players cp

                    """;

            Query<PlayerAndTeam> qrRef =
                session.createQuery(hqlQuery, PlayerAndTeam.class);

            List<PlayerAndTeam> data = qrRef.list();

            data.stream().forEach(
                val -> System.out.println(
                    val.playerName() + " => " + val.teamName()
                ));

        }

        catch(Exception ex)

        {

            ex.printStackTrace();

        }

    }

}