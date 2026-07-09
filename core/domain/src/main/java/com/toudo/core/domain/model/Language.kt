package com.toudo.core.domain.model

// TODO: Revisit, refine, and adjust
// TODO: in strict clean architecture, domain layer should be 100% pure kotlin and have zero
//       dependencies on android frameworks. also shouldnt depend on network constants. that should
//       be handled in data layer usually inside repository implementation right before sending data
//       up to domain layer. implement mapper function in core:ui
enum class Language(val value: String) {
    //TODO: complete list of languages
    LANG_ENGLISH(BackendConstants.LANG_ENGLISH),
    LANG_FRENCH(BackendConstants.LANG_FRENCH),
    LANG_SPANISH(BackendConstants.LANG_SPANISH);

    companion object {
        fun fromValue(value: String): Language = when(value) {
            BackendConstants.LANG_ENGLISH      ->  LANG_ENGLISH
            BackendConstants.LANG_FRENCH       ->  LANG_FRENCH
            BackendConstants.LANG_SPANISH      ->  LANG_SPANISH
            else                            ->  throw IllegalArgumentException()
        }
    }
}