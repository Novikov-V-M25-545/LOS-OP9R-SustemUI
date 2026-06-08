package com.android.systemui.keyguard.ui.binder;

import android.view.View;
import androidx.compose.foundation.gestures.MouseWheelScrollingLogic$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.keyguard.shared.model.ClockSizeSetting;
import com.android.systemui.keyguard.ui.view.KeyguardRootView;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardPreviewClockViewModel;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockController;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockPreviewConfig;
import com.android.systemui.shared.clocks.ClockRegistry;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class KeyguardPreviewClockViewBinder {
    public static Boolean currentShowClock;
    public static final int lockViewId = View.generateViewId();

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ClockSizeSetting.values().length];
            try {
                ClockSizeSetting.Companion companion = ClockSizeSetting.Companion;
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                ClockSizeSetting.Companion companion2 = ClockSizeSetting.Companion;
                iArr[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardPreviewClockViewBinder$bind$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass3 extends SuspendLambda implements Function3 {
        final /* synthetic */ ClockPreviewConfig $clockPreviewConfig;
        final /* synthetic */ ClockRegistry $clockRegistry;
        final /* synthetic */ ConstraintLayout $rootView;
        final /* synthetic */ Function3 $updateClockAppearance;
        final /* synthetic */ KeyguardPreviewClockViewModel $viewModel;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardPreviewClockViewBinder$bind$3$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ ClockPreviewConfig $clockPreviewConfig;
            final /* synthetic */ ClockRegistry $clockRegistry;
            final /* synthetic */ ConstraintLayout $rootView;
            final /* synthetic */ Function3 $updateClockAppearance;
            final /* synthetic */ KeyguardPreviewClockViewModel $viewModel;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardPreviewClockViewBinder$bind$3$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class C02041 extends SuspendLambda implements Function2 {
                final /* synthetic */ ClockPreviewConfig $clockPreviewConfig;
                final /* synthetic */ Ref$ObjectRef $lastClock;
                final /* synthetic */ ConstraintLayout $rootView;
                final /* synthetic */ Function3 $updateClockAppearance;
                final /* synthetic */ KeyguardPreviewClockViewModel $viewModel;
                int label;

                /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardPreviewClockViewBinder$bind$3$1$1$3, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                final /* synthetic */ class C02053 extends AdaptedFunctionReference implements Function4 {
                    public static final C02053 INSTANCE = new C02053();

                    public C02053() {
                        super(4, Triple.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V", 4);
                    }

                    @Override // kotlin.jvm.functions.Function4
                    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                        Boolean bool = (Boolean) obj3;
                        bool.booleanValue();
                        return new Triple((ClockController) obj, (ClockSizeSetting) obj2, bool);
                    }
                }

                /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardPreviewClockViewBinder$bind$3$1$1$4, reason: invalid class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                public final class AnonymousClass4 implements FlowCollector {
                    public /* synthetic */ ClockPreviewConfig $clockPreviewConfig;
                    public /* synthetic */ Ref$ObjectRef $lastClock;
                    public /* synthetic */ ConstraintLayout $rootView;
                    public /* synthetic */ Function3 $updateClockAppearance;
                    public /* synthetic */ KeyguardPreviewClockViewModel $viewModel;

                    /* JADX WARN: Removed duplicated region for block: B:65:0x01b6  */
                    /* JADX WARN: Removed duplicated region for block: B:79:0x01da  */
                    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct code enable 'Show inconsistent code' option in preferences
                    */
                    public final java.lang.Object emit(kotlin.Triple r20, kotlin.coroutines.Continuation r21) {
                        /*
                            Method dump skipped, instruction units count: 631
                            To view this dump change 'Code comments level' option to 'DEBUG'
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.ui.binder.KeyguardPreviewClockViewBinder.AnonymousClass3.AnonymousClass1.C02041.AnonymousClass4.emit(kotlin.Triple, kotlin.coroutines.Continuation):java.lang.Object");
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C02041(KeyguardPreviewClockViewModel keyguardPreviewClockViewModel, Ref$ObjectRef ref$ObjectRef, Function3 function3, ConstraintLayout constraintLayout, ClockPreviewConfig clockPreviewConfig, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = keyguardPreviewClockViewModel;
                    this.$lastClock = ref$ObjectRef;
                    this.$updateClockAppearance = function3;
                    this.$rootView = constraintLayout;
                    this.$clockPreviewConfig = clockPreviewConfig;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C02041(this.$viewModel, this.$lastClock, this.$updateClockAppearance, this.$rootView, this.$clockPreviewConfig, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C02041) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        KeyguardPreviewClockViewModel keyguardPreviewClockViewModel = this.$viewModel;
                        FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine = FlowKt.combine(keyguardPreviewClockViewModel.interactor.previewClock, keyguardPreviewClockViewModel.previewClockSize, keyguardPreviewClockViewModel.showClock, C02053.INSTANCE);
                        Ref$ObjectRef ref$ObjectRef = this.$lastClock;
                        Function3 function3 = this.$updateClockAppearance;
                        ConstraintLayout constraintLayout = this.$rootView;
                        KeyguardPreviewClockViewModel keyguardPreviewClockViewModel2 = this.$viewModel;
                        ClockPreviewConfig clockPreviewConfig = this.$clockPreviewConfig;
                        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
                        anonymousClass4.$lastClock = ref$ObjectRef;
                        anonymousClass4.$updateClockAppearance = function3;
                        anonymousClass4.$rootView = constraintLayout;
                        anonymousClass4.$viewModel = keyguardPreviewClockViewModel2;
                        anonymousClass4.$clockPreviewConfig = clockPreviewConfig;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine.collect(anonymousClass4, this) == coroutineSingletons) {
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
            public AnonymousClass1(KeyguardPreviewClockViewModel keyguardPreviewClockViewModel, Function3 function3, ConstraintLayout constraintLayout, ClockPreviewConfig clockPreviewConfig, ClockRegistry clockRegistry, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = keyguardPreviewClockViewModel;
                this.$updateClockAppearance = function3;
                this.$rootView = constraintLayout;
                this.$clockPreviewConfig = clockPreviewConfig;
                this.$clockRegistry = clockRegistry;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$viewModel, this.$updateClockAppearance, this.$rootView, this.$clockPreviewConfig, this.$clockRegistry, continuation);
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
                Ref$ObjectRef ref$ObjectRefM = MouseWheelScrollingLogic$$ExternalSyntheticOutline0.m(obj);
                Job jobLaunchTraced$default = CoroutineTracingKt.launchTraced$default(coroutineScope, "KeyguardPreviewClockViewBinder#viewModel.previewClock", null, null, new C02041(this.$viewModel, ref$ObjectRefM, this.$updateClockAppearance, this.$rootView, this.$clockPreviewConfig, null), 6);
                ClockRegistry clockRegistry = this.$clockRegistry;
                KeyguardPreviewClockViewBinder$bind$3$1$$ExternalSyntheticLambda0 keyguardPreviewClockViewBinder$bind$3$1$$ExternalSyntheticLambda0 = new KeyguardPreviewClockViewBinder$bind$3$1$$ExternalSyntheticLambda0();
                keyguardPreviewClockViewBinder$bind$3$1$$ExternalSyntheticLambda0.f$0 = ref$ObjectRefM;
                keyguardPreviewClockViewBinder$bind$3$1$$ExternalSyntheticLambda0.f$1 = clockRegistry;
                VarHandle.storeStoreFence();
                ((JobSupport) jobLaunchTraced$default).invokeOnCompletion(keyguardPreviewClockViewBinder$bind$3$1$$ExternalSyntheticLambda0);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(KeyguardPreviewClockViewModel keyguardPreviewClockViewModel, Function3 function3, ConstraintLayout constraintLayout, ClockPreviewConfig clockPreviewConfig, ClockRegistry clockRegistry, Continuation continuation) {
            super(3, continuation);
            this.$viewModel = keyguardPreviewClockViewModel;
            this.$updateClockAppearance = function3;
            this.$rootView = constraintLayout;
            this.$clockPreviewConfig = clockPreviewConfig;
            this.$clockRegistry = clockRegistry;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$viewModel, this.$updateClockAppearance, this.$rootView, this.$clockPreviewConfig, this.$clockRegistry, (Continuation) obj3);
            anonymousClass3.L$0 = (LifecycleOwner) obj;
            return anonymousClass3.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Lifecycle.State state = Lifecycle.State.STARTED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$viewModel, this.$updateClockAppearance, this.$rootView, this.$clockPreviewConfig, this.$clockRegistry, null);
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

    public static final void bind(KeyguardRootView keyguardRootView, KeyguardPreviewClockViewModel keyguardPreviewClockViewModel, ClockRegistry clockRegistry, Function3 function3, ClockPreviewConfig clockPreviewConfig) {
        RepeatWhenAttachedKt.repeatWhenAttached$default(keyguardRootView, null, new AnonymousClass3(keyguardPreviewClockViewModel, function3, keyguardRootView, clockPreviewConfig, clockRegistry, null), 3);
    }

    public static void setVisibility(Iterable iterable, int i, boolean z) {
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            View view = (View) it.next();
            if (z && i == 0) {
                view.setAlpha(0.0f);
            }
            view.setVisibility(i);
        }
    }
}
