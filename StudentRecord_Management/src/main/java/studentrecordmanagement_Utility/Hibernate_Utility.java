
package studentrecordmanagement_Utility;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class Hibernate_Utility {
	private static SessionFactory sessionfactory;
	private Hibernate_Utility() {
		
	}
		public static SessionFactory getsessionfactory () {
			if (sessionfactory==null) {
				sessionfactory=new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
			}
			return sessionfactory;
			
		
	}

}
