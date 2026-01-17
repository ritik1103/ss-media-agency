package com.ss.media.util;

import com.ss.media.model.Booking;

public class EmailTemplates {

    public static String bookingConfirmation(Booking booking) {
        return """
        <!DOCTYPE html>
        <html>
        <head>
            <style>
                body {
                    font-family: Arial, sans-serif;
                    background-color: #f4f6f8;
                    padding: 20px;
                }
                .container {
                    max-width: 600px;
                    background: #ffffff;
                    margin: auto;
                    padding: 20px;
                    border-radius: 8px;
                }
                .header {
                    background: #2563eb;
                    color: #ffffff;
                    padding: 15px;
                    text-align: center;
                    border-radius: 8px 8px 0 0;
                }
                .content {
                    padding: 20px;
                    color: #333;
                }
                .box {
                    background: #f1f5f9;
                    padding: 15px;
                    border-radius: 6px;
                    margin-top: 10px;
                }
                .footer {
                    text-align: center;
                    font-size: 12px;
                    color: #777;
                    margin-top: 20px;
                }
            </style>
        </head>

        <body>
            <div class="container">
              
                <div class="header">
                    <h2>S&S Media Agency</h2>
                    <p>Booking Confirmation</p>
                </div>

                <div class="content">
                    <p>Hi <strong>%s</strong>,</p>

                    <p>Thank you for booking with <strong>S&S Media Agency</strong>.
                    Your session has been successfully received.</p>

                    <div class="box">
                        <p><strong>📅 Date:</strong> %s</p>
                        <p><strong>⏰ Time:</strong> %s</p>
                        <p><strong>🎬 Service:</strong> %s</p>
                        <p><strong>📞 Phone:</strong> %s</p>
                    </div>

                    <p>Our team will contact you shortly.</p>

                    <p>Regards,<br/>
                    <strong>S&S Media Agency</strong></p>
                </div>

                <div class="footer">
                    © 2025 S&S Media Agency. All rights reserved.
                </div>
            </div>
        </body>
        </html>
        """.formatted(
                booking.getName(),
                booking.getSelectedDate(),
                booking.getSelectedTime(),
                booking.getServiceType(),
                booking.getPhone()
        );
    }
}
