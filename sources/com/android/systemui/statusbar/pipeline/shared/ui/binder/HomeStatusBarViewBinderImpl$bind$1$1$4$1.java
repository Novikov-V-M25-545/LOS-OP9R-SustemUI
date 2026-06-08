package com.android.systemui.statusbar.pipeline.shared.ui.binder;

import com.android.systemui.statusbar.pipeline.shared.ui.binder.HomeStatusBarViewBinderImpl$bind$1$1$3$1;
import com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel;
import com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModelImpl;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class HomeStatusBarViewBinderImpl$bind$1$1$4$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ StatusBarVisibilityChangeListener $listener;
    final /* synthetic */ HomeStatusBarViewModel $viewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeStatusBarViewBinderImpl$bind$1$1$4$1(HomeStatusBarViewModel homeStatusBarViewModel, StatusBarVisibilityChangeListener statusBarVisibilityChangeListener, Continuation continuation) {
        super(2, continuation);
        this.$viewModel = homeStatusBarViewModel;
        this.$listener = statusBarVisibilityChangeListener;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new HomeStatusBarViewBinderImpl$bind$1$1$4$1(this.$viewModel, this.$listener, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeStatusBarViewBinderImpl$bind$1$1$4$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        int i2 = 1;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Flow flow = ((HomeStatusBarViewModelImpl) this.$viewModel).transitionFromLockscreenToDreamStartedEvent;
            StatusBarVisibilityChangeListener statusBarVisibilityChangeListener = this.$listener;
            HomeStatusBarViewBinderImpl$bind$1$1$3$1.AnonymousClass1 anonymousClass1 = new HomeStatusBarViewBinderImpl$bind$1$1$3$1.AnonymousClass1(i2);
            anonymousClass1.$listener = statusBarVisibilityChangeListener;
            VarHandle.storeStoreFence();
            this.label = 1;
            if (flow.collect(anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
