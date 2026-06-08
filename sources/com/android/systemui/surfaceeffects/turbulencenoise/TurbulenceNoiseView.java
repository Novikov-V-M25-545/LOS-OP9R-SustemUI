package com.android.systemui.surfaceeffects.turbulencenoise;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TurbulenceNoiseView extends View {
    public ValueAnimator currentAnimator;
    public TurbulenceNoiseAnimationConfig noiseConfig;
    public final Paint paint;
    public TurbulenceNoiseShader turbulenceNoiseShader;

    /* JADX INFO: renamed from: com.android.systemui.surfaceeffects.turbulencenoise.TurbulenceNoiseView$play$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements ValueAnimator.AnimatorUpdateListener {
        public /* synthetic */ TurbulenceNoiseAnimationConfig $config;
        public /* synthetic */ float $initialX;
        public /* synthetic */ float $initialY;
        public /* synthetic */ float $initialZ;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ TurbulenceNoiseShader $shader;
        public /* synthetic */ TurbulenceNoiseView this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            switch (this.$r8$classId) {
                case 0:
                    float currentPlayTime = valueAnimator.getCurrentPlayTime() * 0.001f;
                    TurbulenceNoiseShader turbulenceNoiseShader = this.$shader;
                    float f = this.$initialX;
                    this.$config.getClass();
                    turbulenceNoiseShader.setNoiseMove((0.42f * currentPlayTime) + f, (0.0f * currentPlayTime) + this.$initialY, (currentPlayTime * 0.3f) + this.$initialZ);
                    TurbulenceNoiseShader turbulenceNoiseShader2 = this.$shader;
                    this.$config.getClass();
                    turbulenceNoiseShader2.setOpacity(0.6f);
                    this.this$0.invalidate();
                    break;
                case 1:
                    float currentPlayTime2 = valueAnimator.getCurrentPlayTime() * 0.001f;
                    float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    TurbulenceNoiseShader turbulenceNoiseShader3 = this.$shader;
                    float f2 = this.$initialX;
                    this.$config.getClass();
                    turbulenceNoiseShader3.setNoiseMove((0.42f * currentPlayTime2) + f2, (0.0f * currentPlayTime2) + this.$initialY, (currentPlayTime2 * 0.3f) + this.$initialZ);
                    TurbulenceNoiseShader turbulenceNoiseShader4 = this.$shader;
                    this.$config.getClass();
                    turbulenceNoiseShader4.setOpacity(fFloatValue * 0.6f);
                    this.this$0.invalidate();
                    break;
                default:
                    float currentPlayTime3 = valueAnimator.getCurrentPlayTime() * 0.001f;
                    float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    TurbulenceNoiseShader turbulenceNoiseShader5 = this.$shader;
                    float f3 = this.$initialX;
                    this.$config.getClass();
                    turbulenceNoiseShader5.setNoiseMove((0.42f * currentPlayTime3) + f3, (0.0f * currentPlayTime3) + this.$initialY, (currentPlayTime3 * 0.3f) + this.$initialZ);
                    this.$config.getClass();
                    this.$shader.setOpacity((1.0f - fFloatValue2) * 0.6f);
                    this.this$0.invalidate();
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.surfaceeffects.turbulencenoise.TurbulenceNoiseView$play$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 extends AnimatorListenerAdapter {
        public final /* synthetic */ Runnable $onAnimationEnd;
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ TurbulenceNoiseView this$0;

        public /* synthetic */ AnonymousClass2(TurbulenceNoiseView turbulenceNoiseView, Runnable runnable, int i) {
            this.$r8$classId = i;
            this.this$0 = turbulenceNoiseView;
            this.$onAnimationEnd = runnable;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            switch (this.$r8$classId) {
                case 0:
                    this.this$0.currentAnimator = null;
                    Runnable runnable = this.$onAnimationEnd;
                    if (runnable != null) {
                        runnable.run();
                    }
                    break;
                case 1:
                    this.this$0.currentAnimator = null;
                    Runnable runnable2 = this.$onAnimationEnd;
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                    break;
                default:
                    this.this$0.currentAnimator = null;
                    Runnable runnable3 = this.$onAnimationEnd;
                    if (runnable3 != null) {
                        runnable3.run();
                    }
                    break;
            }
        }
    }

    public TurbulenceNoiseView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.paint = new Paint();
    }

    public final void finish(Runnable runnable) {
        ValueAnimator valueAnimator = this.currentAnimator;
        if (valueAnimator != null) {
            valueAnimator.pause();
        }
        this.currentAnimator = null;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void initShader(TurbulenceNoiseShader$Companion$Type turbulenceNoiseShader$Companion$Type, TurbulenceNoiseAnimationConfig turbulenceNoiseAnimationConfig) {
        this.noiseConfig = turbulenceNoiseAnimationConfig;
        TurbulenceNoiseShader turbulenceNoiseShader = this.turbulenceNoiseShader;
        if (turbulenceNoiseShader == null || turbulenceNoiseShader.baseType != turbulenceNoiseShader$Companion$Type) {
            TurbulenceNoiseShader turbulenceNoiseShader2 = new TurbulenceNoiseShader(turbulenceNoiseShader$Companion$Type);
            this.turbulenceNoiseShader = turbulenceNoiseShader2;
            this.paint.setShader(turbulenceNoiseShader2);
        }
        TurbulenceNoiseShader turbulenceNoiseShader3 = this.turbulenceNoiseShader;
        turbulenceNoiseShader3.getClass();
        turbulenceNoiseShader3.applyConfig(turbulenceNoiseAnimationConfig);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (canvas.isHardwareAccelerated()) {
            canvas.drawPaint(this.paint);
        }
    }

    public final void play(Runnable runnable) {
        TurbulenceNoiseAnimationConfig turbulenceNoiseAnimationConfig = this.noiseConfig;
        if (turbulenceNoiseAnimationConfig == null) {
            return;
        }
        TurbulenceNoiseShader turbulenceNoiseShader = this.turbulenceNoiseShader;
        turbulenceNoiseShader.getClass();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration((long) 30000.0f);
        float f = turbulenceNoiseShader.noiseOffsetX;
        float f2 = turbulenceNoiseShader.noiseOffsetY;
        float f3 = turbulenceNoiseShader.noiseOffsetZ;
        int i = 0;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(i);
        anonymousClass1.$shader = turbulenceNoiseShader;
        anonymousClass1.$initialX = f;
        anonymousClass1.$config = turbulenceNoiseAnimationConfig;
        anonymousClass1.$initialY = f2;
        anonymousClass1.$initialZ = f3;
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(anonymousClass1);
        valueAnimatorOfFloat.addListener(new AnonymousClass2(this, runnable, i));
        valueAnimatorOfFloat.start();
        this.currentAnimator = valueAnimatorOfFloat;
    }

    public final void playEaseIn(Runnable runnable) {
        TurbulenceNoiseAnimationConfig turbulenceNoiseAnimationConfig = this.noiseConfig;
        if (turbulenceNoiseAnimationConfig == null) {
            return;
        }
        TurbulenceNoiseShader turbulenceNoiseShader = this.turbulenceNoiseShader;
        turbulenceNoiseShader.getClass();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration((long) 1350.0f);
        float f = turbulenceNoiseShader.noiseOffsetX;
        float f2 = turbulenceNoiseShader.noiseOffsetY;
        float f3 = turbulenceNoiseShader.noiseOffsetZ;
        int i = 1;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(i);
        anonymousClass1.$shader = turbulenceNoiseShader;
        anonymousClass1.$initialX = f;
        anonymousClass1.$config = turbulenceNoiseAnimationConfig;
        anonymousClass1.$initialY = f2;
        anonymousClass1.$initialZ = f3;
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(anonymousClass1);
        valueAnimatorOfFloat.addListener(new AnonymousClass2(this, runnable, i));
        valueAnimatorOfFloat.start();
        this.currentAnimator = valueAnimatorOfFloat;
    }

    public final void playEaseOut(Runnable runnable) {
        TurbulenceNoiseAnimationConfig turbulenceNoiseAnimationConfig = this.noiseConfig;
        if (turbulenceNoiseAnimationConfig == null) {
            return;
        }
        TurbulenceNoiseShader turbulenceNoiseShader = this.turbulenceNoiseShader;
        turbulenceNoiseShader.getClass();
        int i = 2;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration((long) 1350.0f);
        float f = turbulenceNoiseShader.noiseOffsetX;
        float f2 = turbulenceNoiseShader.noiseOffsetY;
        float f3 = turbulenceNoiseShader.noiseOffsetZ;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(i);
        anonymousClass1.$shader = turbulenceNoiseShader;
        anonymousClass1.$initialX = f;
        anonymousClass1.$config = turbulenceNoiseAnimationConfig;
        anonymousClass1.$initialY = f2;
        anonymousClass1.$initialZ = f3;
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(anonymousClass1);
        valueAnimatorOfFloat.addListener(new AnonymousClass2(this, runnable, i));
        valueAnimatorOfFloat.start();
        this.currentAnimator = valueAnimatorOfFloat;
    }

    public static /* synthetic */ void getCurrentAnimator$annotations() {
    }

    public static /* synthetic */ void getNoiseConfig$annotations() {
    }

    public static /* synthetic */ void getTurbulenceNoiseShader$annotations() {
    }
}
