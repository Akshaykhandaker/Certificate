package com.example.certificate.service;

import com.example.certificate.entity.Student;
import org.springframework.stereotype.Service;

@Service
public class CertificateService {

    public String buildCertificateHtml(Student student) {
        return """
                <!doctype html>
                <html>
                <head>
                  <meta charset=\"utf-8\" />
                  <title>Certificate</title>
                  <style>
                    @page { size: A4 landscape; margin: 20mm; }
                    body { margin: 0; font-family: 'Times New Roman', serif; background: #f5f0df; }
                    .certificate { width: 100%%; min-height: 100vh; border: 8px solid #8b6f3d; box-sizing: border-box; display: flex; flex-direction: column; justify-content: center; align-items: center; text-align: center; padding: 24px; background: #fffdf6; }
                    .title { font-size: 56px; letter-spacing: 2px; margin: 0; color: #6a4d1f; }
                    .subtitle { font-size: 24px; margin-top: 8px; color: #333; }
                    .name { font-size: 46px; margin: 36px 0 10px; font-weight: bold; color: #1f1f1f; }
                    .body { font-size: 24px; max-width: 80%%; line-height: 1.5; }
                    .footer { width: 82%%; margin-top: 52px; display: flex; justify-content: space-between; align-items: center; font-size: 18px; }
                    .line { border-top: 1px solid #000; width: 240px; padding-top: 8px; }
                    .print-note { margin-top: 22px; font-size: 14px; color: #555; }
                    @media print { .print-note { display: none; } }
                  </style>
                </head>
                <body>
                  <div class=\"certificate\">
                    <h1 class=\"title\">Certificate of Achievement</h1>
                    <p class=\"subtitle\">This certificate is proudly presented to</p>
                    <div class=\"name\">%s</div>
                    <p class=\"body\">For successfully completing <b>%s</b> with dedication and excellence.</p>
                    <div class=\"footer\">
                      <div><div>%s</div><div class=\"line\">Date</div></div>
                      <div><div>%s</div><div class=\"line\">Authorized Signature</div></div>
                    </div>
                    <div class=\"print-note\">Press Ctrl+P to print this certificate.</div>
                  </div>
                </body>
                </html>
                """.formatted(escapeHtml(student.getName()), escapeHtml(student.getCourse()), escapeHtml(student.getIssueDate()), escapeHtml(student.getIssuer()));
    }

    private String escapeHtml(String value) {
        return value.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\"", "&quot;").replace("'", "&#039;");
    }
}
