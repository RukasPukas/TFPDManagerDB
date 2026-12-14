package events;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

import application.DatabaseConnection;
import application.EnvironmentConfig;
import jakarta.mail.Authenticator;
import jakarta.mail.Message;
import jakarta.mail.MessagingException;
import jakarta.mail.PasswordAuthentication;
import jakarta.mail.Session;
import jakarta.mail.Transport;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;

public class GearWashEmailService 
{
	GearWashEmailService(String enteredUsername, String gearWashReasonToReturn, String gearWashDescriptionToReturn) throws MessagingException, SQLException
	{
		String smtpUser = EnvironmentConfig.getSmtpUser();
        String smtpPassword = EnvironmentConfig.getSmtpPassword();
        List<String> emailsToReceive = getGearWashRecipientEmails();
        
        Properties properties = new Properties();
        properties.put("mail.smtp.auth", "true");
        properties.put("mail.smtp.host","smtp.gmail.com");
        properties.put("mail.smtp.port","587");
        properties.put("mail.smtp.starttls.enable", "true");
        properties.put("mail.smtp.starttls.required","true");
    	properties.put("mail.smtp.connectiontimeout","10000");
    	properties.put("mail.smtp.timeout","10000");
    	properties.put("mail.smtp.writetimeout","10000");

        Session session = Session.getInstance(properties, new Authenticator() 
        {
            protected PasswordAuthentication getPasswordAuthentication() 
            {
                return new PasswordAuthentication(smtpUser, smtpPassword);
            }
        });

        MimeMessage message = new MimeMessage(session);
        message.setFrom(new InternetAddress(smtpUser));
        if (emailsToReceive.isEmpty()) {
            System.out.println("No gear wash recipients configured; email not sent.");
            return;
        }

        message.setRecipients(Message.RecipientType.BCC,InternetAddress.parse(String.join(",", emailsToReceive), true));
        message.setSubject("New Turnout Gear Notification From: " + enteredUsername);
        message.setContent(
                """
                <html>
                <body style="margin: 0; padding: 30px; background-color: #ebeced; font-family: Arial, sans-serif;">

                    <div style="max-width: 600px; margin: auto; background-color: white; border-radius: 12px; overflow: hidden; box-shadow: 0px 2px 8px rgba(0,0,0,0.20);">

                        <div style="background-color: #234C6B;padding: 20px; text-align: center;">
                           
                             <h1 style="color: white; margin: 0; font-size: 24px;">
                                TFPD Manager DB Gear Notification
                            </h1>
                        </div>

                        <div style="padding: 30px; color: #333333;">

                            <h2 style="color: #234C6B;"></h2>
        					 %s
                            <p> has sent you a new turnout gear notifiacation as follows: </p>

                            <p></p>
                            <div style="background-color: #ebeced; border-radius: 8px; padding: 15px; text-align: center; font-size: 20px; font-weight: bold; color: #234C6B;">
                            %s
                            </div>

                            <p style="
                                margin-top: 25px;
                                font-size: 13px;
                                color: #666666;
                            ">
                                This is an automated message from 
                                TFPD Manager DB.
                            </p>

                        </div>

                    </div>

                </body>
                </html>
                """.formatted(enteredUsername, gearWashDescriptionToReturn),

                "text/html; charset=UTF-8"
        );

        Transport.send(message);
        System.out.println("Turnout Gear Email was sent");
	}
	
	
	public static List<String> getGearWashRecipientEmails() throws SQLException {
	    String sql = """
	        SELECT DISTINCT TRIM(userEmail) AS email
	        FROM users
	        WHERE gearWashEmail = TRUE
	          AND userEmail IS NOT NULL
	          AND TRIM(userEmail) <> ''
	        """;

	    List<String> emails = new ArrayList<>();

	    try (Connection conn = DatabaseConnection.getConnection();
	         PreparedStatement stmt = conn.prepareStatement(sql);
	         ResultSet rs = stmt.executeQuery()) {
	        while (rs.next()) {
	            emails.add(rs.getString("email"));
	        }
	    }

	    return emails;
	}
}
