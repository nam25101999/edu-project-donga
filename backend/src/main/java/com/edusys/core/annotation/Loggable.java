package com.edusys.core.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Annotation to mark methods for automated system logging.
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface Loggable {
    /**
     * The action title (e.g., "Tạo mới ngành học")
     */
    String value() default "";

    /**
     * The action type (CREATE, UPDATE, DELETE, etc.)
     */
    String action() default "";

    /**
     * The entity name involved in the action
     */
    String entity() default "";
}
