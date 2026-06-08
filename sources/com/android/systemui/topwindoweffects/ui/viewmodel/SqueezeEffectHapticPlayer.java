package com.android.systemui.topwindoweffects.ui.viewmodel;

import android.os.VibrationAttributes;
import android.os.VibrationEffect;
import android.util.Log;
import com.android.systemui.statusbar.VibratorHelper;
import com.android.systemui.statusbar.VibratorHelper$$ExternalSyntheticLambda0;
import com.android.systemui.topwindoweffects.ui.viewmodel.SqueezeEffectHapticsBuilder;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt__IndentKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.StandaloneCoroutine;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SqueezeEffectHapticPlayer {
    public CoroutineScope applicationScope;
    public SqueezeEffectHapticsBuilder.SqueezeEffectHaptics defaultAssistantEffect;
    public SqueezeEffectHapticsBuilder.SqueezeEffectHaptics lppIndicationEffect;
    public int[] primitiveDurations;
    public StandaloneCoroutine vibrationJob;
    public VibratorHelper vibratorHelper;

    /* JADX INFO: renamed from: com.android.systemui.topwindoweffects.ui.viewmodel.SqueezeEffectHapticPlayer$startZoomOutEffect$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ SqueezeEffectHapticsBuilder.SqueezeEffectHaptics $zoomOutHaptics;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ SqueezeEffectHapticPlayer this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(SqueezeEffectHapticsBuilder.SqueezeEffectHaptics squeezeEffectHaptics, SqueezeEffectHapticPlayer squeezeEffectHapticPlayer, Continuation continuation) {
            super(2, continuation);
            this.$zoomOutHaptics = squeezeEffectHaptics;
            this.this$0 = squeezeEffectHapticPlayer;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$zoomOutHaptics, this.this$0, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                long j = this.$zoomOutHaptics.initialDelay;
                this.L$0 = coroutineScope;
                this.label = 1;
                if (DelayKt.delay(j, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (CoroutineScopeKt.isActive(coroutineScope)) {
                this.this$0.vibrate(this.$zoomOutHaptics);
            }
            this.this$0.vibrationJob = null;
            return Unit.INSTANCE;
        }
    }

    public final void startZoomOutEffect(int i) {
        SqueezeEffectHapticsBuilder.SqueezeEffectHaptics squeezeEffectHaptics;
        StandaloneCoroutine standaloneCoroutine = this.vibrationJob;
        if (standaloneCoroutine != null) {
            standaloneCoroutine.cancel(null);
        }
        this.vibrationJob = null;
        this.vibratorHelper.cancel();
        VibrationAttributes vibrationAttributes = SqueezeEffectHapticsBuilder.VIBRATION_ATTRIBUTES;
        int[] iArr = this.primitiveDurations;
        int i2 = iArr[0];
        int i3 = iArr[1];
        int i4 = iArr[2];
        if (i2 == 0 || i3 == 0 || i4 == 0) {
            Log.d("SqueezeEffectHapticsBuilder", "The LOW_TICK, TICK and/or QUICK_RISE primitives are not supported.\nUsing EFFECT_HEAVY_CLICK as a fallback.\"");
            squeezeEffectHaptics = new SqueezeEffectHapticsBuilder.SqueezeEffectHaptics(i, VibrationEffect.get(5));
        } else {
            int i5 = i3 + 50 + i4;
            if (i < i5) {
                Log.d("SqueezeEffectHapticsBuilder", StringsKt__IndentKt.trimIndent("\n                The rise effect(" + i5 + " ms) is longer than the total zoom-out effect\n                (" + i + " ms). Using EFFECT_HEAVY_CLICK as a fallback.\n                "));
                squeezeEffectHaptics = new SqueezeEffectHapticsBuilder.SqueezeEffectHaptics(i, VibrationEffect.get(5));
            } else {
                VibrationEffect.Composition compositionStartComposition = VibrationEffect.startComposition();
                int i6 = (i - i5) / i2;
                if (i6 < 0) {
                    i6 = 0;
                }
                for (int i7 = 0; i7 < i6; i7++) {
                    compositionStartComposition.addPrimitive(8, 0.09f, 0);
                }
                compositionStartComposition.addPrimitive(4, 0.25f, 0);
                compositionStartComposition.addPrimitive(7, 1.0f, 50);
                squeezeEffectHaptics = new SqueezeEffectHapticsBuilder.SqueezeEffectHaptics(0, compositionStartComposition.compose());
            }
        }
        if (squeezeEffectHaptics.initialDelay <= 0) {
            vibrate(squeezeEffectHaptics);
        } else {
            this.vibrationJob = BuildersKt.launch$default(this.applicationScope, null, null, new AnonymousClass1(squeezeEffectHaptics, this, null), 3);
        }
    }

    public final void vibrate(SqueezeEffectHapticsBuilder.SqueezeEffectHaptics squeezeEffectHaptics) {
        if (squeezeEffectHaptics != null) {
            VibratorHelper vibratorHelper = this.vibratorHelper;
            VibrationEffect vibrationEffect = squeezeEffectHaptics.vibration;
            VibrationAttributes vibrationAttributes = SqueezeEffectHapticsBuilder.VIBRATION_ATTRIBUTES;
            if (vibratorHelper.hasVibrator()) {
                Executor executor = vibratorHelper.mExecutor;
                VibratorHelper$$ExternalSyntheticLambda0 vibratorHelper$$ExternalSyntheticLambda0 = new VibratorHelper$$ExternalSyntheticLambda0(0);
                vibratorHelper$$ExternalSyntheticLambda0.f$0 = vibratorHelper;
                vibratorHelper$$ExternalSyntheticLambda0.f$1 = vibrationEffect;
                vibratorHelper$$ExternalSyntheticLambda0.f$2 = vibrationAttributes;
                VarHandle.storeStoreFence();
                executor.execute(vibratorHelper$$ExternalSyntheticLambda0);
            }
        }
    }
}
