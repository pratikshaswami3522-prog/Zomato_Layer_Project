package com.tka.Dao;
import java.util.ArrayList;
import java.util.List;

import com.tka.entity.*;
public class dao {

	public List<zomato_user> getAllUser()
	{
		List<zomato_user> users=new ArrayList<>();
		users.add(new zomato_user(101,"pratiksa swami","pratiksha@gmail.com"));
		users.add(new zomato_user(102,"jay","jay@gmail.com"));
		users.add(new zomato_user(103,"john","john@gmail.com"));
		users.add(new zomato_user(104,"mona","mona@gmail.com"));
		users.add(new zomato_user(105,"sona","sona@gmail.com"));
		users.add(new zomato_user(106,"vina","vina@gmail.com"));
		return users;
	}
	
}
