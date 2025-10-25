package com.mycompany.doanjava.util;

import jakarta.mail.*;
import jakarta.mail.internet.*;
import java.util.Properties;

public class EmailUtil {

    public static boolean sendOTP(String toEmail, String otpCode) {
        final String fromEmail = "fvgfv123nam@gmail.com";
        final String password = "zvso cptf clwk xhck"; 

        Properties props = new Properties();
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");

        Session session = Session.getInstance(props, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(fromEmail, password);
            }
        });

        try {
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(fromEmail, "Phòng Khám"));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(toEmail));
            message.setSubject("Mã OTP đăng ký tài khoản");
            message.setText("Mã OTP của bạn là: " + otpCode + "\nHãy nhập mã này để hoàn tất đăng ký.");

            Transport.send(message);
            System.out.println("OTP đã được gửi tới " + toEmail);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
