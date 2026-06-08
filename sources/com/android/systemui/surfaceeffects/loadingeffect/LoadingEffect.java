package com.android.systemui.surfaceeffects.loadingeffect;

import android.animation.ValueAnimator;
import android.graphics.Paint;
import com.android.systemui.media.controls.ui.controller.MediaControlPanel;
import com.android.systemui.surfaceeffects.turbulencenoise.TurbulenceNoiseAnimationConfig;
import com.android.systemui.surfaceeffects.turbulencenoise.TurbulenceNoiseShader;
import java.lang.invoke.VarHandle;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LoadingEffect {
    public MediaControlPanel.AnonymousClass1 animationStateChangedCallback;
    public TurbulenceNoiseAnimationConfig config;
    public ValueAnimator currentAnimator;
    public Paint paint;
    public MediaControlPanel.AnonymousClass1 paintCallback;
    public AnimationState state;
    public TurbulenceNoiseShader turbulenceNoiseShader;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnimationState {
        public static final /* synthetic */ AnimationState[] $VALUES;
        public static final AnimationState EASE_IN;
        public static final AnimationState EASE_OUT;
        public static final AnimationState MAIN;
        public static final AnimationState NOT_PLAYING;

        static {
            AnimationState animationState = new AnimationState("EASE_IN", 0);
            EASE_IN = animationState;
            AnimationState animationState2 = new AnimationState("MAIN", 1);
            MAIN = animationState2;
            AnimationState animationState3 = new AnimationState("EASE_OUT", 2);
            EASE_OUT = animationState3;
            AnimationState animationState4 = new AnimationState("NOT_PLAYING", 3);
            NOT_PLAYING = animationState4;
            AnimationState[] animationStateArr = {animationState, animationState2, animationState3, animationState4};
            $VALUES = animationStateArr;
            EnumEntriesKt.enumEntries(animationStateArr);
        }

        public static AnimationState valueOf(String str) {
            return (AnimationState) Enum.valueOf(AnimationState.class, str);
        }

        public static AnimationState[] values() {
            return (AnimationState[]) $VALUES.clone();
        }
    }

    public final void playEaseOut() {
        if (this.state != AnimationState.MAIN) {
            return;
        }
        setState(AnimationState.EASE_OUT);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.config.getClass();
        valueAnimatorOfFloat.setDuration((long) 1350.0f);
        TurbulenceNoiseShader turbulenceNoiseShader = this.turbulenceNoiseShader;
        float f = turbulenceNoiseShader.noiseOffsetX;
        float f2 = turbulenceNoiseShader.noiseOffsetY;
        float f3 = turbulenceNoiseShader.noiseOffsetZ;
        LoadingEffect$playMain$1 loadingEffect$playMain$1 = new LoadingEffect$playMain$1(2);
        loadingEffect$playMain$1.this$0 = this;
        loadingEffect$playMain$1.$initialX = f;
        loadingEffect$playMain$1.$initialY = f2;
        loadingEffect$playMain$1.$initialZ = f3;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(loadingEffect$playMain$1);
        valueAnimatorOfFloat.addListener(new LoadingEffect$playMain$2(this, 2));
        valueAnimatorOfFloat.start();
        this.currentAnimator = valueAnimatorOfFloat;
    }

    public final void setState(AnimationState animationState) {
        if (this.state != animationState) {
            LoadingEffectView loadingEffectView = this.animationStateChangedCallback.this$0.mMediaViewHolder.loadingEffectView;
            if (animationState == AnimationState.NOT_PLAYING) {
                loadingEffectView.setVisibility(4);
            } else {
                loadingEffectView.setVisibility(0);
            }
            this.state = animationState;
        }
    }
}
