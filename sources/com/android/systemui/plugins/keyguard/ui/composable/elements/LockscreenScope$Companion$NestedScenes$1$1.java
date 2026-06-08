package com.android.systemui.plugins.keyguard.ui.composable.elements;

import com.android.compose.animation.scene.MutableSceneTransitionLayoutState;
import com.android.compose.animation.scene.SceneKey;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class LockscreenScope$Companion$NestedScenes$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ CoroutineScope $coroutineScope;
    final /* synthetic */ SceneKey $sceneKey;
    final /* synthetic */ MutableSceneTransitionLayoutState $sceneState;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LockscreenScope$Companion$NestedScenes$1$1(MutableSceneTransitionLayoutState mutableSceneTransitionLayoutState, SceneKey sceneKey, CoroutineScope coroutineScope, Continuation continuation) {
        super(2, continuation);
        this.$sceneState = mutableSceneTransitionLayoutState;
        this.$sceneKey = sceneKey;
        this.$coroutineScope = coroutineScope;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new LockscreenScope$Companion$NestedScenes$1$1(this.$sceneState, this.$sceneKey, this.$coroutineScope, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        MutableSceneTransitionLayoutState.setTargetScene$default(this.$sceneState, this.$sceneKey, this.$coroutineScope);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((LockscreenScope$Companion$NestedScenes$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
