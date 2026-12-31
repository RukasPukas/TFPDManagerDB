package dailyLogItems;

import application.DatabaseConnection;
import application.EnvironmentConfig;
import application.EventListRepository.EventListItem;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

import jakarta.activation.DataHandler;
import jakarta.mail.Authenticator;
import jakarta.mail.Message;
import jakarta.mail.MessagingException;
import jakarta.mail.PasswordAuthentication;
import jakarta.mail.Session;
import jakarta.mail.Transport;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeBodyPart;
import jakarta.mail.internet.MimeMessage;
import jakarta.mail.internet.MimeMultipart;
import jakarta.mail.util.ByteArrayDataSource;

public class DailyLogEmailService
{
    public static void sendDailyLog(DailyLogData log)
            throws SQLException, MessagingException
    {
        List<String> emails = getDailyLogRecipientEmails();

        if (emails.isEmpty())
        {
            throw new MessagingException("No Daily Log recipients configured.");
        }

        String smtpUser = EnvironmentConfig.getSmtpUser();
        String smtpPassword = EnvironmentConfig.getSmtpPassword();

        Properties properties = new Properties();
        properties.put("mail.smtp.auth", "true");
        properties.put("mail.smtp.host", "smtp.gmail.com");
        properties.put("mail.smtp.port", "587");
        properties.put("mail.smtp.starttls.enable", "true");
        properties.put("mail.smtp.starttls.required", "true");
        properties.put("mail.smtp.connectiontimeout", "10000");
        properties.put("mail.smtp.timeout", "10000");
        properties.put("mail.smtp.writetimeout", "10000");

        Session session = Session.getInstance(properties, new Authenticator()
        {
            protected PasswordAuthentication getPasswordAuthentication()
            {
                return new PasswordAuthentication(smtpUser, smtpPassword);
            }
        });

        String date = log.logDate().format(
            DateTimeFormatter.ofPattern("MM-dd-yyyy"));

        StringBuilder workers = new StringBuilder();

        for (ShiftWorkerRecord worker : log.workers())
        {
            workers.append("""
                <tr>
                    <td>%s</td>
                    <td>%s</td>
                    <td>%s</td>
                    <td>%s</td>
                    <td>%s</td>
                </tr>
                """.formatted(
                    escapeHtml(worker.worker()),
                    escapeHtml(worker.workType()),
                    escapeHtml(worker.startTime()),
                    escapeHtml(worker.endTime()),
                    worker.totalHours()
                ));
        }
        
     // ---------------- UPDATED SECTION ----------------
        int emsCount = 0;
        int fireCount = 0;
        int fdAssistCount = 0;

        StringBuilder events = new StringBuilder();

        for (EventListItem event : log.events())
        {
            if ("EMS".equalsIgnoreCase(event.eventType()))
            {
                emsCount++;

                if (hasFDAssist(event.eventId()))
                {
                    fdAssistCount++;
                }
            }
            else if ("FIRE".equalsIgnoreCase(event.eventType()))
            {
                fireCount++;
            }

            String eventInformation = event.toString();
            String callType = getCallType(event);

            if (callType != null && !callType.isBlank())
            {
                eventInformation += " | " + callType;
            }

            events.append("<li>" + escapeHtml(eventInformation) + "</li>");
        }

        if (log.events().isEmpty())
        {
            events.append("<li>No events reported.</li>");
        }

        int totalCalls = emsCount + fireCount;
        // -------------------------------------------------

        String notes = log.notes().isBlank()
            ? "No additional notes."
            : escapeHtml(log.notes()).replace("\n", "<br>");

        MimeMessage message = new MimeMessage(session);
        message.setFrom(new InternetAddress(smtpUser));
        message.setRecipients(Message.RecipientType.BCC,
            InternetAddress.parse(String.join(",", emails), true));
        message.setSubject("TFPD Daily Log | " + date);

        MimeBodyPart htmlPart = new MimeBodyPart();
        htmlPart.setContent("""
            <html>
            <body style="margin:0;padding:30px;background-color:#ebeced;font-family:Arial,sans-serif;">
                <div style="max-width:700px;margin:auto;background-color:white;border-radius:12px;overflow:hidden;box-shadow:0px 2px 8px rgba(0,0,0,0.20);">
                    <div style="background-color:#234C6B;padding:20px;text-align:center;">
                        <h1 style="color:white;margin:0;font-size:24px;">TFPD Manager DB</h1>
                        <p style="color:white;margin-bottom:0;">Daily Log | %s</p>
                    </div>
                    <div style="padding:30px;color:#333333;">
                        <p>Submitted by: <strong>%s</strong></p>

                        <h2 style="color:#234C6B;">Personnel and Hours Worked</h2>
                        <table cellpadding="8" cellspacing="0" style="width:100%%;border-collapse:collapse;background:#ebeced;">
                            <tr style="background:#234C6B;color:white;text-align:left;">
                                <th>Personnel</th>
                                <th>Work Type</th>
                                <th>Start</th>
                                <th>End</th>
                                <th>Hours</th>
                            </tr>
                            %s
                        </table>

                        <h2 style="color:#234C6B;">Events</h2>
						 <div style="background:#ebeced;padding:15px;border-radius:8px;">
						    <strong>Total Calls: %d</strong><br>
						    EMS Calls: %d<br>
						    Fire Calls: %d<br>
						    EMS Calls Requiring FD Assist: %d
						</div>
                        <ul style="padding:20px 35px;background:#ebeced;border-radius:8px;">
                            %s
                        </ul>

                        <h2 style="color:#234C6B;">Daily Notes</h2>
                        <div style="background:#ebeced;border-radius:8px;padding:15px;">
                            %s
                        </div>

                        <p style="margin-top:25px;font-size:13px;color:#666666;">
                            This is an automated message from the TFPD Manager DB.
                        </p>
					                        <!-- ---------------- NEW FOOTER ---------------- -->
					<div style="text-align:center;margin-top:15px;">
					    <img src="cid:lukiSoftLogo" width="100" alt="LukiSoft">
					</div>
					<!-- -------------------------------------------- -->
                    </div>
                </div>
            </body>
            </html>
			""".formatted(date, escapeHtml(log.enteredUsername()),
			        workers.toString(), totalCalls, emsCount,
			        fireCount, fdAssistCount, events.toString(), notes),
			"text/html; charset=UTF-8");
     // ---------------- START NEW CODE ----------------
        MimeBodyPart logoPart = new MimeBodyPart();

        try (InputStream logoStream = DailyLogEmailService.class
        		.getResourceAsStream("/LukiSoftLogo.png"))
        {
            if (logoStream == null)
            {
                throw new MessagingException("LukiSoft logo not found.");
            }

            logoPart.setDataHandler(new DataHandler(
                new ByteArrayDataSource(logoStream, "image/png")));

            logoPart.setHeader("Content-ID", "<lukiSoftLogo>");
            logoPart.setDisposition(MimeBodyPart.INLINE);
        }
        catch (IOException e)
        {
            throw new MessagingException("Unable to load logo.", e);
        }

        MimeMultipart emailContent = new MimeMultipart("related");
        emailContent.addBodyPart(htmlPart);
        emailContent.addBodyPart(logoPart);

        message.setContent(emailContent);
        // ---------------- END NEW CODE ------------------


        Transport.send(message);
        System.out.println("Daily Log email was sent.");
    }
    

    private static boolean hasFDAssist(long eventId)
            throws SQLException
    {
        String sql = "SELECT fdassist FROM ems_runs WHERE event_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql))
        {
            stmt.setLong(1, eventId);

            try (ResultSet rs = stmt.executeQuery())
            {
                if (rs.next())
                {
                    return "YES".equalsIgnoreCase(rs.getString("fdassist"));
                }
            }
        }

        return false;
    }


    private static String getCallType(EventListItem event)
            throws SQLException
    {
        String sql;

        if ("EMS".equalsIgnoreCase(event.eventType()))
        {
            sql = "SELECT callType FROM ems_runs WHERE event_id = ?";
        }
        else if ("FIRE".equalsIgnoreCase(event.eventType()))
        {
            sql = "SELECT disposition AS callType FROM fire_runs WHERE event_id = ?";
        }
        else
        {
            return null;
        }

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql))
        {
            stmt.setLong(1, event.eventId());

            try (ResultSet rs = stmt.executeQuery())
            {
                if (rs.next())
                {
                    return rs.getString("callType");
                }
            }
        }

        return null;
    }


    public static List<String> getDailyLogRecipientEmails() throws SQLException
    {
        String sql = """
            SELECT DISTINCT TRIM(userEmail) AS email
            FROM users
            WHERE dailyLogEmail = TRUE
            AND userEmail IS NOT NULL
            AND TRIM(userEmail) <> ''
            """;

        List<String> emails = new ArrayList<>();

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery())
        {
            while (rs.next())
            {
                emails.add(rs.getString("email"));
            }
        }

        return emails;
    }

    private static String escapeHtml(String text)
    {
        if (text == null) return "";

        return text.replace("&", "&amp;")
                   .replace("<", "&lt;")
                   .replace(">", "&gt;")
                   .replace("\"", "&quot;")
                   .replace("'", "&#39;");
    }
}