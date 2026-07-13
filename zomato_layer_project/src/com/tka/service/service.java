package com.tka.service;

import java.util.List;

import com.tka.Dao.dao;
import com.tka.entity.zomato_user;

public class service {
	public List<zomato_user> getAllUser()
	{
		dao obj=new dao();
		List<zomato_user> users=obj.getAllUser();
		return users;
	}
	
}
