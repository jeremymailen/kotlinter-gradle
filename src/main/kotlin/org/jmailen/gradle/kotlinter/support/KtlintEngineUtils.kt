package org.jmailen.gradle.kotlinter.support

import io.github.ktlint.core.rule.engine.api.KtLintRuleEngine
import org.gradle.api.file.ConfigurableFileCollection
import org.gradle.api.logging.Logger
import java.io.File

private val engineWithoutLegacyRules by lazy {
    KtLintRuleEngine(ruleProviders = resolveRuleProviders(defaultRuleSetProviders, legacyRuleSetProviders, allowLegacyRules = false))
}

private val engineWithLegacyRules by lazy {
    KtLintRuleEngine(ruleProviders = resolveRuleProviders(defaultRuleSetProviders, legacyRuleSetProviders, allowLegacyRules = true))
}

internal fun ktlintEngine(allowLegacyRules: Boolean): KtLintRuleEngine =
    if (allowLegacyRules) engineWithLegacyRules else engineWithoutLegacyRules

internal fun resetEditorconfigCacheIfNeeded(
    changedEditorconfigFiles: ConfigurableFileCollection,
    logger: Logger,
    allowLegacyRules: Boolean,
) {
    val changedFiles = changedEditorconfigFiles.files
    if (changedFiles.any()) {
        logger.info("Editorconfig changed, resetting KtLint caches")
        changedFiles.map(File::toPath).forEach {
            ktlintEngine(allowLegacyRules).reloadEditorConfigFile(it)
        }
    }
}
