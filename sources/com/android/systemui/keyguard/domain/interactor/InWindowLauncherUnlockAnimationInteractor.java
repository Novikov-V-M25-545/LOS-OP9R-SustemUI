package com.android.systemui.keyguard.domain.interactor;

import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.keyguard.data.repository.InWindowLauncherUnlockAnimationRepository;
import com.android.systemui.keyguard.data.repository.KeyguardSurfaceBehindRepositoryImpl;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.shared.system.ActivityManagerWrapper;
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
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StartedEagerly;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class InWindowLauncherUnlockAnimationInteractor {
    public final ActivityManagerWrapper activityManager;
    public final CoroutineScope backgroundScope;
    public final InWindowLauncherUnlockAnimationRepository repository;
    public final ReadonlyStateFlow shouldStartInWindowAnimation;
    public final ReadonlyStateFlow startedUnlockAnimation;
    public final ReadonlyStateFlow transitioningToGoneWithInWindowAnimation;

    /* JADX INFO: renamed from: com.android.systemui.keyguard.domain.interactor.InWindowLauncherUnlockAnimationInteractor$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ KeyguardTransitionInteractor $transitionInteractor;
        int label;
        final /* synthetic */ InWindowLauncherUnlockAnimationInteractor this$0;

        /* JADX INFO: renamed from: com.android.systemui.keyguard.domain.interactor.InWindowLauncherUnlockAnimationInteractor$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class C01461 implements FlowCollector {
            public /* synthetic */ InWindowLauncherUnlockAnimationInteractor this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                if (!((Boolean) obj).booleanValue()) {
                    InWindowLauncherUnlockAnimationInteractor inWindowLauncherUnlockAnimationInteractor = this.this$0;
                    BuildersKt.launch$default(inWindowLauncherUnlockAnimationInteractor.backgroundScope, null, null, new InWindowLauncherUnlockAnimationInteractor$updateIsLauncherUnderneath$1(inWindowLauncherUnlockAnimationInteractor, null), 3);
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(KeyguardTransitionInteractor keyguardTransitionInteractor, InWindowLauncherUnlockAnimationInteractor inWindowLauncherUnlockAnimationInteractor, Continuation continuation) {
            super(2, continuation);
            this.$transitionInteractor = keyguardTransitionInteractor;
            this.this$0 = inWindowLauncherUnlockAnimationInteractor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$transitionInteractor, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            int i2 = 1;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                KeyguardTransitionInteractor keyguardTransitionInteractor = this.$transitionInteractor;
                SceneKey sceneKey = Scenes.Communal;
                KeyguardState.Companion companion = KeyguardState.Companion;
                keyguardTransitionInteractor.getClass();
                KeyguardState.GONE.checkValidState();
                StateFlow stateFlow = keyguardTransitionInteractor.currentKeyguardState;
                KeyguardTransitionInteractor$special$$inlined$filter$2 keyguardTransitionInteractor$special$$inlined$filter$2 = new KeyguardTransitionInteractor$special$$inlined$filter$2(i2);
                keyguardTransitionInteractor$special$$inlined$filter$2.$this_unsafeTransform$inlined = stateFlow;
                VarHandle.storeStoreFence();
                Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(FlowKt.distinctUntilChanged(keyguardTransitionInteractor$special$$inlined$filter$2));
                InWindowLauncherUnlockAnimationInteractor inWindowLauncherUnlockAnimationInteractor = this.this$0;
                C01461 c01461 = new C01461();
                c01461.this$0 = inWindowLauncherUnlockAnimationInteractor;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (flowDistinctUntilChanged.collect(c01461, this) == coroutineSingletons) {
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

    public InWindowLauncherUnlockAnimationInteractor(InWindowLauncherUnlockAnimationRepository inWindowLauncherUnlockAnimationRepository, CoroutineScope coroutineScope, CoroutineScope coroutineScope2, KeyguardTransitionInteractor keyguardTransitionInteractor, Lazy lazy, ActivityManagerWrapper activityManagerWrapper) {
        this.repository = inWindowLauncherUnlockAnimationRepository;
        this.backgroundScope = coroutineScope2;
        this.activityManager = activityManagerWrapper;
        this.startedUnlockAnimation = new ReadonlyStateFlow(inWindowLauncherUnlockAnimationRepository.startedUnlockAnimation);
        Edge.Companion companion = Edge.Companion;
        Flow flowIsInTransition = keyguardTransitionInteractor.isInTransition(Edge.Companion.m2319create((ContentKey) Scenes.Gone, (KeyguardState) null), Edge.Companion.create$default(null, KeyguardState.GONE, 1));
        InWindowLauncherUnlockAnimationInteractor$special$$inlined$map$1 inWindowLauncherUnlockAnimationInteractor$special$$inlined$map$1 = new InWindowLauncherUnlockAnimationInteractor$special$$inlined$map$1();
        inWindowLauncherUnlockAnimationInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = flowIsInTransition;
        inWindowLauncherUnlockAnimationInteractor$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        Boolean bool = Boolean.FALSE;
        StartedEagerly startedEagerly = SharingStarted.Companion.Eagerly;
        ReadonlyStateFlow readonlyStateFlowStateIn = FlowKt.stateIn(inWindowLauncherUnlockAnimationInteractor$special$$inlined$map$1, coroutineScope, startedEagerly, bool);
        this.transitioningToGoneWithInWindowAnimation = readonlyStateFlowStateIn;
        this.shouldStartInWindowAnimation = FlowKt.stateIn(FlowKt.flowCombine(readonlyStateFlowStateIn, ((KeyguardSurfaceBehindRepositoryImpl) lazy.get()).isSurfaceRemoteAnimationTargetAvailable, new InWindowLauncherUnlockAnimationInteractor$shouldStartInWindowAnimation$1(3, null)), coroutineScope, startedEagerly, bool);
        BuildersKt.launch$default(coroutineScope2, null, null, new AnonymousClass1(keyguardTransitionInteractor, this, null), 3);
    }
}
