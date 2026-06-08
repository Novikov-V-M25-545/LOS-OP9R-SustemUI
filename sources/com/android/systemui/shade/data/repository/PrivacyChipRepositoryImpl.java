package com.android.systemui.shade.data.repository;

import android.safetycenter.SafetyCenterManager;
import com.android.systemui.privacy.PrivacyConfig;
import com.android.systemui.privacy.PrivacyItemController;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import kotlin.collections.EmptyList;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StartedEagerly;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PrivacyChipRepositoryImpl {
    public final CoroutineDispatcher backgroundDispatcher;
    public final ReadonlyStateFlow isLocationIndicationEnabled;
    public final ReadonlyStateFlow isMicCameraIndicationEnabled;
    public final PrivacyConfig privacyConfig;
    public final PrivacyItemController privacyItemController;
    public final ReadonlyStateFlow privacyItems;
    public final SafetyCenterManager safetyCenterManager;

    public PrivacyChipRepositoryImpl(CoroutineScope coroutineScope, PrivacyConfig privacyConfig, PrivacyItemController privacyItemController, CoroutineDispatcher coroutineDispatcher, SafetyCenterManager safetyCenterManager) {
        this.privacyConfig = privacyConfig;
        this.privacyItemController = privacyItemController;
        this.backgroundDispatcher = coroutineDispatcher;
        this.safetyCenterManager = safetyCenterManager;
        Flow flowConflatedCallbackFlow = FlowConflatedKt.conflatedCallbackFlow(new PrivacyChipRepositoryImpl$privacyItems$1(this, null));
        EmptyList emptyList = EmptyList.INSTANCE;
        StartedEagerly startedEagerly = SharingStarted.Companion.Eagerly;
        this.privacyItems = FlowKt.stateIn(flowConflatedCallbackFlow, coroutineScope, startedEagerly, emptyList);
        this.isMicCameraIndicationEnabled = FlowKt.stateIn(FlowConflatedKt.conflatedCallbackFlow(new PrivacyChipRepositoryImpl$isMicCameraIndicationEnabled$1(this, null)), coroutineScope, startedEagerly, Boolean.valueOf(privacyItemController.privacyConfig.micCameraAvailable));
        Flow flowConflatedCallbackFlow2 = FlowConflatedKt.conflatedCallbackFlow(new PrivacyChipRepositoryImpl$isLocationIndicationEnabled$1(this, null));
        privacyItemController.getLocationAvailable();
        this.isLocationIndicationEnabled = FlowKt.stateIn(flowConflatedCallbackFlow2, coroutineScope, startedEagerly, Boolean.FALSE);
    }
}
