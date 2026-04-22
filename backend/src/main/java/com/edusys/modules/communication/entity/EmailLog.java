package com.edusys.modules.communication.entity;

import com.edusys.core.base.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

import java.time.LocalDateTime;

@Entity
@Table(name = "email_logs")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@SQLDelete(sql = "UPDATE email_logs SET deleted_at = CURRENT_TIMESTAMP, is_active = 0 WHERE id = ?")
@Where(clause = "deleted_at IS NULL")
public class EmailLog extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "template_id")
    private EmailTemplate template;

    @Column(name = "sender_email", length = 255)
    private String senderEmail;

    @Column(name = "recipient_email", length = 255)
    private String recipientEmail;

    @Column(length = 500)
    private String subject;

    @Column(name = "body_html", columnDefinition = "NVARCHAR(MAX)")
    private String bodyHtml;

    private Integer status; // 1: SUCCESS, 2: FAILED

    @Column(name = "error_message", columnDefinition = "NVARCHAR(MAX)")
    private String errorMessage;

    @Column(name = "sent_at")
    private LocalDateTime sentAt;
}
