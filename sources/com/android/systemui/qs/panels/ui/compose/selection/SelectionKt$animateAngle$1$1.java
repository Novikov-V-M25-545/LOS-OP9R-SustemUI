package com.android.systemui.qs.panels.ui.compose.selection;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.Transition;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class SelectionKt$animateAngle$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Animatable $animatable;
    final /* synthetic */ Decoration $target;
    final /* synthetic */ Transition $this_animateAngle;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectionKt$animateAngle$1$1(Decoration decoration, Transition transition, Animatable animatable, Continuation continuation) {
        super(2, continuation);
        this.$target = decoration;
        this.$this_animateAngle = transition;
        this.$animatable = animatable;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SelectionKt$animateAngle$1$1(this.$target, this.$this_animateAngle, this.$animatable, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SelectionKt$animateAngle$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0041, code lost:
    
        if (r11.snapTo(r2, r10) == r0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0061, code lost:
    
        if (androidx.compose.animation.core.Animatable.animateTo$default(r3, r4, null, null, null, r10, 14) == r0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0063, code lost:
    
        return r0;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r10.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L19
            if (r1 == r3) goto L15
            if (r1 != r2) goto Ld
            goto L15
        Ld:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L15:
            kotlin.ResultKt.throwOnFailure(r11)
            goto L6a
        L19:
            kotlin.ResultKt.throwOnFailure(r11)
            com.android.systemui.qs.panels.ui.compose.selection.Decoration r11 = r10.$target
            boolean r11 = r11 instanceof com.android.systemui.qs.panels.ui.compose.selection.VisibleDecoration
            if (r11 == 0) goto L6a
            androidx.compose.animation.core.Transition r11 = r10.$this_animateAngle
            java.lang.Object r11 = r11.getCurrentState()
            com.android.systemui.qs.panels.ui.compose.selection.Decoration r11 = (com.android.systemui.qs.panels.ui.compose.selection.Decoration) r11
            boolean r1 = r11 instanceof com.android.systemui.qs.panels.ui.compose.selection.NoDecoration
            if (r1 == 0) goto L44
            androidx.compose.animation.core.Animatable r11 = r10.$animatable
            com.android.systemui.qs.panels.ui.compose.selection.Decoration r1 = r10.$target
            com.android.systemui.qs.panels.ui.compose.selection.VisibleDecoration r1 = (com.android.systemui.qs.panels.ui.compose.selection.VisibleDecoration) r1
            float r1 = r1.angle
            java.lang.Float r2 = new java.lang.Float
            r2.<init>(r1)
            r10.label = r3
            java.lang.Object r10 = r11.snapTo(r2, r10)
            if (r10 != r0) goto L6a
            goto L63
        L44:
            boolean r11 = r11 instanceof com.android.systemui.qs.panels.ui.compose.selection.VisibleDecoration
            if (r11 == 0) goto L64
            androidx.compose.animation.core.Animatable r3 = r10.$animatable
            com.android.systemui.qs.panels.ui.compose.selection.Decoration r11 = r10.$target
            com.android.systemui.qs.panels.ui.compose.selection.VisibleDecoration r11 = (com.android.systemui.qs.panels.ui.compose.selection.VisibleDecoration) r11
            float r11 = r11.angle
            java.lang.Float r4 = new java.lang.Float
            r4.<init>(r11)
            r10.label = r2
            r5 = 0
            r6 = 0
            r7 = 0
            r9 = 14
            r8 = r10
            java.lang.Object r10 = androidx.compose.animation.core.Animatable.animateTo$default(r3, r4, r5, r6, r7, r8, r9)
            if (r10 != r0) goto L6a
        L63:
            return r0
        L64:
            kotlin.NoWhenBranchMatchedException r10 = new kotlin.NoWhenBranchMatchedException
            r10.<init>()
            throw r10
        L6a:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.panels.ui.compose.selection.SelectionKt$animateAngle$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
