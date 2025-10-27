package com.alfarays.entity;

import jakarta.persistence.Column;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

/**
 * Represents a base entity class with common audit fields.
 * This class is designed to be extended by other entity classes to provide
 * standard fields for tracking creation and modification information.
 */
@Getter
@Setter
@ToString
@MappedSuperclass
@EntityListeners(AuditingEntityListener.class)
public class BaseEntity {

    /**
     * The date and time when the entity was created.
     */
    @Column(name="created_at", updatable = false)
    @CreatedDate
    private LocalDateTime createAt;

    /**
     * The identifier of the user who created the entity.
     */
    @Column(name="created_by", updatable = false)
    @CreatedBy
    private String createdBy;

    /**
     * The date and time when the entity was last updated.
     */
    @Column(name="updated_at", insertable = false)
    @LastModifiedDate
    private LocalDateTime updatedAt;

    /**
     * The identifier of the user who last updated the entity.
     */
    @Column(name="updated_by", insertable = false)
    @LastModifiedBy
    private String updatedBy;

}
