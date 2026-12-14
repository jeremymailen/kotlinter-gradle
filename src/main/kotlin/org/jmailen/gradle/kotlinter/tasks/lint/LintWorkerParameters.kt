package org.jmailen.gradle.kotlinter.tasks.lint

import org.gradle.api.file.ConfigurableFileCollection
import org.gradle.api.file.RegularFileProperty
import org.gradle.api.provider.MapProperty
import org.gradle.api.provider.Property
import org.gradle.workers.WorkParameters
import java.io.File

interface LintWorkerParameters : WorkParameters {
    val name: Property<String>
    val allowLegacyRules: Property<Boolean>
    val changedEditorConfigFiles: ConfigurableFileCollection
    val files: ConfigurableFileCollection
    val projectDirectory: RegularFileProperty
    val reporters: MapProperty<String, File>
}
