package com.android.systemui.statusbar.notification.row;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.widget.Button;
import androidx.core.app.ActivityCompat;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.wm.shell.R;
import com.android.wm.shell.shared.animation.Interpolators;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AnimatedActionButton extends Button {
    public static final /* synthetic */ int $r8$clinit = 0;

    public AnimatedActionButton(Context context) {
        this(context, null, 0, 6, null);
    }

    public AnimatedActionButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public /* synthetic */ AnimatedActionButton(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public AnimatedActionButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        InteractionJankMonitor interactionJankMonitor = InteractionJankMonitor.getInstance();
        final AnimatedActionButton$$ExternalSyntheticLambda0 animatedActionButton$$ExternalSyntheticLambda0 = new AnimatedActionButton$$ExternalSyntheticLambda0();
        animatedActionButton$$ExternalSyntheticLambda0.f$0 = interactionJankMonitor;
        animatedActionButton$$ExternalSyntheticLambda0.f$1 = this;
        VarHandle.storeStoreFence();
        final AnimatedActionButton$$ExternalSyntheticLambda1 animatedActionButton$$ExternalSyntheticLambda1 = new AnimatedActionButton$$ExternalSyntheticLambda1(0);
        animatedActionButton$$ExternalSyntheticLambda1.f$0 = interactionJankMonitor;
        VarHandle.storeStoreFence();
        final AnimatedActionButton$$ExternalSyntheticLambda1 animatedActionButton$$ExternalSyntheticLambda12 = new AnimatedActionButton$$ExternalSyntheticLambda1(1);
        animatedActionButton$$ExternalSyntheticLambda12.f$0 = interactionJankMonitor;
        VarHandle.storeStoreFence();
        ColorStateList colorStateList = ActivityCompat.getColorStateList(R.color.notification_ripple_untinted_color, context);
        colorStateList = colorStateList == null ? ColorStateList.valueOf(0) : colorStateList;
        BaseBackgroundDrawable baseBackgroundDrawable = new BaseBackgroundDrawable();
        baseBackgroundDrawable.context = context;
        baseBackgroundDrawable.cornerRadius = context.getResources().getDimensionPixelSize(R.dimen.animated_action_button_corner_radius);
        float f = 2;
        float dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.animated_action_button_outline_stroke_width) * f;
        baseBackgroundDrawable.outlineStrokeWidth = dimensionPixelSize;
        baseBackgroundDrawable.emphasizedOutlineStrokeWidth = f * context.getResources().getDimensionPixelSize(R.dimen.animated_action_button_outline_stroke_width_emphasized);
        baseBackgroundDrawable.insetVertical = context.getResources().getDimensionPixelSize(R.dimen.animated_action_button_inset_vertical);
        RenderNode renderNode = new RenderNode("innerGlow");
        float dimensionPixelSize2 = context.getResources().getDimensionPixelSize((context.getResources().getConfiguration().uiMode & 48) == 32 ? R.dimen.animated_action_button_glow_radius_emphasized : R.dimen.animated_action_button_glow_radius);
        renderNode.setRenderEffect(RenderEffect.createBlurEffect(dimensionPixelSize2, dimensionPixelSize2, Shader.TileMode.MIRROR));
        baseBackgroundDrawable.innerGlow = renderNode;
        baseBackgroundDrawable.buttonShape = new Path();
        int color = context.getColor(R.color.animated_action_button_stroke_color);
        Paint paint = new Paint(1);
        paint.setColor(color);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(dimensionPixelSize);
        baseBackgroundDrawable.outlineGradientPaint = paint;
        baseBackgroundDrawable.outlineStartColor = BaseBackgroundDrawable.boostChroma(context.getColor(android.R.color.material_blue_grey_200));
        baseBackgroundDrawable.outlineMiddleColor = BaseBackgroundDrawable.boostChroma(context.getColor(android.R.color.materialColorShadow));
        baseBackgroundDrawable.outlineEndColor = BaseBackgroundDrawable.boostChroma(context.getColor(android.R.color.materialColorSecondary));
        baseBackgroundDrawable.rotationStart = 35.0f;
        baseBackgroundDrawable.rotationAngle = 35.0f;
        baseBackgroundDrawable.innerGlowAlpha = 255;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(5000L);
        valueAnimatorOfFloat.setStartDelay(1000L);
        valueAnimatorOfFloat.setInterpolator(Interpolators.LINEAR);
        valueAnimatorOfFloat.setRepeatCount(0);
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.statusbar.notification.row.BaseBackgroundDrawable$1$1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                animatedActionButton$$ExternalSyntheticLambda12.invoke();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                animatedActionButton$$ExternalSyntheticLambda1.invoke();
            }
        });
        BaseBackgroundDrawable$1$2 baseBackgroundDrawable$1$2 = new BaseBackgroundDrawable$1$2(0);
        baseBackgroundDrawable$1$2.this$0 = baseBackgroundDrawable;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(baseBackgroundDrawable$1$2);
        valueAnimatorOfFloat.start();
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat2.setDuration(500L);
        valueAnimatorOfFloat2.setStartDelay(5000L);
        BaseBackgroundDrawable$1$2 baseBackgroundDrawable$1$22 = new BaseBackgroundDrawable$1$2(1);
        baseBackgroundDrawable$1$22.this$0 = baseBackgroundDrawable;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat2.addUpdateListener(baseBackgroundDrawable$1$22);
        valueAnimatorOfFloat2.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.statusbar.notification.row.BaseBackgroundDrawable$2$2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                animatedActionButton$$ExternalSyntheticLambda0.invoke();
            }
        });
        valueAnimatorOfFloat2.start();
        VarHandle.storeStoreFence();
        setBackground(new AnimatedActionBackgroundDrawable(colorStateList, baseBackgroundDrawable, null));
    }
}
