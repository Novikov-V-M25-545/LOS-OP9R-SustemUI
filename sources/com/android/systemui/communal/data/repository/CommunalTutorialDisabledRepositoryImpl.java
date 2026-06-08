package com.android.systemui.communal.data.repository;

import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.EmptyFlow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CommunalTutorialDisabledRepositoryImpl {
    public final ReadonlyStateFlow tutorialSettingState;

    public CommunalTutorialDisabledRepositoryImpl(CoroutineScope coroutineScope) {
        this.tutorialSettingState = FlowKt.stateIn(EmptyFlow.INSTANCE, coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), 10);
    }
}
