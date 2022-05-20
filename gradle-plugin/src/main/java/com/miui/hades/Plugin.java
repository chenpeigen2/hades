package com.miui.hades;

import org.gradle.api.NonNullApi;
import org.gradle.api.Project;

@NonNullApi
public class Plugin implements org.gradle.api.Plugin<Project> {
    @Override
    public void apply(Project target) {
        target.getConfigurations().create("hiddenApi");
    }
}
