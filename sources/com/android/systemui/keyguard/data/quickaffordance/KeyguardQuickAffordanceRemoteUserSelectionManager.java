package com.android.systemui.keyguard.data.quickaffordance;

import android.os.UserHandle;
import com.android.app.tracing.FlowTracing;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.shared.customization.data.content.CustomizationProviderClient;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StartedEagerly;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardQuickAffordanceRemoteUserSelectionManager implements KeyguardQuickAffordanceSelectionManager {
    public final ReadonlyStateFlow _selections;
    public final KeyguardQuickAffordanceProviderClientFactoryImpl clientFactory;
    public final ReadonlyStateFlow clientOrNull;
    public final CoroutineScope scope;
    public final ReadonlyStateFlow selections;
    public final UserHandle userHandle;
    public final FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 userId;
    public final UserTracker userTracker;

    public KeyguardQuickAffordanceRemoteUserSelectionManager(CoroutineScope coroutineScope, UserTracker userTracker, KeyguardQuickAffordanceProviderClientFactoryImpl keyguardQuickAffordanceProviderClientFactoryImpl, UserHandle userHandle) {
        this.scope = coroutineScope;
        this.userTracker = userTracker;
        this.clientFactory = keyguardQuickAffordanceProviderClientFactoryImpl;
        this.userHandle = userHandle;
        FlowTracing flowTracing = FlowTracing.INSTANCE;
        FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 flowKt__TransformKt$onEach$$inlined$unsafeTransform$1TracedConflatedCallbackFlow = FlowTracing.tracedConflatedCallbackFlow("userId", new KeyguardQuickAffordanceRemoteUserSelectionManager$userId$1(this, null));
        this.userId = flowKt__TransformKt$onEach$$inlined$unsafeTransform$1TracedConflatedCallbackFlow;
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(flowKt__TransformKt$onEach$$inlined$unsafeTransform$1TracedConflatedCallbackFlow);
        KeyguardQuickAffordanceRemoteUserSelectionManager$special$$inlined$map$1 keyguardQuickAffordanceRemoteUserSelectionManager$special$$inlined$map$1 = new KeyguardQuickAffordanceRemoteUserSelectionManager$special$$inlined$map$1();
        keyguardQuickAffordanceRemoteUserSelectionManager$special$$inlined$map$1.$this_unsafeTransform$inlined = flowDistinctUntilChanged;
        keyguardQuickAffordanceRemoteUserSelectionManager$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        StartedEagerly startedEagerly = SharingStarted.Companion.Eagerly;
        ReadonlyStateFlow readonlyStateFlowStateIn = FlowKt.stateIn(keyguardQuickAffordanceRemoteUserSelectionManager$special$$inlined$map$1, coroutineScope, startedEagerly, null);
        this.clientOrNull = readonlyStateFlowStateIn;
        ReadonlyStateFlow readonlyStateFlowStateIn2 = FlowKt.stateIn(FlowKt.transformLatest(readonlyStateFlowStateIn, new KeyguardQuickAffordanceRemoteUserSelectionManager$special$$inlined$flatMapLatest$1(3, null)), coroutineScope, startedEagerly, MapsKt.emptyMap());
        this._selections = readonlyStateFlowStateIn2;
        this.selections = readonlyStateFlowStateIn2;
    }

    @Override // com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceSelectionManager
    /* JADX INFO: renamed from: getSelections */
    public final Flow mo2318getSelections() {
        return this.selections;
    }

    @Override // com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceSelectionManager
    public final void setSelections(String str, List list) {
        CustomizationProviderClient customizationProviderClient = (CustomizationProviderClient) this.clientOrNull.$$delegate_0.getValue();
        if (customizationProviderClient != null) {
            CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new KeyguardQuickAffordanceRemoteUserSelectionManager$setSelections$1$1(customizationProviderClient, str, list, null), 7);
        }
    }

    @Override // com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceSelectionManager
    public final Map getSelections() {
        return (Map) this._selections.$$delegate_0.getValue();
    }
}
