package com.tka.controller;

import java.util.List;

import com.tka.Dao.dao;
import com.tka.entity.zomato_user;
import com.tka.service.service;

public class contriller {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
			service obj=new service();
			List<zomato_user> users=obj.getAllUser();
		System.out.println("All List");
		System.out.println(users);
		
		System.out.println("name of all user");
        for(zomato_user u_name:users)
        {
		System.out.println("name:- "+u_name.getUname());
        }
	}

}
