package com.android.systemui.screencapture.domain.interactor;

import com.android.systemui.screencapture.common.shared.model.ScreenCaptureType;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenCaptureComponentInteractor$initializeForType$5 implements FlowCollector {
    public /* synthetic */ ScreenCaptureType $type;
    public /* synthetic */ ScreenCaptureComponentInteractor this$0;

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        Object objUpdate;
        return (!((Boolean) obj).booleanValue() && (objUpdate = this.this$0.repository.update(this.$type, new ScreenCaptureComponentInteractor$initializeForType$5$$ExternalSyntheticLambda0(), continuation)) == CoroutineSingletons.COROUTINE_SUSPENDED) ? objUpdate : Unit.INSTANCE;
    }
}
