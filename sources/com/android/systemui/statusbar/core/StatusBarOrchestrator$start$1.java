package com.android.systemui.statusbar.core;

import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.shared.statusbar.phone.BarTransitions;
import com.android.systemui.statusbar.core.StatusBarOrchestrator;
import com.android.systemui.statusbar.data.model.StatusBarMode;
import com.android.systemui.statusbar.phone.AutoHideControllerImpl;
import com.android.systemui.statusbar.phone.PhoneStatusBarTransitions;
import com.android.systemui.statusbar.phone.PhoneStatusBarView;
import com.android.systemui.statusbar.phone.PhoneStatusBarViewController;
import java.lang.invoke.VarHandle;
import java.util.Optional;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.DistinctFlowImpl;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class StatusBarOrchestrator$start$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ StatusBarOrchestrator this$0;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.core.StatusBarOrchestrator$start$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;
        final /* synthetic */ StatusBarOrchestrator this$0;

        /* JADX INFO: renamed from: com.android.systemui.statusbar.core.StatusBarOrchestrator$start$1$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class C03491 implements FlowCollector {
            public final /* synthetic */ int $r8$classId;
            public /* synthetic */ StatusBarOrchestrator this$0;

            public /* synthetic */ C03491(int i) {
                this.$r8$classId = i;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                int i = this.$r8$classId;
                Unit unit = Unit.INSTANCE;
                switch (i) {
                    case 0:
                        Pair pair = (Pair) obj;
                        PhoneStatusBarViewController phoneStatusBarViewController = (PhoneStatusBarViewController) pair.component1();
                        boolean zBooleanValue = ((Boolean) pair.component2()).booleanValue();
                        this.this$0.getClass();
                        ((PhoneStatusBarView) phoneStatusBarViewController.mView).setImportantForAccessibility(zBooleanValue ? 4 : 0);
                        break;
                    case 1:
                        boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                        StatusBarOrchestrator statusBarOrchestrator = this.this$0;
                        if (statusBarOrchestrator.displayId == 0) {
                            Optional optional = statusBarOrchestrator.bubblesOptional;
                            StatusBarOrchestrator$updateBubblesVisibility$1 statusBarOrchestrator$updateBubblesVisibility$1 = new StatusBarOrchestrator$updateBubblesVisibility$1();
                            statusBarOrchestrator$updateBubblesVisibility$1.$statusBarVisible = zBooleanValue2;
                            VarHandle.storeStoreFence();
                            optional.ifPresent(statusBarOrchestrator$updateBubblesVisibility$1);
                        }
                        break;
                    default:
                        StatusBarOrchestrator.BarModeAppearance barModeAppearance = (StatusBarOrchestrator.BarModeAppearance) obj;
                        StatusBarOrchestrator statusBarOrchestrator2 = this.this$0;
                        boolean z = barModeAppearance.animate;
                        PhoneStatusBarTransitions phoneStatusBarTransitions = barModeAppearance.barTransitions;
                        StatusBarMode statusBarMode = barModeAppearance.statusBarMode;
                        if (!statusBarOrchestrator2.demoModeController.isInDemoMode) {
                            phoneStatusBarTransitions.transitionTo(statusBarMode.toTransitionModeInt(), z);
                        }
                        ((AutoHideControllerImpl) statusBarOrchestrator2.autoHideController).touchAutoHide();
                        break;
                }
                return unit;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(StatusBarOrchestrator statusBarOrchestrator, Continuation continuation) {
            super(2, continuation);
            this.this$0 = statusBarOrchestrator;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StatusBarOrchestrator statusBarOrchestrator = this.this$0;
                FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1 = statusBarOrchestrator.controllerAndBouncerShowing;
                C03491 c03491 = new C03491(0);
                c03491.this$0 = statusBarOrchestrator;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (flowKt__ZipKt$combine$$inlined$unsafeFlow$1.collect(c03491, this) == coroutineSingletons) {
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

    /* JADX INFO: renamed from: com.android.systemui.statusbar.core.StatusBarOrchestrator$start$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;
        final /* synthetic */ StatusBarOrchestrator this$0;

        /* JADX INFO: renamed from: com.android.systemui.statusbar.core.StatusBarOrchestrator$start$1$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass1 implements FlowCollector {
            public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                Pair pair = (Pair) obj;
                PhoneStatusBarTransitions phoneStatusBarTransitions = (PhoneStatusBarTransitions) pair.component1();
                if (((Boolean) pair.component2()).booleanValue()) {
                    BarTransitions.BarBackgroundDrawable barBackgroundDrawable = phoneStatusBarTransitions.mBarBackground;
                    if (barBackgroundDrawable.mAnimating) {
                        barBackgroundDrawable.mAnimating = false;
                        barBackgroundDrawable.invalidateSelf();
                    }
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(StatusBarOrchestrator statusBarOrchestrator, Continuation continuation) {
            super(2, continuation);
            this.this$0 = statusBarOrchestrator;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1 = this.this$0.barTransitionsAndDeviceAsleep;
                this.label = 1;
                if (flowKt__ZipKt$combine$$inlined$unsafeFlow$1.collect(AnonymousClass1.INSTANCE, this) == coroutineSingletons) {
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

    /* JADX INFO: renamed from: com.android.systemui.statusbar.core.StatusBarOrchestrator$start$1$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        int label;
        final /* synthetic */ StatusBarOrchestrator this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(StatusBarOrchestrator statusBarOrchestrator, Continuation continuation) {
            super(2, continuation);
            this.this$0 = statusBarOrchestrator;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass3(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            int i2 = 1;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StatusBarOrchestrator statusBarOrchestrator = this.this$0;
                FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1 = statusBarOrchestrator.statusBarVisible;
                AnonymousClass1.C03491 c03491 = new AnonymousClass1.C03491(i2);
                c03491.this$0 = statusBarOrchestrator;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (flowKt__ZipKt$combine$$inlined$unsafeFlow$1.collect(c03491, this) == coroutineSingletons) {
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

    /* JADX INFO: renamed from: com.android.systemui.statusbar.core.StatusBarOrchestrator$start$1$4, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass4 extends SuspendLambda implements Function2 {
        int label;
        final /* synthetic */ StatusBarOrchestrator this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(StatusBarOrchestrator statusBarOrchestrator, Continuation continuation) {
            super(2, continuation);
            this.this$0 = statusBarOrchestrator;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass4(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StatusBarOrchestrator statusBarOrchestrator = this.this$0;
                DistinctFlowImpl distinctFlowImpl = statusBarOrchestrator.barModeUpdate;
                AnonymousClass1.C03491 c03491 = new AnonymousClass1.C03491(2);
                c03491.this$0 = statusBarOrchestrator;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (distinctFlowImpl.collect(c03491, this) == coroutineSingletons) {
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
    public StatusBarOrchestrator$start$1(StatusBarOrchestrator statusBarOrchestrator, Continuation continuation) {
        super(2, continuation);
        this.this$0 = statusBarOrchestrator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        StatusBarOrchestrator$start$1 statusBarOrchestrator$start$1 = new StatusBarOrchestrator$start$1(this.this$0, continuation);
        statusBarOrchestrator$start$1.L$0 = obj;
        return statusBarOrchestrator$start$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        StatusBarOrchestrator$start$1 statusBarOrchestrator$start$1 = (StatusBarOrchestrator$start$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        statusBarOrchestrator$start$1.invokeSuspend(unit);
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
        StatusBarOrchestrator statusBarOrchestrator = this.this$0;
        statusBarOrchestrator.dumpManager.registerCriticalDumpable(statusBarOrchestrator.dumpableName, statusBarOrchestrator);
        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass1(this.this$0, null), 7);
        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass2(this.this$0, null), 7);
        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass3(this.this$0, null), 7);
        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass4(this.this$0, null), 7);
        return Unit.INSTANCE;
    }
}
