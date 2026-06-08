package com.android.systemui.scene.domain.interactor;

import com.android.compose.animation.scene.ObservableTransitionState;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.scene.shared.logger.SceneLogger$$ExternalSyntheticLambda1;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class SceneInteractor$transitionState$1 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ SceneInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SceneInteractor$transitionState$1(SceneInteractor sceneInteractor, Continuation continuation) {
        super(2, continuation);
        this.this$0 = sceneInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        SceneInteractor$transitionState$1 sceneInteractor$transitionState$1 = new SceneInteractor$transitionState$1(this.this$0, continuation);
        sceneInteractor$transitionState$1.L$0 = obj;
        return sceneInteractor$transitionState$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        SceneInteractor$transitionState$1 sceneInteractor$transitionState$1 = (SceneInteractor$transitionState$1) create((ObservableTransitionState) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        sceneInteractor$transitionState$1.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ObservableTransitionState observableTransitionState = (ObservableTransitionState) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        LogBuffer logBuffer = this.this$0.logger.logBuffer;
        if (observableTransitionState instanceof ObservableTransitionState.Transition) {
            LogMessage logMessageObtain = logBuffer.obtain("SceneFramework", LogLevel.INFO, new SceneLogger$$ExternalSyntheticLambda1(0), null);
            ObservableTransitionState.Transition transition = (ObservableTransitionState.Transition) observableTransitionState;
            LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
            logMessageImpl.str1 = transition.fromContent.toString();
            logMessageImpl.str2 = transition.toContent.toString();
            logBuffer.commit(logMessageObtain);
        } else {
            if (!(observableTransitionState instanceof ObservableTransitionState.Idle)) {
                throw new NoWhenBranchMatchedException();
            }
            LogMessage logMessageObtain2 = logBuffer.obtain("SceneFramework", LogLevel.INFO, new SceneLogger$$ExternalSyntheticLambda1(1), null);
            ObservableTransitionState.Idle idle = (ObservableTransitionState.Idle) observableTransitionState;
            LogMessageImpl logMessageImpl2 = (LogMessageImpl) logMessageObtain2;
            logMessageImpl2.str1 = idle.currentScene.toString();
            logMessageImpl2.str2 = CollectionsKt.joinToString$default(idle.currentOverlays, null, null, null, null, 63);
            logBuffer.commit(logMessageObtain2);
        }
        return Unit.INSTANCE;
    }
}
