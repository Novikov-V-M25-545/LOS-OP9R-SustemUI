package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.animation.core.Animatable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class MediaKt$SeekBarTrack$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Animatable $animatedWaveOffset;
    final /* synthetic */ boolean $isSquiggly;
    final /* synthetic */ float $waveLength;
    final /* synthetic */ float $waveSpeedDpPerSec;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaKt$SeekBarTrack$1$1(boolean z, Animatable animatable, float f, float f2, Continuation continuation) {
        super(2, continuation);
        this.$isSquiggly = z;
        this.$animatedWaveOffset = animatable;
        this.$waveLength = f;
        this.$waveSpeedDpPerSec = f2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MediaKt$SeekBarTrack$1$1(this.$isSquiggly, this.$animatedWaveOffset, this.$waveLength, this.$waveSpeedDpPerSec, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MediaKt$SeekBarTrack$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0062, code lost:
    
        if (androidx.compose.animation.core.Animatable.animateTo$default(r4, r5, r6, null, null, r11, 12) != r0) goto L18;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r11.label
            r2 = 1
            r3 = 2
            if (r1 == 0) goto L1c
            if (r1 == r2) goto L18
            if (r1 != r3) goto L10
            kotlin.ResultKt.throwOnFailure(r12)
            goto L65
        L10:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L18:
            kotlin.ResultKt.throwOnFailure(r12)
            goto L34
        L1c:
            kotlin.ResultKt.throwOnFailure(r12)
            boolean r12 = r11.$isSquiggly
            if (r12 == 0) goto L65
            androidx.compose.animation.core.Animatable r12 = r11.$animatedWaveOffset
            java.lang.Float r1 = new java.lang.Float
            r4 = 0
            r1.<init>(r4)
            r11.label = r2
            java.lang.Object r12 = r12.snapTo(r1, r11)
            if (r12 != r0) goto L34
            goto L64
        L34:
            androidx.compose.animation.core.Animatable r4 = r11.$animatedWaveOffset
            java.lang.Float r5 = new java.lang.Float
            r12 = 1065353216(0x3f800000, float:1.0)
            r5.<init>(r12)
            r12 = 1000(0x3e8, float:1.401E-42)
            float r12 = (float) r12
            float r1 = r11.$waveLength
            float r2 = r11.$waveSpeedDpPerSec
            float r1 = r1 / r2
            float r1 = r1 * r12
            int r12 = (int) r1
            r1 = 0
            androidx.compose.animation.core.EasingKt$$ExternalSyntheticLambda0 r2 = androidx.compose.animation.core.EasingKt.LinearEasing
            androidx.compose.animation.core.TweenSpec r12 = androidx.compose.animation.core.AnimationSpecKt.tween$default(r12, r1, r2, r3)
            androidx.compose.animation.core.RepeatMode r1 = androidx.compose.animation.core.RepeatMode.Restart
            r6 = 0
            r2 = 4
            androidx.compose.animation.core.InfiniteRepeatableSpec r6 = androidx.compose.animation.core.AnimationSpecKt.m13infiniteRepeatable9IiC70o$default(r12, r1, r6, r2)
            r11.label = r3
            r7 = 0
            r8 = 0
            r10 = 12
            r9 = r11
            java.lang.Object r11 = androidx.compose.animation.core.Animatable.animateTo$default(r4, r5, r6, r7, r8, r9, r10)
            if (r11 != r0) goto L65
        L64:
            return r0
        L65:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.remedia.ui.compose.MediaKt$SeekBarTrack$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
