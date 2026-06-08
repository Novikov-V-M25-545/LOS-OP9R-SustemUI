package com.android.systemui.keyboard.shortcut.data.repository;

import java.util.HashMap;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ShortcutHelperCustomizationModeRepository {
    public final StateFlowImpl _isCustomizationModeRequested;
    public final HashMap appShortcutsPreCustomizationStates;
    public final ReadonlyStateFlow isCustomizationModeEnabled;

    public ShortcutHelperCustomizationModeRepository(ShortcutHelperStateRepository shortcutHelperStateRepository, CoroutineScope coroutineScope) {
        Boolean bool = Boolean.FALSE;
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(bool);
        this._isCustomizationModeRequested = stateFlowImplMutableStateFlow;
        this.appShortcutsPreCustomizationStates = new HashMap();
        this.isCustomizationModeEnabled = FlowKt.stateIn(FlowKt.flowCombine(stateFlowImplMutableStateFlow, shortcutHelperStateRepository.state, new ShortcutHelperCustomizationModeRepository$isCustomizationModeEnabled$1(3, null)), coroutineScope, SharingStarted.Companion.Lazily, bool);
    }
}
