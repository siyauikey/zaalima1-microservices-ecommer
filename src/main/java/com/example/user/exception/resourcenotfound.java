package com.example.user.exception;

public class resourcenotfound extends RuntimeException 
{
	public resourcenotfound()
	{
		super("resource not found");
	}
	public resourcenotfound(String mesg)
	{
		super(mesg);
	}

}
