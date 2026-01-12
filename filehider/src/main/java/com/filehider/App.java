package com.filehider;

import com.filehider.views.Welcome;


public class App 
{
    public static void main( String[] args ){
    	Welcome w = new Welcome();
    	do {
    		w.welcomeScreen();
    	}while(true);
    }
}
