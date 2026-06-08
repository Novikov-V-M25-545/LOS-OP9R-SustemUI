package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.runtime.State;
import com.android.systemui.qs.panels.ui.viewmodel.BounceableTileViewModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class TileKt$Tile$3$3$2$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ boolean $bounceContainer;
    final /* synthetic */ BounceableTileViewModel $contentBounceable;
    final /* synthetic */ State $currentBounceableInfo$delegate;
    final /* synthetic */ boolean $iconOnly;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TileKt$Tile$3$3$2$1$1(boolean z, BounceableTileViewModel bounceableTileViewModel, boolean z2, State state, Continuation continuation) {
        super(2, continuation);
        this.$bounceContainer = z;
        this.$contentBounceable = bounceableTileViewModel;
        this.$iconOnly = z2;
        this.$currentBounceableInfo$delegate = state;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new TileKt$Tile$3$3$2$1$1(this.$bounceContainer, this.$contentBounceable, this.$iconOnly, this.$currentBounceableInfo$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TileKt$Tile$3$3$2$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x008f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0090 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r5.label
            r2 = 2
            r3 = 1
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            kotlin.ResultKt.throwOnFailure(r6)
            return r4
        L12:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L1a:
            kotlin.ResultKt.throwOnFailure(r6)
            return r4
        L1e:
            kotlin.ResultKt.throwOnFailure(r6)
            boolean r6 = r5.$bounceContainer
            if (r6 == 0) goto L4e
            androidx.compose.runtime.State r6 = r5.$currentBounceableInfo$delegate
            java.lang.Object r6 = r6.getValue()
            com.android.systemui.qs.panels.ui.compose.BounceableInfo r6 = (com.android.systemui.qs.panels.ui.compose.BounceableInfo) r6
            if (r6 == 0) goto L90
            com.android.systemui.qs.panels.ui.viewmodel.BounceableTileViewModel r6 = r6.bounceable
            if (r6 == 0) goto L90
            r5.label = r3
            androidx.compose.animation.core.Animatable r6 = r6.animatableContainerBounce
            float r1 = com.android.systemui.qs.panels.ui.viewmodel.BounceableTileViewModel.ContainerBounceAtRest
            androidx.compose.ui.unit.Dp r1 = androidx.compose.ui.unit.Dp.m738boximpl(r1)
            float r2 = com.android.systemui.qs.panels.ui.viewmodel.BounceableTileViewModel.BounceSize
            androidx.compose.ui.unit.Dp r2 = androidx.compose.ui.unit.Dp.m738boximpl(r2)
            java.lang.Object r5 = com.android.systemui.qs.panels.ui.viewmodel.BounceableTileViewModel.animateBounce(r6, r1, r2, r5)
            if (r5 != r0) goto L4a
            goto L4b
        L4a:
            r5 = r4
        L4b:
            if (r5 != r0) goto L90
            goto L8f
        L4e:
            com.android.systemui.qs.panels.ui.viewmodel.BounceableTileViewModel r6 = r5.$contentBounceable
            boolean r1 = r5.$iconOnly
            r5.label = r2
            r2 = 1065353216(0x3f800000, float:1.0)
            if (r1 == 0) goto L74
            androidx.compose.animation.core.Animatable r6 = r6.animatableIconBounceScale
            java.lang.Float r1 = new java.lang.Float
            r1.<init>(r2)
            java.lang.Float r2 = new java.lang.Float
            r3 = 1066192077(0x3f8ccccd, float:1.1)
            r2.<init>(r3)
            java.lang.Object r5 = com.android.systemui.qs.panels.ui.viewmodel.BounceableTileViewModel.animateBounce(r6, r1, r2, r5)
            if (r5 != r0) goto L6e
            goto L6f
        L6e:
            r5 = r4
        L6f:
            if (r5 != r0) goto L72
            goto L8d
        L72:
            r5 = r4
            goto L8d
        L74:
            androidx.compose.animation.core.Animatable r6 = r6.animatableTextBounceScale
            java.lang.Float r1 = new java.lang.Float
            r1.<init>(r2)
            java.lang.Float r2 = new java.lang.Float
            r3 = 1065856532(0x3f87ae14, float:1.06)
            r2.<init>(r3)
            java.lang.Object r5 = com.android.systemui.qs.panels.ui.viewmodel.BounceableTileViewModel.animateBounce(r6, r1, r2, r5)
            if (r5 != r0) goto L8a
            goto L8b
        L8a:
            r5 = r4
        L8b:
            if (r5 != r0) goto L72
        L8d:
            if (r5 != r0) goto L90
        L8f:
            return r0
        L90:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.panels.ui.compose.infinitegrid.TileKt$Tile$3$3$2$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
