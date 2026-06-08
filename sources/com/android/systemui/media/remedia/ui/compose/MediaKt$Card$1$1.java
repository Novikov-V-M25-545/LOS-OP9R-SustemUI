package com.android.systemui.media.remedia.ui.compose;

import com.android.compose.animation.scene.MutableSceneTransitionLayoutState;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class MediaKt$Card$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ MediaPresentationStyle $presentationStyle;
    final /* synthetic */ MutableSceneTransitionLayoutState $stlState;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaKt$Card$1$1(MutableSceneTransitionLayoutState mutableSceneTransitionLayoutState, MediaPresentationStyle mediaPresentationStyle, Continuation continuation) {
        super(2, continuation);
        this.$stlState = mutableSceneTransitionLayoutState;
        this.$presentationStyle = mediaPresentationStyle;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        MediaKt$Card$1$1 mediaKt$Card$1$1 = new MediaKt$Card$1$1(this.$stlState, this.$presentationStyle, continuation);
        mediaKt$Card$1$1.L$0 = obj;
        return mediaKt$Card$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        MediaKt$Card$1$1 mediaKt$Card$1$1 = (MediaKt$Card$1$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        mediaKt$Card$1$1.invokeSuspend(unit);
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
        MutableSceneTransitionLayoutState.setTargetScene$default(this.$stlState, MediaKt.toScene(this.$presentationStyle), coroutineScope);
        return Unit.INSTANCE;
    }
}
