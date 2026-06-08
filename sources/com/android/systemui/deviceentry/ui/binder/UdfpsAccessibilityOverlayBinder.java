package com.android.systemui.deviceentry.ui.binder;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.systemui.deviceentry.ui.view.UdfpsAccessibilityOverlay;
import com.android.systemui.deviceentry.ui.viewmodel.UdfpsAccessibilityOverlayViewModel;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class UdfpsAccessibilityOverlayBinder {

    /* JADX INFO: renamed from: com.android.systemui.deviceentry.ui.binder.UdfpsAccessibilityOverlayBinder$bind$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        final /* synthetic */ UdfpsAccessibilityOverlay $view;
        final /* synthetic */ UdfpsAccessibilityOverlayViewModel $viewModel;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.deviceentry.ui.binder.UdfpsAccessibilityOverlayBinder$bind$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C01191 extends SuspendLambda implements Function2 {
            final /* synthetic */ UdfpsAccessibilityOverlay $view;
            final /* synthetic */ UdfpsAccessibilityOverlayViewModel $viewModel;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX INFO: renamed from: com.android.systemui.deviceentry.ui.binder.UdfpsAccessibilityOverlayBinder$bind$1$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class C01201 extends SuspendLambda implements Function2 {
                final /* synthetic */ UdfpsAccessibilityOverlay $view;
                final /* synthetic */ UdfpsAccessibilityOverlayViewModel $viewModel;
                int label;

                /* JADX INFO: renamed from: com.android.systemui.deviceentry.ui.binder.UdfpsAccessibilityOverlayBinder$bind$1$1$1$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                public final class C01211 implements FlowCollector {
                    public /* synthetic */ UdfpsAccessibilityOverlay $view;

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        this.$view.setVisibility(!((Boolean) obj).booleanValue() ? 4 : 0);
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C01201(UdfpsAccessibilityOverlay udfpsAccessibilityOverlay, UdfpsAccessibilityOverlayViewModel udfpsAccessibilityOverlayViewModel, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = udfpsAccessibilityOverlayViewModel;
                    this.$view = udfpsAccessibilityOverlay;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C01201(this.$view, this.$viewModel, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C01201) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        ChannelFlowTransformLatest channelFlowTransformLatest = this.$viewModel.visible;
                        UdfpsAccessibilityOverlay udfpsAccessibilityOverlay = this.$view;
                        C01211 c01211 = new C01211();
                        c01211.$view = udfpsAccessibilityOverlay;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (channelFlowTransformLatest.collect(c01211, this) == coroutineSingletons) {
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
            public C01191(UdfpsAccessibilityOverlay udfpsAccessibilityOverlay, UdfpsAccessibilityOverlayViewModel udfpsAccessibilityOverlayViewModel, Continuation continuation) {
                super(2, continuation);
                this.$view = udfpsAccessibilityOverlay;
                this.$viewModel = udfpsAccessibilityOverlayViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C01191 c01191 = new C01191(this.$view, this.$viewModel, continuation);
                c01191.L$0 = obj;
                return c01191;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                C01191 c01191 = (C01191) create((CoroutineScope) obj, (Continuation) obj2);
                Unit unit = Unit.INSTANCE;
                c01191.invokeSuspend(unit);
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
                UdfpsAccessibilityOverlay udfpsAccessibilityOverlay = this.$view;
                UdfpsAccessibilityOverlayViewModel udfpsAccessibilityOverlayViewModel = this.$viewModel;
                udfpsAccessibilityOverlay.udfpsAccessibilityOverlayViewModel = udfpsAccessibilityOverlayViewModel;
                BuildersKt.launch$default(coroutineScope, null, null, new C01201(udfpsAccessibilityOverlay, udfpsAccessibilityOverlayViewModel, null), 3);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(UdfpsAccessibilityOverlay udfpsAccessibilityOverlay, UdfpsAccessibilityOverlayViewModel udfpsAccessibilityOverlayViewModel, Continuation continuation) {
            super(3, continuation);
            this.$view = udfpsAccessibilityOverlay;
            this.$viewModel = udfpsAccessibilityOverlayViewModel;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$view, this.$viewModel, (Continuation) obj3);
            anonymousClass1.L$0 = (LifecycleOwner) obj;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Lifecycle.State state = Lifecycle.State.CREATED;
                C01191 c01191 = new C01191(this.$view, this.$viewModel, null);
                this.L$0 = null;
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, c01191, this) == coroutineSingletons) {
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

    public static final void bind(UdfpsAccessibilityOverlay udfpsAccessibilityOverlay, UdfpsAccessibilityOverlayViewModel udfpsAccessibilityOverlayViewModel) {
        RepeatWhenAttachedKt.repeatWhenAttached$default(udfpsAccessibilityOverlay, null, new AnonymousClass1(udfpsAccessibilityOverlay, udfpsAccessibilityOverlayViewModel, null), 3);
    }
}
