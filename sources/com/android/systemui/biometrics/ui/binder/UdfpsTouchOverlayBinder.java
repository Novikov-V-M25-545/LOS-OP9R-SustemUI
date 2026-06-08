package com.android.systemui.biometrics.ui.binder;

import android.util.Log;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.biometrics.domain.interactor.UdfpsOverlayInteractor;
import com.android.systemui.biometrics.ui.view.UdfpsTouchOverlay;
import com.android.systemui.biometrics.ui.viewmodel.UdfpsTouchOverlayViewModel;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class UdfpsTouchOverlayBinder {

    /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.binder.UdfpsTouchOverlayBinder$bind$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        final /* synthetic */ UdfpsOverlayInteractor $udfpsOverlayInteractor;
        final /* synthetic */ UdfpsTouchOverlay $view;
        final /* synthetic */ UdfpsTouchOverlayViewModel $viewModel;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.binder.UdfpsTouchOverlayBinder$bind$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C00721 extends SuspendLambda implements Function2 {
            final /* synthetic */ UdfpsOverlayInteractor $udfpsOverlayInteractor;
            final /* synthetic */ UdfpsTouchOverlay $view;
            final /* synthetic */ UdfpsTouchOverlayViewModel $viewModel;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.binder.UdfpsTouchOverlayBinder$bind$1$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class C00731 extends SuspendLambda implements Function2 {
                final /* synthetic */ UdfpsOverlayInteractor $udfpsOverlayInteractor;
                final /* synthetic */ UdfpsTouchOverlay $view;
                final /* synthetic */ UdfpsTouchOverlayViewModel $viewModel;
                int label;

                /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.binder.UdfpsTouchOverlayBinder$bind$1$1$1$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                public final class C00741 implements FlowCollector {
                    public /* synthetic */ UdfpsOverlayInteractor $udfpsOverlayInteractor;
                    public /* synthetic */ UdfpsTouchOverlay $view;

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        UdfpsTouchOverlay udfpsTouchOverlay = this.$view;
                        UdfpsOverlayInteractor udfpsOverlayInteractor = this.$udfpsOverlayInteractor;
                        if (udfpsOverlayInteractor != null) {
                            Log.d("UdfpsTouchOverlayBinder", "[" + udfpsTouchOverlay + "]: update shouldHandleTouches=" + zBooleanValue);
                        } else {
                            Log.d("UdfpsTouchOverlayBinder", "[" + udfpsTouchOverlay + "]: update isVisible=" + zBooleanValue);
                        }
                        udfpsTouchOverlay.setVisibility(!zBooleanValue ? 4 : 0);
                        if (udfpsOverlayInteractor != null) {
                            udfpsOverlayInteractor.setHandleTouches(zBooleanValue);
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C00731(UdfpsTouchOverlayViewModel udfpsTouchOverlayViewModel, UdfpsOverlayInteractor udfpsOverlayInteractor, UdfpsTouchOverlay udfpsTouchOverlay, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = udfpsTouchOverlayViewModel;
                    this.$udfpsOverlayInteractor = udfpsOverlayInteractor;
                    this.$view = udfpsTouchOverlay;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C00731(this.$viewModel, this.$udfpsOverlayInteractor, this.$view, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C00731) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow shouldHandleTouches = this.$viewModel.getShouldHandleTouches();
                        UdfpsOverlayInteractor udfpsOverlayInteractor = this.$udfpsOverlayInteractor;
                        UdfpsTouchOverlay udfpsTouchOverlay = this.$view;
                        C00741 c00741 = new C00741();
                        c00741.$udfpsOverlayInteractor = udfpsOverlayInteractor;
                        c00741.$view = udfpsTouchOverlay;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (shouldHandleTouches.collect(c00741, this) == coroutineSingletons) {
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
            public C00721(UdfpsTouchOverlayViewModel udfpsTouchOverlayViewModel, UdfpsOverlayInteractor udfpsOverlayInteractor, UdfpsTouchOverlay udfpsTouchOverlay, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = udfpsTouchOverlayViewModel;
                this.$udfpsOverlayInteractor = udfpsOverlayInteractor;
                this.$view = udfpsTouchOverlay;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C00721 c00721 = new C00721(this.$viewModel, this.$udfpsOverlayInteractor, this.$view, continuation);
                c00721.L$0 = obj;
                return c00721;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                C00721 c00721 = (C00721) create((CoroutineScope) obj, (Continuation) obj2);
                Unit unit = Unit.INSTANCE;
                c00721.invokeSuspend(unit);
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
                Job jobLaunchTraced$default = CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C00731(this.$viewModel, this.$udfpsOverlayInteractor, this.$view, null), 7);
                UdfpsOverlayInteractor udfpsOverlayInteractor = this.$udfpsOverlayInteractor;
                UdfpsTouchOverlay udfpsTouchOverlay = this.$view;
                UdfpsTouchOverlayBinder$bind$1$1$$ExternalSyntheticLambda0 udfpsTouchOverlayBinder$bind$1$1$$ExternalSyntheticLambda0 = new UdfpsTouchOverlayBinder$bind$1$1$$ExternalSyntheticLambda0();
                udfpsTouchOverlayBinder$bind$1$1$$ExternalSyntheticLambda0.f$0 = udfpsOverlayInteractor;
                udfpsTouchOverlayBinder$bind$1$1$$ExternalSyntheticLambda0.f$1 = udfpsTouchOverlay;
                VarHandle.storeStoreFence();
                ((JobSupport) jobLaunchTraced$default).invokeOnCompletion(udfpsTouchOverlayBinder$bind$1$1$$ExternalSyntheticLambda0);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(UdfpsTouchOverlayViewModel udfpsTouchOverlayViewModel, UdfpsOverlayInteractor udfpsOverlayInteractor, UdfpsTouchOverlay udfpsTouchOverlay, Continuation continuation) {
            super(3, continuation);
            this.$viewModel = udfpsTouchOverlayViewModel;
            this.$udfpsOverlayInteractor = udfpsOverlayInteractor;
            this.$view = udfpsTouchOverlay;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$viewModel, this.$udfpsOverlayInteractor, this.$view, (Continuation) obj3);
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
                C00721 c00721 = new C00721(this.$viewModel, this.$udfpsOverlayInteractor, this.$view, null);
                this.L$0 = null;
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, c00721, this) == coroutineSingletons) {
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

    public static final void bind(UdfpsTouchOverlay udfpsTouchOverlay, UdfpsTouchOverlayViewModel udfpsTouchOverlayViewModel, UdfpsOverlayInteractor udfpsOverlayInteractor) {
        RepeatWhenAttachedKt.repeatWhenAttached$default(udfpsTouchOverlay, null, new AnonymousClass1(udfpsTouchOverlayViewModel, udfpsOverlayInteractor, udfpsTouchOverlay, null), 3);
    }
}
