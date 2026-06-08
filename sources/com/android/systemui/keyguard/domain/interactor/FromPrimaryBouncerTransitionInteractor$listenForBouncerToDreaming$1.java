package com.android.systemui.keyguard.domain.interactor;

import android.util.Log;
import com.android.systemui.communal.domain.interactor.CommunalSceneInteractor;
import com.android.systemui.communal.shared.model.CommunalScenes;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.power.shared.model.WakefulnessModel;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class FromPrimaryBouncerTransitionInteractor$listenForBouncerToDreaming$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ FromPrimaryBouncerTransitionInteractor this$0;

    /* JADX INFO: renamed from: com.android.systemui.keyguard.domain.interactor.FromPrimaryBouncerTransitionInteractor$listenForBouncerToDreaming$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ FromPrimaryBouncerTransitionInteractor this$0;

        public /* synthetic */ AnonymousClass2(int i) {
            this.$r8$classId = i;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            Object objStartTransitionTo$default;
            KeyguardState keyguardState;
            switch (this.$r8$classId) {
                case 0:
                    ((Boolean) obj).getClass();
                    return (((Boolean) this.this$0.communalSceneInteractor.isIdleOnCommunal.$$delegate_0.getValue()).booleanValue() || (objStartTransitionTo$default = TransitionInteractor.startTransitionTo$default(this.this$0, KeyguardState.DREAMING, null, null, null, continuation, 14)) != CoroutineSingletons.COROUTINE_SUSPENDED) ? Unit.INSTANCE : objStartTransitionTo$default;
                case 1:
                    ((Boolean) obj).getClass();
                    FromPrimaryBouncerTransitionInteractor fromPrimaryBouncerTransitionInteractor = this.this$0;
                    boolean zIsAwake = ((WakefulnessModel) fromPrimaryBouncerTransitionInteractor.powerInteractor.detailedWakefulness.getValue()).isAwake();
                    KeyguardInteractor keyguardInteractor = fromPrimaryBouncerTransitionInteractor.keyguardInteractor;
                    boolean zBooleanValue = ((Boolean) keyguardInteractor.isDreaming.$$delegate_0.getValue()).booleanValue();
                    boolean zBooleanValue2 = ((Boolean) fromPrimaryBouncerTransitionInteractor.communalSceneInteractor.isIdleOnCommunal.$$delegate_0.getValue()).booleanValue();
                    boolean zBooleanValue3 = ((Boolean) keyguardInteractor.isKeyguardOccluded.getValue()).booleanValue();
                    boolean v2FlagEnabled = fromPrimaryBouncerTransitionInteractor.communalSettingsInteractor.repository.getV2FlagEnabled();
                    if (zIsAwake) {
                        keyguardState = (!zBooleanValue3 || zBooleanValue) ? (v2FlagEnabled || !zBooleanValue2) ? zBooleanValue ? KeyguardState.DREAMING : (v2FlagEnabled && zBooleanValue2) ? KeyguardState.GLANCEABLE_HUB : KeyguardState.LOCKSCREEN : KeyguardState.GLANCEABLE_HUB : KeyguardState.OCCLUDED;
                    } else {
                        Log.i("FromPrimaryBouncerTransitionInteractor", "Going back to sleeping state to correct an attempt to show bouncer");
                        keyguardState = (KeyguardState) keyguardInteractor.asleepKeyguardState.$$delegate_0.getValue();
                    }
                    KeyguardState keyguardState2 = keyguardState;
                    Unit unit = Unit.INSTANCE;
                    if (v2FlagEnabled && keyguardState2 != KeyguardState.GLANCEABLE_HUB && zBooleanValue2) {
                        CommunalSceneInteractor.changeScene$default(fromPrimaryBouncerTransitionInteractor.communalSceneInteractor, CommunalScenes.Blank, "bouncer no longer showing over GH", null, keyguardState2, 4);
                        return unit;
                    }
                    Object objStartTransitionTo$default2 = TransitionInteractor.startTransitionTo$default(this.this$0, keyguardState2, null, null, null, continuation, 14);
                    return objStartTransitionTo$default2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objStartTransitionTo$default2 : unit;
                default:
                    ((Boolean) obj).getClass();
                    FromPrimaryBouncerTransitionInteractor fromPrimaryBouncerTransitionInteractor2 = this.this$0;
                    CommunalSceneInteractor communalSceneInteractor = fromPrimaryBouncerTransitionInteractor2.communalSceneInteractor;
                    KeyguardInteractor keyguardInteractor2 = fromPrimaryBouncerTransitionInteractor2.keyguardInteractor;
                    boolean zBooleanValue4 = ((Boolean) communalSceneInteractor.isIdleOnCommunal.$$delegate_0.getValue()).booleanValue();
                    Unit unit2 = Unit.INSTANCE;
                    if (zBooleanValue4) {
                        CommunalSceneInteractor.changeScene$default(fromPrimaryBouncerTransitionInteractor2.communalSceneInteractor, CommunalScenes.Blank, "Sleep while primary bouncer showing over hub", null, (KeyguardState) keyguardInteractor2.asleepKeyguardState.$$delegate_0.getValue(), 4);
                        return unit2;
                    }
                    Object objStartTransitionTo$default3 = TransitionInteractor.startTransitionTo$default(fromPrimaryBouncerTransitionInteractor2, (KeyguardState) keyguardInteractor2.asleepKeyguardState.$$delegate_0.getValue(), null, null, "Sleep transition triggered", continuation, 6);
                    return objStartTransitionTo$default3 == CoroutineSingletons.COROUTINE_SUSPENDED ? objStartTransitionTo$default3 : unit2;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FromPrimaryBouncerTransitionInteractor$listenForBouncerToDreaming$1(FromPrimaryBouncerTransitionInteractor fromPrimaryBouncerTransitionInteractor, Continuation continuation) {
        super(2, continuation);
        this.this$0 = fromPrimaryBouncerTransitionInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new FromPrimaryBouncerTransitionInteractor$listenForBouncerToDreaming$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FromPrimaryBouncerTransitionInteractor$listenForBouncerToDreaming$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            FromPrimaryBouncerTransitionInteractor fromPrimaryBouncerTransitionInteractor = this.this$0;
            TransitionInteractor$filterRelevantKeyguardStateAnd$$inlined$filter$1 transitionInteractor$filterRelevantKeyguardStateAnd$$inlined$filter$1FilterRelevantKeyguardStateAnd = fromPrimaryBouncerTransitionInteractor.filterRelevantKeyguardStateAnd(fromPrimaryBouncerTransitionInteractor.keyguardInteractor.isDreaming, new FromAlternateBouncerTransitionInteractor$listenForAlternateBouncerToPrimaryBouncer$1$$ExternalSyntheticLambda0());
            FromPrimaryBouncerTransitionInteractor fromPrimaryBouncerTransitionInteractor2 = this.this$0;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(0);
            anonymousClass2.this$0 = fromPrimaryBouncerTransitionInteractor2;
            VarHandle.storeStoreFence();
            this.label = 1;
            if (transitionInteractor$filterRelevantKeyguardStateAnd$$inlined$filter$1FilterRelevantKeyguardStateAnd.collect(anonymousClass2, this) == coroutineSingletons) {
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
