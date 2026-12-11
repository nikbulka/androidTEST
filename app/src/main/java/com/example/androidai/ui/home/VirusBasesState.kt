package com.example.androidai.ui.home

/** Local demo phases. No network request or real virus database update is made. */
internal enum class VirusBasesState {
    Current,
    UpdatingToStale,
    Stale,
    UpdatingToCurrent;

    val isUpdating: Boolean
        get() = this == UpdatingToStale || this == UpdatingToCurrent

    val showsError: Boolean
        get() = this == Stale || this == UpdatingToCurrent
}

internal const val VIRUS_BASES_UPDATE_DURATION_MS = 15_000L
