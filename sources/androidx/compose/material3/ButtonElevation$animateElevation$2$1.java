package androidx.compose.material3;

import androidx.compose.animation.core.Animatable;
import androidx.compose.foundation.interaction.Interaction;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class ButtonElevation$animateElevation$2$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Animatable $animatable;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ Interaction $interaction;
    final /* synthetic */ float $target;
    int label;
    final /* synthetic */ ButtonElevation this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ButtonElevation$animateElevation$2$1(Animatable animatable, float f, boolean z, ButtonElevation buttonElevation, Interaction interaction, Continuation continuation) {
        super(2, continuation);
        this.$animatable = animatable;
        this.$target = f;
        this.$enabled = z;
        this.this$0 = buttonElevation;
        this.$interaction = interaction;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ButtonElevation$animateElevation$2$1(this.$animatable, this.$target, this.$enabled, this.this$0, this.$interaction, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ButtonElevation$animateElevation$2$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0043, code lost:
    
        if (r6.snapTo(r1, r5) == r0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0091, code lost:
    
        if (androidx.compose.material3.internal.ElevationKt.m316animateElevationrAjV9yQ(r1, r3, r6, r4, r5) == r0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0093, code lost:
    
        return r0;
     */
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
            if (r1 == 0) goto L1a
            if (r1 == r3) goto L15
            if (r1 != r2) goto Ld
            goto L15
        Ld:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L15:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L94
        L1a:
            kotlin.ResultKt.throwOnFailure(r6)
            androidx.compose.animation.core.Animatable r6 = r5.$animatable
            androidx.compose.runtime.ParcelableSnapshotMutableState r6 = r6.targetValue$delegate
            java.lang.Object r6 = r6.getValue()
            androidx.compose.ui.unit.Dp r6 = (androidx.compose.ui.unit.Dp) r6
            float r6 = r6.value
            float r1 = r5.$target
            boolean r6 = androidx.compose.ui.unit.Dp.m740equalsimpl0(r6, r1)
            if (r6 != 0) goto L94
            boolean r6 = r5.$enabled
            if (r6 != 0) goto L46
            androidx.compose.animation.core.Animatable r6 = r5.$animatable
            float r1 = r5.$target
            androidx.compose.ui.unit.Dp r1 = androidx.compose.ui.unit.Dp.m738boximpl(r1)
            r5.label = r3
            java.lang.Object r5 = r6.snapTo(r1, r5)
            if (r5 != r0) goto L94
            goto L93
        L46:
            androidx.compose.animation.core.Animatable r6 = r5.$animatable
            androidx.compose.runtime.ParcelableSnapshotMutableState r6 = r6.targetValue$delegate
            java.lang.Object r6 = r6.getValue()
            androidx.compose.ui.unit.Dp r6 = (androidx.compose.ui.unit.Dp) r6
            float r6 = r6.value
            androidx.compose.material3.ButtonElevation r1 = r5.this$0
            float r1 = r1.pressedElevation
            boolean r1 = androidx.compose.ui.unit.Dp.m740equalsimpl0(r6, r1)
            if (r1 == 0) goto L64
            androidx.compose.foundation.interaction.PressInteraction$Press r6 = new androidx.compose.foundation.interaction.PressInteraction$Press
            r3 = 0
            r6.<init>(r3)
            goto L85
        L64:
            androidx.compose.material3.ButtonElevation r1 = r5.this$0
            float r1 = r1.hoveredElevation
            boolean r1 = androidx.compose.ui.unit.Dp.m740equalsimpl0(r6, r1)
            if (r1 == 0) goto L74
            androidx.compose.foundation.interaction.HoverInteraction$Enter r6 = new androidx.compose.foundation.interaction.HoverInteraction$Enter
            r6.<init>()
            goto L85
        L74:
            androidx.compose.material3.ButtonElevation r1 = r5.this$0
            float r1 = r1.focusedElevation
            boolean r6 = androidx.compose.ui.unit.Dp.m740equalsimpl0(r6, r1)
            if (r6 == 0) goto L84
            androidx.compose.foundation.interaction.FocusInteraction$Focus r6 = new androidx.compose.foundation.interaction.FocusInteraction$Focus
            r6.<init>()
            goto L85
        L84:
            r6 = 0
        L85:
            androidx.compose.animation.core.Animatable r1 = r5.$animatable
            float r3 = r5.$target
            androidx.compose.foundation.interaction.Interaction r4 = r5.$interaction
            r5.label = r2
            java.lang.Object r5 = androidx.compose.material3.internal.ElevationKt.m316animateElevationrAjV9yQ(r1, r3, r6, r4, r5)
            if (r5 != r0) goto L94
        L93:
            return r0
        L94:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.ButtonElevation$animateElevation$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
