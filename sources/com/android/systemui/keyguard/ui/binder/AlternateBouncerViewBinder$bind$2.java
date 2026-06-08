package com.android.systemui.keyguard.ui.binder;

import androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.android.systemui.keyguard.ui.viewmodel.AlternateBouncerDependencies;
import com.android.systemui.lifecycle.SysUiViewModelKt;
import com.android.systemui.lifecycle.WindowLifecycleState;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class AlternateBouncerViewBinder$bind$2 extends SuspendLambda implements Function3 {
    final /* synthetic */ AlternateBouncerDependencies $alternateBouncerDependencies;
    final /* synthetic */ ConstraintLayout $view;
    int label;

    /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.AlternateBouncerViewBinder$bind$2$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function3 {
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(3, (Continuation) obj3);
            Unit unit = Unit.INSTANCE;
            anonymousClass2.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlternateBouncerViewBinder$bind$2(ConstraintLayout constraintLayout, AlternateBouncerDependencies alternateBouncerDependencies, Continuation continuation) {
        super(3, continuation);
        this.$view = constraintLayout;
        this.$alternateBouncerDependencies = alternateBouncerDependencies;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        new AlternateBouncerViewBinder$bind$2(this.$view, this.$alternateBouncerDependencies, (Continuation) obj3).invokeSuspend(Unit.INSTANCE);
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
        ConstraintLayout constraintLayout = this.$view;
        WindowLifecycleState windowLifecycleState = WindowLifecycleState.ATTACHED;
        AlternateBouncerDependencies alternateBouncerDependencies = this.$alternateBouncerDependencies;
        AlternateBouncerViewBinder$bind$2$$ExternalSyntheticLambda0 alternateBouncerViewBinder$bind$2$$ExternalSyntheticLambda0 = new AlternateBouncerViewBinder$bind$2$$ExternalSyntheticLambda0();
        alternateBouncerViewBinder$bind$2$$ExternalSyntheticLambda0.f$0 = alternateBouncerDependencies;
        VarHandle.storeStoreFence();
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(3, null);
        this.label = 1;
        SysUiViewModelKt.viewModel(constraintLayout, "AlternateBouncerViewBinderViewModel", windowLifecycleState, alternateBouncerViewBinder$bind$2$$ExternalSyntheticLambda0, anonymousClass2, this);
        return coroutineSingletons;
    }
}
