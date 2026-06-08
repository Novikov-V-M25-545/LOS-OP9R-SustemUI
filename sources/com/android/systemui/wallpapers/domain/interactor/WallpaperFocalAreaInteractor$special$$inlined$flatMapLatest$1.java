package com.android.systemui.wallpapers.domain.interactor;

import com.android.compose.animation.scene.ContentKey;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.scene.shared.model.Scenes;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class WallpaperFocalAreaInteractor$special$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ WallpaperFocalAreaInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WallpaperFocalAreaInteractor$special$$inlined$flatMapLatest$1(WallpaperFocalAreaInteractor wallpaperFocalAreaInteractor, Continuation continuation) {
        super(3, continuation);
        this.this$0 = wallpaperFocalAreaInteractor;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        WallpaperFocalAreaInteractor$special$$inlined$flatMapLatest$1 wallpaperFocalAreaInteractor$special$$inlined$flatMapLatest$1 = new WallpaperFocalAreaInteractor$special$$inlined$flatMapLatest$1(this.this$0, (Continuation) obj3);
        wallpaperFocalAreaInteractor$special$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        wallpaperFocalAreaInteractor$special$$inlined$flatMapLatest$1.L$1 = obj2;
        return wallpaperFocalAreaInteractor$special$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow flowOnStart;
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        int i2 = 1;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (((Boolean) obj2).booleanValue()) {
                StateFlow stateFlow = this.this$0.keyguardTransitionInteractor.startedKeyguardTransitionStep;
                WallpaperFocalAreaInteractor$shouldCollectFocalArea$lambda$4$$inlined$map$2 wallpaperFocalAreaInteractor$shouldCollectFocalArea$lambda$4$$inlined$map$2 = new WallpaperFocalAreaInteractor$shouldCollectFocalArea$lambda$4$$inlined$map$2(0);
                wallpaperFocalAreaInteractor$shouldCollectFocalArea$lambda$4$$inlined$map$2.$this_unsafeTransform$inlined = stateFlow;
                VarHandle.storeStoreFence();
                Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(wallpaperFocalAreaInteractor$shouldCollectFocalArea$lambda$4$$inlined$map$2);
                KeyguardTransitionInteractor keyguardTransitionInteractor = this.this$0.keyguardTransitionInteractor;
                Edge.Companion companion = Edge.Companion;
                Edge.Companion.m2319create((ContentKey) Scenes.Lockscreen, (KeyguardState) null);
                Edge.StateToState stateToStateCreate$default = Edge.Companion.create$default(null, KeyguardState.LOCKSCREEN, 1);
                keyguardTransitionInteractor.getClass();
                Flow flowTransition = keyguardTransitionInteractor.transition(stateToStateCreate$default);
                WallpaperFocalAreaInteractor$shouldCollectFocalArea$lambda$4$$inlined$map$2 wallpaperFocalAreaInteractor$shouldCollectFocalArea$lambda$4$$inlined$map$22 = new WallpaperFocalAreaInteractor$shouldCollectFocalArea$lambda$4$$inlined$map$2(i2);
                wallpaperFocalAreaInteractor$shouldCollectFocalArea$lambda$4$$inlined$map$22.$this_unsafeTransform$inlined = flowTransition;
                VarHandle.storeStoreFence();
                WallpaperFocalAreaInteractor$special$$inlined$filter$2 wallpaperFocalAreaInteractor$special$$inlined$filter$2 = new WallpaperFocalAreaInteractor$special$$inlined$filter$2(i2);
                wallpaperFocalAreaInteractor$special$$inlined$filter$2.$this_unsafeTransform$inlined = wallpaperFocalAreaInteractor$shouldCollectFocalArea$lambda$4$$inlined$map$22;
                VarHandle.storeStoreFence();
                flowOnStart = FlowKt.onStart(FlowKt.merge(flowDistinctUntilChanged, wallpaperFocalAreaInteractor$special$$inlined$filter$2), new WallpaperFocalAreaInteractor$shouldCollectFocalArea$1$5(2, null));
            } else {
                flowOnStart = FlowKt.flowOf(Boolean.FALSE);
            }
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flowOnStart, this) == coroutineSingletons) {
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
