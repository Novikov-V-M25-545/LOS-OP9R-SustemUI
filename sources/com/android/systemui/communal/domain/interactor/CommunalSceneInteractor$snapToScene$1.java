package com.android.systemui.communal.domain.interactor;

import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.scene.shared.model.SceneDataSource;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class CommunalSceneInteractor$snapToScene$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ long $delayMillis;
    final /* synthetic */ KeyguardState $keyguardState;
    final /* synthetic */ String $loggingReason;
    final /* synthetic */ SceneKey $newScene;
    int label;
    final /* synthetic */ CommunalSceneInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommunalSceneInteractor$snapToScene$1(CommunalSceneInteractor communalSceneInteractor, SceneKey sceneKey, String str, long j, KeyguardState keyguardState, Continuation continuation) {
        super(2, continuation);
        this.this$0 = communalSceneInteractor;
        this.$newScene = sceneKey;
        this.$loggingReason = str;
        this.$delayMillis = j;
        this.$keyguardState = keyguardState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new CommunalSceneInteractor$snapToScene$1(this.this$0, this.$newScene, this.$loggingReason, this.$delayMillis, this.$keyguardState, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CommunalSceneInteractor$snapToScene$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            long j = this.$delayMillis;
            this.label = 1;
            if (DelayKt.delay(j, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        boolean zAreEqual = Intrinsics.areEqual(this.this$0.currentScene.$$delegate_0.getValue(), this.$newScene);
        Unit unit = Unit.INSTANCE;
        if (zAreEqual) {
            return unit;
        }
        CommunalSceneInteractor communalSceneInteractor = this.this$0;
        communalSceneInteractor.logger.logSceneChangeRequested((SceneKey) communalSceneInteractor.currentScene.$$delegate_0.getValue(), this.$newScene, this.$loggingReason, true);
        CommunalSceneInteractor.access$notifyListeners(this.this$0, this.$newScene, this.$keyguardState);
        SceneDataSource.instantlyTransitionTo$default(this.this$0.repository, this.$newScene, null, 2);
        return unit;
    }
}
