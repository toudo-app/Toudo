package com.toudo.core.domain.model

enum class Sex(val value: String){

    MALE(BackendConstants.SEX_MALE),
    FEMALE(BackendConstants.SEX_FEMALE);

    companion object {
        fun fromValue(value: String): Sex = when(value) {
            BackendConstants.SEX_MALE      -> MALE
            BackendConstants.SEX_FEMALE    -> FEMALE
            "male"                         -> MALE
            "female"                       -> FEMALE
            else                        -> throw IllegalArgumentException()
        }
    }
}