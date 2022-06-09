package com.miui.hades;

import com.miui.hades.expose.ClassInfoLite;
import com.miui.hades.expose.ClassInfoLiteParser;
import com.miui.hades.gradle.utils.LogDiagnose;
import com.miui.hades.jvm.ArchiveInfo;
import com.miui.hades.jvm.ClassInfo;
import com.miui.hades.jvm.Parser;
import org.gradle.api.NonNullApi;
import org.gradle.api.Project;
import org.gradle.api.file.FileCollection;

import java.io.File;
import java.util.List;

@NonNullApi
public class Plugin implements org.gradle.api.Plugin<Project> {
    @Override
    public void apply(Project target) {
        FileCollection registry = target.getConfigurations().create("hiddenApi");
        target.getTasks().register("dumpRegistryClasses", task -> {
            task.setGroup("hidden-api");
            task.doLast(exec -> {
                for (File f : exec.getInputs().getFiles()) {
                    task.getLogger().warn("dump classes in {}", f);
                    ArchiveInfo archive = Parser.INSTANCE.parse(f);
                    for (ClassInfo classInfo : archive.getClasses()) {
                        task.getLogger().warn("{}", classInfo.getInternalName());
                    }
                }
            });
            task.getInputs().files(registry);
        });

        target.getTasks().register("dumpHiddenApiClasses", task -> {
            task.setGroup("hidden-api");
            task.doLast(exec -> {
                for (File f : exec.getInputs().getFiles()) {
                    task.getLogger().warn("dump classes in {}", f);
                    ArchiveInfo archive = Parser.INSTANCE.parse(f);
                    List<ClassInfoLite> classes = ClassInfoLiteParser.INSTANCE.parseHiddenClasses(archive, new LogDiagnose(task.getLogger()));
                    for (ClassInfoLite classInfo : classes) {
                        task.getLogger().warn("{}", classInfo.getHiddenType().getInternalName());
                    }
                }
            });
            task.getInputs().files(registry);
        });
    }
}
