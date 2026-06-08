package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.bouncer.domain.interactor.AlternateBouncerInteractor;
import com.android.systemui.bouncer.domain.interactor.PrimaryBouncerInteractor;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryBiometricsAllowedInteractor;
import com.android.systemui.deviceentry.domain.interactor.SystemUIDeviceEntryFaceAuthInteractor;
import com.android.systemui.keyguard.DismissCallbackRegistry;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.lifecycle.ExclusiveActivatable;
import com.android.systemui.plugins.DarkIconDispatcher;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2;
import kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AlternateBouncerViewModel extends ExclusiveActivatable {
    public final float alternateBouncerScrimAlpha = 0.66f;
    public final DismissCallbackRegistry dismissCallbackRegistry;
    public final FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 isVisible;
    public final PrimaryBouncerInteractor primaryBouncerInteractor;
    public final Flow registerForDismissGestures;
    public final AlternateBouncerViewModel$special$$inlined$map$1 scrimAlpha;
    public final FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2 scrimColor;
    public final StatusBarKeyguardViewManager statusBarKeyguardViewManager;
    public final ChannelFlowTransformLatest strongFaceAuthLockout;
    public final MutableSharedFlow transitionToAlternateBouncerProgress;

    /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.viewmodel.AlternateBouncerViewModel$onActivated$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.viewmodel.AlternateBouncerViewModel$onActivated$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ AlternateBouncerViewModel this$0;

            /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.viewmodel.AlternateBouncerViewModel$onActivated$2$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            public final class C02401 implements FlowCollector {
                public /* synthetic */ AlternateBouncerViewModel this$0;

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    this.this$0.statusBarKeyguardViewManager.showPrimaryBouncer("strongFaceAuthLockout", true);
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(AlternateBouncerViewModel alternateBouncerViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = alternateBouncerViewModel;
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
                    AlternateBouncerViewModel alternateBouncerViewModel = this.this$0;
                    ChannelFlowTransformLatest channelFlowTransformLatest = alternateBouncerViewModel.strongFaceAuthLockout;
                    C02401 c02401 = new C02401();
                    c02401.this$0 = alternateBouncerViewModel;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (channelFlowTransformLatest.collect(c02401, this) == coroutineSingletons) {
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

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = AlternateBouncerViewModel.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass1(AlternateBouncerViewModel.this, null), 3);
        }
    }

    public AlternateBouncerViewModel(StatusBarKeyguardViewManager statusBarKeyguardViewManager, KeyguardTransitionInteractor keyguardTransitionInteractor, DismissCallbackRegistry dismissCallbackRegistry, Lazy lazy, PrimaryBouncerInteractor primaryBouncerInteractor, DeviceEntryBiometricsAllowedInteractor deviceEntryBiometricsAllowedInteractor, SystemUIDeviceEntryFaceAuthInteractor systemUIDeviceEntryFaceAuthInteractor) {
        this.statusBarKeyguardViewManager = statusBarKeyguardViewManager;
        this.dismissCallbackRegistry = dismissCallbackRegistry;
        this.primaryBouncerInteractor = primaryBouncerInteractor;
        this.isVisible = FlowKt.onEach(((AlternateBouncerInteractor) lazy.get()).isVisible, new AlternateBouncerViewModel$isVisible$1(2, null));
        MutableSharedFlow transitionValueFlow = keyguardTransitionInteractor.getTransitionValueFlow(KeyguardState.ALTERNATE_BOUNCER);
        this.transitionToAlternateBouncerProgress = transitionValueFlow;
        AlternateBouncerViewModel$special$$inlined$map$1 alternateBouncerViewModel$special$$inlined$map$1 = new AlternateBouncerViewModel$special$$inlined$map$1();
        alternateBouncerViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = transitionValueFlow;
        alternateBouncerViewModel$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.scrimAlpha = alternateBouncerViewModel$special$$inlined$map$1;
        this.scrimColor = FlowKt.flowOf(Integer.valueOf(DarkIconDispatcher.DEFAULT_INVERSE_ICON_TINT));
        AlternateBouncerViewModel$special$$inlined$map$2 alternateBouncerViewModel$special$$inlined$map$2 = new AlternateBouncerViewModel$special$$inlined$map$2(0);
        alternateBouncerViewModel$special$$inlined$map$2.$this_unsafeTransform$inlined = transitionValueFlow;
        VarHandle.storeStoreFence();
        this.registerForDismissGestures = FlowKt.distinctUntilChanged(alternateBouncerViewModel$special$$inlined$map$2);
        this.strongFaceAuthLockout = FlowKt.transformLatest(deviceEntryBiometricsAllowedInteractor.isStrongFaceAuth, new AlternateBouncerViewModel$special$$inlined$flatMapLatest$1(systemUIDeviceEntryFaceAuthInteractor, null));
    }

    @Override // com.android.systemui.lifecycle.ExclusiveActivatable
    public final Object onActivated(Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(continuation, new AnonymousClass2(null));
        return objCoroutineScope == CoroutineSingletons.COROUTINE_SUSPENDED ? objCoroutineScope : Unit.INSTANCE;
    }
}
