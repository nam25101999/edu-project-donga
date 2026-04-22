package com.edusys.modules.communication.entity;

import com.edusys.core.base.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

import java.time.LocalDateTime;

@Entity
@Table(name = "email_queue")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@SQLDelete(sql = "UPDATE email_queue SET deleted_at = CURRENT_TIMESTAMP, is_active = 0 WHERE id = ?")
@Where(clause = "deleted_at IS NULL")
public class EmailQueue extends BaseEntity {

    @Column(name = "recipient_email", nullable = false, length = 255)
    private String recipientEmail;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "template_id")
    private EmailTemplate template;

    @Column(nullable = false)
    private Integer status; // 0: PENDING, 1: SENT, 2: FAILED

    @Column(name = "retry_count")
    private Integer retryCount;

    @Column(name = "scheduled_at")
    private LocalDateTime scheduledAt;
}
