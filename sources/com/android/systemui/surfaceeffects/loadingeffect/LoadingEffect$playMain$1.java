package com.android.systemui.surfaceeffects.loadingeffect;

import android.animation.ValueAnimator;
import android.graphics.Paint;
import com.android.systemui.media.controls.ui.controller.MediaControlPanel;
import com.android.systemui.surfaceeffects.turbulencenoise.TurbulenceNoiseShader;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LoadingEffect$playMain$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ float $initialX;
    public /* synthetic */ float $initialY;
    public /* synthetic */ float $initialZ;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LoadingEffect this$0;

    public /* synthetic */ LoadingEffect$playMain$1(int i) {
        this.$r8$classId = i;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.$r8$classId) {
            case 0:
                float currentPlayTime = valueAnimator.getCurrentPlayTime() * 0.001f;
                LoadingEffect loadingEffect = this.this$0;
                TurbulenceNoiseShader turbulenceNoiseShader = loadingEffect.turbulenceNoiseShader;
                float f = this.$initialX;
                loadingEffect.config.getClass();
                turbulenceNoiseShader.setNoiseMove((0.42f * currentPlayTime) + f, (0.0f * currentPlayTime) + this.$initialY, (currentPlayTime * 0.3f) + this.$initialZ);
                LoadingEffect loadingEffect2 = this.this$0;
                MediaControlPanel.AnonymousClass1 anonymousClass1 = loadingEffect2.paintCallback;
                Paint paint = loadingEffect2.paint;
                paint.getClass();
                anonymousClass1.onDraw(paint);
                break;
            case 1:
                float currentPlayTime2 = valueAnimator.getCurrentPlayTime() * 0.001f;
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                LoadingEffect loadingEffect3 = this.this$0;
                TurbulenceNoiseShader turbulenceNoiseShader2 = loadingEffect3.turbulenceNoiseShader;
                float f2 = this.$initialX;
                loadingEffect3.config.getClass();
                turbulenceNoiseShader2.setNoiseMove((0.42f * currentPlayTime2) + f2, (0.0f * currentPlayTime2) + this.$initialY, (currentPlayTime2 * 0.3f) + this.$initialZ);
                LoadingEffect loadingEffect4 = this.this$0;
                TurbulenceNoiseShader turbulenceNoiseShader3 = loadingEffect4.turbulenceNoiseShader;
                loadingEffect4.config.getClass();
                turbulenceNoiseShader3.setOpacity(fFloatValue * 0.6f);
                LoadingEffect loadingEffect5 = this.this$0;
                MediaControlPanel.AnonymousClass1 anonymousClass12 = loadingEffect5.paintCallback;
                Paint paint2 = loadingEffect5.paint;
                paint2.getClass();
                anonymousClass12.onDraw(paint2);
                break;
            default:
                float currentPlayTime3 = valueAnimator.getCurrentPlayTime() * 0.001f;
                float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                LoadingEffect loadingEffect6 = this.this$0;
                TurbulenceNoiseShader turbulenceNoiseShader4 = loadingEffect6.turbulenceNoiseShader;
                float f3 = this.$initialX;
                loadingEffect6.config.getClass();
                turbulenceNoiseShader4.setNoiseMove((0.42f * currentPlayTime3) + f3, (0.0f * currentPlayTime3) + this.$initialY, (currentPlayTime3 * 0.3f) + this.$initialZ);
                LoadingEffect loadingEffect7 = this.this$0;
                loadingEffect7.config.getClass();
                loadingEffect7.turbulenceNoiseShader.setOpacity((1.0f - fFloatValue2) * 0.6f);
                LoadingEffect loadingEffect8 = this.this$0;
                MediaControlPanel.AnonymousClass1 anonymousClass13 = loadingEffect8.paintCallback;
                Paint paint3 = loadingEffect8.paint;
                paint3.getClass();
                anonymousClass13.onDraw(paint3);
                break;
        }
    }
}
