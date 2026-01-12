package com.filehider.service;


import java.util.Properties;

import javax.mail.Authenticator;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import javax.mail.PasswordAuthentication;

public class SendOTPService {

    public static void sendOTP(String email, String genOTP) {

//        String from = "luckylilhore1@gmail.com";
//        String appPassword = "gnia qqik utpz ijnu";   // Use App Password ONLY

//        Properties props = new Properties();
//        props.put("mail.smtp.host", "smtp.gmail.com");
//        props.put("mail.smtp.port", "587");
//        props.put("mail.smtp.auth", "true");
//        props.put("mail.smtp.starttls.enable", "true");
//
//        Session session = Session.getInstance(props, new Authenticator() {
//            @Override
//            protected PasswordAuthentication getPasswordAuthentication() {
//                return new PasswordAuthentication(from, appPassword);
//            }
//        });
//
//        try {
//            MimeMessage msg = new MimeMessage(session);
//            msg.setFrom(new InternetAddress(from));
//            msg.addRecipients(Message.RecipientType.TO, String.valueOf(new InternetAddress(from)));
//            msg.setSubject("File Enc ka OTP");
//            msg.setText("Your One time Password for File Enc app is " + genOTP);
//
//            Transport.send(msg);
//
//            System.out.println("Sent message successfully...");
//        } catch (MessagingException e) {
//            e.printStackTrace();
//        }
    	
    	String to = email;
    	System.out.println(genOTP);


        String host = "smtp.gmail.com";

        
        String from = "luckylilhore1@gmail.com";
        String pass = "gnia qqik utpz ijnu"; 

        Properties properties = System.getProperties();

        properties.put("mail.smtp.host", host);
        properties.put("mail.smtp.port", "587");
        properties.put("mail.smtp.ssl.enable", "true");
        properties.put("mail.smtp.starttls.enable", "true");
        properties.put("mail.smtp.auth", "true");


        Session session = Session.getInstance(properties, new javax.mail.Authenticator() {
            protected javax.mail.PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(from, pass);
            }
        });

        session.setDebug(true);

        try {
            MimeMessage message = new MimeMessage(session);

            message.setFrom(new InternetAddress(from));

            message.addRecipients(Message.RecipientType.TO, String.valueOf(new InternetAddress(from)));

            message.setSubject("File enc ka OTP");

            message.setText("Your one time OTP for file encryption is : " + genOTP);

            System.out.println("sending...");

            Transport.send(message);

            System.out.println("Message sent successfully....");

        }catch (MessagingException e){
            e.printStackTrace();
        }
    }
}
