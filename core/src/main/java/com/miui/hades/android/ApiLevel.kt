package com.miui.hades.android

enum class ApiLevel(val level: String) {
    LO_PRIO("lo-prio"),
    REMOVED("removed"),
    SDK("sdk"),
    UNSUPPORTED("unsupported"),
    BLOCKED("blocked"),
    MAX_TARGET_O("max-target-o"),
    MAX_TARGET_P("max-target-p"),
    MAX_TARGET_Q("max-target-q"),
    MAX_TARGET_R("max-target-r"),
    MAX_TARGET_S("max-target-s"),
    CORE_PLATFORM_API("core-platform-api"),
    PUBLIC_API("public-api"),
    SYSTEM_API("system-api"),
    TEST_API("test-api");

    companion object {
        fun from(type: String?): ApiLevel? = values().find { it.level == type }
    }
}