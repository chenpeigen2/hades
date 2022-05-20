package com.miui.hades;

import org.gradle.api.NonNullApi;
import org.gradle.api.Project;
import org.gradle.api.file.FileCollection;

import java.io.File;

@NonNullApi
public class Plugin implements org.gradle.api.Plugin<Project> {
    @Override
    public void apply(Project target) {
        FileCollection registry = target.getConfigurations().create("hiddenApi");
        target.getTasks().register("dumpHiddenApiList", task -> {
            task.setGroup("hidden_api");
            task.doLast(exec -> {
                for (File f : exec.getInputs().getFiles()) {
                    HiddenApiList list = HiddenApiList.parse(f);
                }
            });
            task.getInputs().files(registry);
        });
    }
}
