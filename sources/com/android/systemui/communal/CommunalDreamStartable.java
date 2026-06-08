package com.android.systemui.communal;

import android.app.DreamManager;
import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.CoreStartable;
import com.android.systemui.communal.domain.interactor.CommunalSceneInteractor;
import com.android.systemui.communal.domain.interactor.CommunalSettingsInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.util.kotlin.BooleanFlowOperators;
import com.android.systemui.util.kotlin.Utils;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.DistinctFlowImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CommunalDreamStartable implements CoreStartable {
    public final CoroutineScope bgScope;
    public final CommunalSettingsInteractor communalSettingsInteractor;
    public final DreamManager dreamManager;
    public final PowerInteractor powerInteractor;
    public final CommunalDreamStartable$special$$inlined$map$1 startDream;

    /* JADX INFO: renamed from: com.android.systemui.communal.CommunalDreamStartable$start$4, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass4 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass4(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CommunalDreamStartable.this.new AnonymousClass4(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            AnonymousClass4 anonymousClass4 = (AnonymousClass4) create(bool, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass4.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CommunalDreamStartable.this.dreamManager.startDream();
            return Unit.INSTANCE;
        }
    }

    public CommunalDreamStartable(PowerInteractor powerInteractor, CommunalSettingsInteractor communalSettingsInteractor, KeyguardInteractor keyguardInteractor, KeyguardTransitionInteractor keyguardTransitionInteractor, DreamManager dreamManager, CommunalSceneInteractor communalSceneInteractor, CoroutineScope coroutineScope) {
        this.powerInteractor = powerInteractor;
        this.communalSettingsInteractor = communalSettingsInteractor;
        this.dreamManager = dreamManager;
        this.bgScope = coroutineScope;
        SceneKey sceneKey = Scenes.Communal;
        MutableSharedFlow transitionValueFlow = keyguardTransitionInteractor.getTransitionValueFlow(KeyguardState.GLANCEABLE_HUB);
        CommunalDreamStartable$special$$inlined$map$1 communalDreamStartable$special$$inlined$map$1 = new CommunalDreamStartable$special$$inlined$map$1(0);
        communalDreamStartable$special$$inlined$map$1.$this_unsafeTransform$inlined = transitionValueFlow;
        VarHandle.storeStoreFence();
        Flow flowAllOf = BooleanFlowOperators.allOf(communalDreamStartable$special$$inlined$map$1, BooleanFlowOperators.not(keyguardInteractor.isDreamingAny), keyguardInteractor.isKeyguardShowing, BooleanFlowOperators.not(communalSceneInteractor.isLaunchingWidget), BooleanFlowOperators.not(keyguardInteractor.isKeyguardOccluded));
        CommunalDreamStartable$special$$inlined$map$1 communalDreamStartable$special$$inlined$map$12 = new CommunalDreamStartable$special$$inlined$map$1(1);
        communalDreamStartable$special$$inlined$map$12.$this_unsafeTransform$inlined = flowAllOf;
        VarHandle.storeStoreFence();
        this.startDream = communalDreamStartable$special$$inlined$map$12;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        CommunalSettingsInteractor communalSettingsInteractor = this.communalSettingsInteractor;
        if (!communalSettingsInteractor.isCommunalFlagEnabled() || communalSettingsInteractor.repository.getV2FlagEnabled()) {
            return;
        }
        DistinctFlowImpl distinctFlowImpl = this.powerInteractor.isAwake;
        CommunalDreamStartable$$ExternalSyntheticLambda0 communalDreamStartable$$ExternalSyntheticLambda0 = new CommunalDreamStartable$$ExternalSyntheticLambda0();
        communalDreamStartable$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        FlowKt.launchIn(FlowKt.onEach(Utils.Companion.sampleFilter(this.startDream, distinctFlowImpl, communalDreamStartable$$ExternalSyntheticLambda0), new AnonymousClass4(null)), this.bgScope);
    }
}
