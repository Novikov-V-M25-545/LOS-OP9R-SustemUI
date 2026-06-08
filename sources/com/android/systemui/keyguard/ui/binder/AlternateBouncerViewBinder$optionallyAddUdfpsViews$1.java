package com.android.systemui.keyguard.ui.binder;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.keyguard.ui.binder.AlternateBouncerViewBinder$bind$1;
import com.android.systemui.keyguard.ui.viewmodel.AlternateBouncerUdfpsIconViewModel;
import com.android.systemui.log.TouchHandlingViewLogger;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class AlternateBouncerViewBinder$optionallyAddUdfpsViews$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ TouchHandlingViewLogger $logger;
    final /* synthetic */ Lazy $udfpsA11yOverlayViewModel;
    final /* synthetic */ AlternateBouncerUdfpsIconViewModel $udfpsIconViewModel;
    final /* synthetic */ ConstraintLayout $view;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.AlternateBouncerViewBinder$optionallyAddUdfpsViews$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ TouchHandlingViewLogger $logger;
        final /* synthetic */ Lazy $udfpsA11yOverlayViewModel;
        final /* synthetic */ AlternateBouncerUdfpsIconViewModel $udfpsIconViewModel;
        final /* synthetic */ ConstraintLayout $view;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.AlternateBouncerViewBinder$optionallyAddUdfpsViews$1$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C01661 extends SuspendLambda implements Function2 {
            final /* synthetic */ TouchHandlingViewLogger $logger;
            final /* synthetic */ Lazy $udfpsA11yOverlayViewModel;
            final /* synthetic */ AlternateBouncerUdfpsIconViewModel $udfpsIconViewModel;
            final /* synthetic */ ConstraintLayout $view;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C01661(AlternateBouncerUdfpsIconViewModel alternateBouncerUdfpsIconViewModel, ConstraintLayout constraintLayout, Lazy lazy, TouchHandlingViewLogger touchHandlingViewLogger, Continuation continuation) {
                super(2, continuation);
                this.$udfpsIconViewModel = alternateBouncerUdfpsIconViewModel;
                this.$view = constraintLayout;
                this.$udfpsA11yOverlayViewModel = lazy;
                this.$logger = touchHandlingViewLogger;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C01661(this.$udfpsIconViewModel, this.$view, this.$udfpsA11yOverlayViewModel, this.$logger, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C01661) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                int i2 = 1;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    AlternateBouncerUdfpsIconViewModel alternateBouncerUdfpsIconViewModel = this.$udfpsIconViewModel;
                    ChannelFlowTransformLatest channelFlowTransformLatest = alternateBouncerUdfpsIconViewModel.iconLocation;
                    ConstraintLayout constraintLayout = this.$view;
                    Lazy lazy = this.$udfpsA11yOverlayViewModel;
                    TouchHandlingViewLogger touchHandlingViewLogger = this.$logger;
                    AlternateBouncerViewBinder$bind$1.AnonymousClass1.C01641.C01651 c01651 = new AlternateBouncerViewBinder$bind$1.AnonymousClass1.C01641.C01651(i2);
                    c01651.$swipeUpAnywhereGestureHandler = constraintLayout;
                    c01651.$tapGestureDetector = lazy;
                    c01651.$alternateBouncerDependencies = touchHandlingViewLogger;
                    c01651.$viewModel = alternateBouncerUdfpsIconViewModel;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (channelFlowTransformLatest.collect(c01651, this) == coroutineSingletons) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AlternateBouncerUdfpsIconViewModel alternateBouncerUdfpsIconViewModel, ConstraintLayout constraintLayout, Lazy lazy, TouchHandlingViewLogger touchHandlingViewLogger, Continuation continuation) {
            super(2, continuation);
            this.$udfpsIconViewModel = alternateBouncerUdfpsIconViewModel;
            this.$view = constraintLayout;
            this.$udfpsA11yOverlayViewModel = lazy;
            this.$logger = touchHandlingViewLogger;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$udfpsIconViewModel, this.$view, this.$udfpsA11yOverlayViewModel, this.$logger, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass1 anonymousClass1 = (AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass1.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CoroutineTracingKt.launchTraced$default(coroutineScope, "AlternateBouncerViewBinder#udfpsIconViewModel.iconLocation", null, null, new C01661(this.$udfpsIconViewModel, this.$view, this.$udfpsA11yOverlayViewModel, this.$logger, null), 6);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlternateBouncerViewBinder$optionallyAddUdfpsViews$1(AlternateBouncerUdfpsIconViewModel alternateBouncerUdfpsIconViewModel, ConstraintLayout constraintLayout, Lazy lazy, TouchHandlingViewLogger touchHandlingViewLogger, Continuation continuation) {
        super(3, continuation);
        this.$udfpsIconViewModel = alternateBouncerUdfpsIconViewModel;
        this.$view = constraintLayout;
        this.$udfpsA11yOverlayViewModel = lazy;
        this.$logger = touchHandlingViewLogger;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        AlternateBouncerViewBinder$optionallyAddUdfpsViews$1 alternateBouncerViewBinder$optionallyAddUdfpsViews$1 = new AlternateBouncerViewBinder$optionallyAddUdfpsViews$1(this.$udfpsIconViewModel, this.$view, this.$udfpsA11yOverlayViewModel, this.$logger, (Continuation) obj3);
        alternateBouncerViewBinder$optionallyAddUdfpsViews$1.L$0 = (LifecycleOwner) obj;
        return alternateBouncerViewBinder$optionallyAddUdfpsViews$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Lifecycle.State state = Lifecycle.State.CREATED;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$udfpsIconViewModel, this.$view, this.$udfpsA11yOverlayViewModel, this.$logger, null);
            this.L$0 = null;
            this.label = 1;
            if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, anonymousClass1, this) == coroutineSingletons) {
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
