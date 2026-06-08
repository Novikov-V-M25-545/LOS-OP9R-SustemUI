package com.airbnb.lottie.compose;

import android.content.Context;
import android.provider.Settings;
import androidx.compose.foundation.MutatorMutex;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.compose.LottieClipSpec;
import com.airbnb.lottie.utils.Utils;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class AnimateLottieCompositionAsStateKt {
    public static final LottieAnimatable animateLottieCompositionAsState(LottieComposition lottieComposition, boolean z, LottieClipSpec.Frame frame, int i, Composer composer, int i2, int i3) {
        boolean z2 = (i3 & 2) != 0 ? true : z;
        boolean z3 = (i3 & 4) != 0;
        LottieClipSpec.Frame frame2 = (i3 & 16) != 0 ? null : frame;
        LottieCancellationBehavior lottieCancellationBehavior = LottieCancellationBehavior.Immediately;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("com.airbnb.lottie.compose.animateLottieCompositionAsState (animateLottieCompositionAsState.kt:54)");
        }
        if (i <= 0) {
            throw new IllegalArgumentException(ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(i, "Iterations must be a positive number (", ").").toString());
        }
        if (Math.abs(1.0f) > Float.MAX_VALUE) {
            throw new IllegalArgumentException(("Speed must be a finite number. It is 1.0.").toString());
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("com.airbnb.lottie.compose.rememberLottieAnimatable (LottieAnimatable.kt:28)");
        }
        Object objRememberedValue = composer.rememberedValue();
        Composer.Companion companion = Composer.Companion;
        Object obj = objRememberedValue;
        if (objRememberedValue == companion.getEmpty()) {
            LottieAnimatableImpl lottieAnimatableImpl = new LottieAnimatableImpl();
            Boolean bool = Boolean.FALSE;
            lottieAnimatableImpl.isPlaying$delegate = SnapshotStateKt.mutableStateOf$default(bool);
            lottieAnimatableImpl.iteration$delegate = SnapshotStateKt.mutableStateOf$default(1);
            lottieAnimatableImpl.iterations$delegate = SnapshotStateKt.mutableStateOf$default(1);
            lottieAnimatableImpl.reverseOnRepeat$delegate = SnapshotStateKt.mutableStateOf$default(bool);
            lottieAnimatableImpl.clipSpec$delegate = SnapshotStateKt.mutableStateOf$default(null);
            lottieAnimatableImpl.speed$delegate = SnapshotStateKt.mutableStateOf$default(Float.valueOf(1.0f));
            lottieAnimatableImpl.useCompositionFrameRate$delegate = SnapshotStateKt.mutableStateOf$default(bool);
            LottieAnimatableImpl$$ExternalSyntheticLambda2 lottieAnimatableImpl$$ExternalSyntheticLambda2 = new LottieAnimatableImpl$$ExternalSyntheticLambda2(0);
            lottieAnimatableImpl$$ExternalSyntheticLambda2.f$0 = lottieAnimatableImpl;
            VarHandle.storeStoreFence();
            lottieAnimatableImpl.frameSpeed$delegate = SnapshotStateKt.derivedStateOf(lottieAnimatableImpl$$ExternalSyntheticLambda2);
            lottieAnimatableImpl.composition$delegate = SnapshotStateKt.mutableStateOf$default(null);
            Float fValueOf = Float.valueOf(0.0f);
            lottieAnimatableImpl.progressRaw$delegate = SnapshotStateKt.mutableStateOf$default(fValueOf);
            lottieAnimatableImpl.progress$delegate = SnapshotStateKt.mutableStateOf$default(fValueOf);
            lottieAnimatableImpl.lastFrameNanos$delegate = SnapshotStateKt.mutableStateOf$default(Long.MIN_VALUE);
            LottieAnimatableImpl$$ExternalSyntheticLambda2 lottieAnimatableImpl$$ExternalSyntheticLambda22 = new LottieAnimatableImpl$$ExternalSyntheticLambda2(1);
            lottieAnimatableImpl$$ExternalSyntheticLambda22.f$0 = lottieAnimatableImpl;
            VarHandle.storeStoreFence();
            lottieAnimatableImpl.endProgress$delegate = SnapshotStateKt.derivedStateOf(lottieAnimatableImpl$$ExternalSyntheticLambda22);
            LottieAnimatableImpl$$ExternalSyntheticLambda2 lottieAnimatableImpl$$ExternalSyntheticLambda23 = new LottieAnimatableImpl$$ExternalSyntheticLambda2(2);
            lottieAnimatableImpl$$ExternalSyntheticLambda23.f$0 = lottieAnimatableImpl;
            VarHandle.storeStoreFence();
            SnapshotStateKt.derivedStateOf(lottieAnimatableImpl$$ExternalSyntheticLambda23);
            lottieAnimatableImpl.mutex = new MutatorMutex();
            VarHandle.storeStoreFence();
            composer.updateRememberedValue(lottieAnimatableImpl);
            obj = lottieAnimatableImpl;
        }
        LottieAnimatable lottieAnimatable = (LottieAnimatable) obj;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        Object objRememberedValue2 = composer.rememberedValue();
        if (objRememberedValue2 == companion.getEmpty()) {
            objRememberedValue2 = SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(z2));
            composer.updateRememberedValue(objRememberedValue2);
        }
        MutableState mutableState = (MutableState) objRememberedValue2;
        composer.startReplaceGroup(-133180183);
        Context context = (Context) composer.consume(AndroidCompositionLocals_androidKt.LocalContext);
        Utils.AnonymousClass1 anonymousClass1 = Utils.threadLocalPathMeasure;
        float f = 1.0f / Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f);
        composer.endReplaceGroup();
        Object[] objArr = {lottieComposition, Boolean.valueOf(z2), frame2, Float.valueOf(f), Integer.valueOf(i)};
        boolean z4 = z3;
        LottieClipSpec.Frame frame3 = frame2;
        boolean zChanged = composer.changed(z2) | ((((i2 & 896) ^ 384) > 256 && composer.changed(z3)) || (i2 & 384) == 256) | composer.changed(lottieAnimatable) | composer.changedInstance(lottieComposition) | ((((3670016 & i2) ^ 1572864) > 1048576 && composer.changed(i)) || (i2 & 1572864) == 1048576) | composer.changed(false) | composer.changed(f) | composer.changed(frame2) | composer.changed(lottieCancellationBehavior.ordinal()) | composer.changed(false);
        Object objRememberedValue3 = composer.rememberedValue();
        if (zChanged || objRememberedValue3 == companion.getEmpty()) {
            Object animateLottieCompositionAsStateKt$animateLottieCompositionAsState$3$1 = new AnimateLottieCompositionAsStateKt$animateLottieCompositionAsState$3$1(z2, z4, lottieAnimatable, lottieComposition, i, false, f, frame3, lottieCancellationBehavior, false, mutableState, null);
            composer.updateRememberedValue(animateLottieCompositionAsStateKt$animateLottieCompositionAsState$3$1);
            objRememberedValue3 = animateLottieCompositionAsStateKt$animateLottieCompositionAsState$3$1;
        }
        EffectsKt.LaunchedEffect(objArr, (Function2) objRememberedValue3, composer);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return lottieAnimatable;
    }
}
