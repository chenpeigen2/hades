package com.miui.hades.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * link current interface to existing instance
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.CLASS)
public @interface Linker {
}
