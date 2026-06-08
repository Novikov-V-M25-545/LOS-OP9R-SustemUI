package com.android.wm.shell.shared.bubbles;

import android.content.Context;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.animation.Animator;
import androidx.core.animation.ValueAnimator;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DropTargetManager {
    public FrameLayout container;
    public Context context;
    public DragToBubblesZoneChangeListener dragZoneChangedListener;
    public DropTargetView dropTargetView;
    public RectF morphRect;
    public DropTargetView secondDropTargetView;
    public DragState state;
    public Map viewAnimatorsMap;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class DragState {
        public DragZone$Bubble currentDragZone;
        public final List dragZones;
    }

    /* JADX INFO: renamed from: com.android.wm.shell.shared.bubbles.DropTargetManager$startFadeAnimation$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Animator.AnimatorUpdateListener {
        public /* synthetic */ ValueAnimator $animator;
        public /* synthetic */ View $view;

        @Override // androidx.core.animation.Animator.AnimatorUpdateListener
        public final void onAnimationUpdate(Animator animator) {
            this.$view.setAlpha(((Float) this.$animator.getAnimatedValue()).floatValue());
        }
    }

    public final DragZone$Bubble onDragUpdated(int i, int i2) {
        return null;
    }

    public final void startFadeAnimation(View view, float f, Function0 function0) {
        if (view == null) {
            return;
        }
        float alpha = view.getAlpha();
        ValueAnimator valueAnimator = (ValueAnimator) this.viewAnimatorsMap.get(view);
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        long j = alpha < f ? 150L : 100L;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(alpha, f);
        valueAnimatorOfFloat.setDuration(j);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$view = view;
        anonymousClass1.$animator = valueAnimatorOfFloat;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(anonymousClass1);
        if (function0 != null) {
            DropTargetManager$doOnEnd$1 dropTargetManager$doOnEnd$1 = new DropTargetManager$doOnEnd$1();
            dropTargetManager$doOnEnd$1.$onEnd = function0;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat.addListener(dropTargetManager$doOnEnd$1);
        }
        this.viewAnimatorsMap.put(view, valueAnimatorOfFloat);
        valueAnimatorOfFloat.start(false);
    }

    public static /* synthetic */ void getDropTargetView$annotations() {
    }

    public static /* synthetic */ void getSecondDropTargetView$annotations() {
    }
}
