package com.tnsif.springcoreexample;
	public class Student {

	    private int Sid;
	    private String Sname;
	    private String city;

	    public Student() {
	        System.out.println("Default constructor has been called");
	    }

	    public int getSid() {
	        return Sid;
	    }

	    public void setSid(int sid) {
	        Sid = sid;
	    }

	    public String getSname() {
	        return Sname;
	    }

	    public void setSname(String sname) {
	        Sname = sname;
	    }

	    public String getCity() {
	        return city;
	    }

	    public void setCity(String city) {
	        this.city = city;
	    }

	    @Override
	    public String toString() {
	        return "Student [sid=" + Sid + ", sname=" + Sname + ", scity=" + city + "]";
	    }
	}

