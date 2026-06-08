package com.android.systemui.statusbar.chips.call.domain.interactor;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.Logger;
import com.android.systemui.statusbar.phone.ongoingcall.domain.interactor.OngoingCallInteractor;
import com.android.systemui.statusbar.phone.ongoingcall.shared.model.OngoingCallModel;
import java.lang.invoke.VarHandle;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class CallChipInteractor {
    public final Logger logger;
    public final ReadonlyStateFlow ongoingCallState;

    public CallChipInteractor(CoroutineScope coroutineScope, OngoingCallInteractor ongoingCallInteractor, LogBuffer logBuffer) {
        this.logger = new Logger(logBuffer, StringsKt.padEnd$default(20, "CallChip"));
        ReadonlyStateFlow readonlyStateFlow = ongoingCallInteractor.ongoingCallState;
        CallChipInteractor$special$$inlined$map$1 callChipInteractor$special$$inlined$map$1 = new CallChipInteractor$special$$inlined$map$1();
        callChipInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = readonlyStateFlow;
        VarHandle.storeStoreFence();
        this.ongoingCallState = FlowKt.stateIn(FlowKt.onEach(FlowKt.distinctUntilChanged(callChipInteractor$special$$inlined$map$1), new CallChipInteractor$ongoingCallState$2(this, null)), coroutineScope, SharingStarted.Companion.Lazily, OngoingCallModel.NoCall.INSTANCE);
    }
}
