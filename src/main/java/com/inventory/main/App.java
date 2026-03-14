package com.inventory.main;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import com.inventory.entity.Product;
import com.inventory.util.HibernateUtil;

public class App {
public static void main(String[] args){

Session session = HibernateUtil.getSessionFactory().openSession();

// Sorting
Query<Product> sort = session.createQuery("FROM Product ORDER BY price ASC", Product.class);
List<Product> list = sort.list();

System.out.println("Sorted Products");

for(Product p:list){
System.out.println(p.getName()+" "+p.getPrice());
}


// Pagination
Query<Product> page = session.createQuery("FROM Product", Product.class);
page.setFirstResult(0);
page.setMaxResults(3);

List<Product> products = page.list();

System.out.println("Pagination Output");

for(Product p:products){
System.out.println(p.getName());
}


// Aggregate Functions

Query<Long> count = session.createQuery("SELECT COUNT(p) FROM Product p", Long.class);
System.out.println("Total Products: "+count.uniqueResult());

Query<Double> avg = session.createQuery("SELECT AVG(price) FROM Product", Double.class);
System.out.println("Average Price: "+avg.uniqueResult());

Query<Double> max = session.createQuery("SELECT MAX(price) FROM Product", Double.class);
System.out.println("Max Price: "+max.uniqueResult());

Query<Double> min = session.createQuery("SELECT MIN(price) FROM Product", Double.class);
System.out.println("Min Price: "+min.uniqueResult());

session.close();
}

}