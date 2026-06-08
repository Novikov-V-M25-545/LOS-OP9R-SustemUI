package com.android.systemui.surfaceeffects.loadingeffect;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import com.android.systemui.surfaceeffects.loadingeffect.LoadingEffect;
import com.android.systemui.surfaceeffects.turbulencenoise.TurbulenceNoiseAnimationConfig;
import com.android.systemui.surfaceeffects.turbulencenoise.TurbulenceNoiseShader;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LoadingEffect$playMain$2 extends AnimatorListenerAdapter {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ LoadingEffect this$0;

    public /* synthetic */ LoadingEffect$playMain$2(LoadingEffect loadingEffect, int i) {
        this.$r8$classId = i;
        this.this$0 = loadingEffect;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.$r8$classId) {
            case 0:
                LoadingEffect loadingEffect = this.this$0;
                loadingEffect.currentAnimator = null;
                loadingEffect.playEaseOut();
                break;
            case 1:
                LoadingEffect loadingEffect2 = this.this$0;
                loadingEffect2.currentAnimator = null;
                TurbulenceNoiseAnimationConfig turbulenceNoiseAnimationConfig = loadingEffect2.config;
                if (loadingEffect2.state == LoadingEffect.AnimationState.EASE_IN) {
                    loadingEffect2.setState(LoadingEffect.AnimationState.MAIN);
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    turbulenceNoiseAnimationConfig.getClass();
                    valueAnimatorOfFloat.setDuration((long) 30000.0f);
                    TurbulenceNoiseShader turbulenceNoiseShader = loadingEffect2.turbulenceNoiseShader;
                    float f = turbulenceNoiseShader.noiseOffsetX;
                    float f2 = turbulenceNoiseShader.noiseOffsetY;
                    float f3 = turbulenceNoiseShader.noiseOffsetZ;
                    turbulenceNoiseShader.setOpacity(0.6f);
                    LoadingEffect$playMain$1 loadingEffect$playMain$1 = new LoadingEffect$playMain$1(0);
                    loadingEffect$playMain$1.this$0 = loadingEffect2;
                    loadingEffect$playMain$1.$initialX = f;
                    loadingEffect$playMain$1.$initialY = f2;
                    loadingEffect$playMain$1.$initialZ = f3;
                    VarHandle.storeStoreFence();
                    valueAnimatorOfFloat.addUpdateListener(loadingEffect$playMain$1);
                    valueAnimatorOfFloat.addListener(new LoadingEffect$playMain$2(loadingEffect2, 0));
                    valueAnimatorOfFloat.start();
                    loadingEffect2.currentAnimator = valueAnimatorOfFloat;
                    break;
                }
                break;
            default:
                LoadingEffect loadingEffect3 = this.this$0;
                loadingEffect3.currentAnimator = null;
                loadingEffect3.setState(LoadingEffect.AnimationState.NOT_PLAYING);
                break;
        }
    }
}
