package com.android.systemui.statusbar.ui.viewmodel;

import androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0;
import com.android.systemui.kairos.BuildScopeKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class StatusBarRegionSamplingViewModel$_startSideBounds$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ StatusBarRegionSamplingViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StatusBarRegionSamplingViewModel$_startSideBounds$1(StatusBarRegionSamplingViewModel statusBarRegionSamplingViewModel, Continuation continuation) {
        super(2, continuation);
        this.this$0 = statusBarRegionSamplingViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        StatusBarRegionSamplingViewModel$_startSideBounds$1 statusBarRegionSamplingViewModel$_startSideBounds$1 = new StatusBarRegionSamplingViewModel$_startSideBounds$1(this.this$0, continuation);
        statusBarRegionSamplingViewModel$_startSideBounds$1.L$0 = obj;
        return statusBarRegionSamplingViewModel$_startSideBounds$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((StatusBarRegionSamplingViewModel$_startSideBounds$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        return CoroutineSingletons.COROUTINE_SUSPENDED;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        int i2 = 1;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            throw AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0.m(obj);
        }
        ResultKt.throwOnFailure(obj);
        StatusBarRegionSamplingViewModel statusBarRegionSamplingViewModel = this.this$0;
        StatusBarRegionSamplingViewModel$_endSideBounds$1$layoutListener$1 statusBarRegionSamplingViewModel$_endSideBounds$1$layoutListener$1 = new StatusBarRegionSamplingViewModel$_endSideBounds$1$layoutListener$1(i2);
        statusBarRegionSamplingViewModel$_endSideBounds$1$layoutListener$1.$$this$conflatedCallbackFlow = producerScope;
        statusBarRegionSamplingViewModel$_endSideBounds$1$layoutListener$1.this$0 = statusBarRegionSamplingViewModel;
        VarHandle.storeStoreFence();
        statusBarRegionSamplingViewModel.startSideContainerView.addOnLayoutChangeListener(statusBarRegionSamplingViewModel$_endSideBounds$1$layoutListener$1);
        StatusBarRegionSamplingViewModel statusBarRegionSamplingViewModel2 = this.this$0;
        StatusBarRegionSamplingViewModel$_endSideBounds$1$$ExternalSyntheticLambda0 statusBarRegionSamplingViewModel$_endSideBounds$1$$ExternalSyntheticLambda0 = new StatusBarRegionSamplingViewModel$_endSideBounds$1$$ExternalSyntheticLambda0(i2);
        statusBarRegionSamplingViewModel$_endSideBounds$1$$ExternalSyntheticLambda0.f$0 = statusBarRegionSamplingViewModel2;
        statusBarRegionSamplingViewModel$_endSideBounds$1$$ExternalSyntheticLambda0.f$1 = statusBarRegionSamplingViewModel$_endSideBounds$1$layoutListener$1;
        VarHandle.storeStoreFence();
        this.L$0 = null;
        this.L$1 = null;
        this.label = 1;
        BuildScopeKt.awaitClose(statusBarRegionSamplingViewModel$_endSideBounds$1$$ExternalSyntheticLambda0, this);
        return coroutineSingletons;
    }
}
