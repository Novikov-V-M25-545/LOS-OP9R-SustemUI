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
final class SelectionKt$animateColor$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Animatable $animatable;
    final /* synthetic */ Decoration $target;
    final /* synthetic */ Transition $this_animateColor;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectionKt$animateColor$1$1(Decoration decoration, Transition transition, Animatable animatable, Continuation continuation) {
        super(2, continuation);
        this.$target = decoration;
        this.$this_animateColor = transition;
        this.$animatable = animatable;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SelectionKt$animateColor$1$1(this.$target, this.$this_animateColor, this.$animatable, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SelectionKt$animateColor$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0040, code lost:
    
        if (r11.snapTo(r1, r10) == r0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005f, code lost:
    
        if (androidx.compose.animation.core.Animatable.animateTo$default(r3, r4, null, null, null, r10, 14) == r0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0061, code lost:
    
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
            goto L68
        L19:
            kotlin.ResultKt.throwOnFailure(r11)
            com.android.systemui.qs.panels.ui.compose.selection.Decoration r11 = r10.$target
            boolean r11 = r11 instanceof com.android.systemui.qs.panels.ui.compose.selection.VisibleDecoration
            if (r11 == 0) goto L68
            androidx.compose.animation.core.Transition r11 = r10.$this_animateColor
            java.lang.Object r11 = r11.getCurrentState()
            com.android.systemui.qs.panels.ui.compose.selection.Decoration r11 = (com.android.systemui.qs.panels.ui.compose.selection.Decoration) r11
            boolean r1 = r11 instanceof com.android.systemui.qs.panels.ui.compose.selection.NoDecoration
            if (r1 == 0) goto L43
            androidx.compose.animation.core.Animatable r11 = r10.$animatable
            com.android.systemui.qs.panels.ui.compose.selection.Decoration r1 = r10.$target
            com.android.systemui.qs.panels.ui.compose.selection.VisibleDecoration r1 = (com.android.systemui.qs.panels.ui.compose.selection.VisibleDecoration) r1
            long r1 = r1.color
            androidx.compose.ui.graphics.Color r1 = androidx.compose.ui.graphics.Color.m434boximpl(r1)
            r10.label = r3
            java.lang.Object r10 = r11.snapTo(r1, r10)
            if (r10 != r0) goto L68
            goto L61
        L43:
            boolean r11 = r11 instanceof com.android.systemui.qs.panels.ui.compose.selection.VisibleDecoration
            if (r11 == 0) goto L62
            androidx.compose.animation.core.Animatable r3 = r10.$animatable
            com.android.systemui.qs.panels.ui.compose.selection.Decoration r11 = r10.$target
            com.android.systemui.qs.panels.ui.compose.selection.VisibleDecoration r11 = (com.android.systemui.qs.panels.ui.compose.selection.VisibleDecoration) r11
            long r4 = r11.color
            androidx.compose.ui.graphics.Color r4 = androidx.compose.ui.graphics.Color.m434boximpl(r4)
            r10.label = r2
            r5 = 0
            r6 = 0
            r7 = 0
            r9 = 14
            r8 = r10
            java.lang.Object r10 = androidx.compose.animation.core.Animatable.animateTo$default(r3, r4, r5, r6, r7, r8, r9)
            if (r10 != r0) goto L68
        L61:
            return r0
        L62:
            kotlin.NoWhenBranchMatchedException r10 = new kotlin.NoWhenBranchMatchedException
            r10.<init>()
            throw r10
        L68:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.panels.ui.compose.selection.SelectionKt$animateColor$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
