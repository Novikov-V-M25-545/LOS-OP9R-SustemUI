package com.android.systemui.statusbar.pipeline.shared.ui.composable;

import androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0;
import com.android.systemui.lifecycle.SysUiViewModelKt;
import com.android.systemui.lifecycle.WindowLifecycleState;
import com.android.systemui.statusbar.phone.PhoneStatusBarView;
import com.android.systemui.statusbar.ui.viewmodel.StatusBarRegionSamplingViewModel;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class StatusBarRootKt$bindRegionSamplingViewModel$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ int $displayId;
    final /* synthetic */ PhoneStatusBarView $phoneStatusBarView;
    final /* synthetic */ StatusBarRegionSamplingViewModel.Factory $statusBarRegionSamplingViewModelFactory;
    int label;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.shared.ui.composable.StatusBarRootKt$bindRegionSamplingViewModel$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function3 {
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            new AnonymousClass2(3, (Continuation) obj3).invokeSuspend(Unit.INSTANCE);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                throw AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0.m(obj);
            }
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            DelayKt.awaitCancellation(this);
            return coroutineSingletons;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StatusBarRootKt$bindRegionSamplingViewModel$1(PhoneStatusBarView phoneStatusBarView, StatusBarRegionSamplingViewModel.Factory factory, int i, Continuation continuation) {
        super(3, continuation);
        this.$phoneStatusBarView = phoneStatusBarView;
        this.$statusBarRegionSamplingViewModelFactory = factory;
        this.$displayId = i;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        new StatusBarRootKt$bindRegionSamplingViewModel$1(this.$phoneStatusBarView, this.$statusBarRegionSamplingViewModelFactory, this.$displayId, (Continuation) obj3).invokeSuspend(Unit.INSTANCE);
        return CoroutineSingletons.COROUTINE_SUSPENDED;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            throw AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0.m(obj);
        }
        ResultKt.throwOnFailure(obj);
        PhoneStatusBarView phoneStatusBarView = this.$phoneStatusBarView;
        WindowLifecycleState windowLifecycleState = WindowLifecycleState.ATTACHED;
        StatusBarRegionSamplingViewModel.Factory factory = this.$statusBarRegionSamplingViewModelFactory;
        int i2 = this.$displayId;
        StatusBarRootKt$bindRegionSamplingViewModel$1$$ExternalSyntheticLambda0 statusBarRootKt$bindRegionSamplingViewModel$1$$ExternalSyntheticLambda0 = new StatusBarRootKt$bindRegionSamplingViewModel$1$$ExternalSyntheticLambda0();
        statusBarRootKt$bindRegionSamplingViewModel$1$$ExternalSyntheticLambda0.f$0 = factory;
        statusBarRootKt$bindRegionSamplingViewModel$1$$ExternalSyntheticLambda0.f$1 = i2;
        statusBarRootKt$bindRegionSamplingViewModel$1$$ExternalSyntheticLambda0.f$2 = phoneStatusBarView;
        VarHandle.storeStoreFence();
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(3, null);
        this.label = 1;
        SysUiViewModelKt.viewModel(phoneStatusBarView, "StatusBarRegionSamplingViewModel", windowLifecycleState, statusBarRootKt$bindRegionSamplingViewModel$1$$ExternalSyntheticLambda0, anonymousClass2, this);
        return coroutineSingletons;
    }
}
