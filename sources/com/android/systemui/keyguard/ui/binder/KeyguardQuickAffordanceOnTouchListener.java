package com.android.systemui.keyguard.ui.binder;

import android.graphics.PointF;
import android.util.MathUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewPropertyAnimator;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardQuickAffordanceViewModel;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.statusbar.VibratorHelper;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardQuickAffordanceOnTouchListener implements View.OnTouchListener {
    public static final Companion Companion = null;
    public Lazy downDisplayCoords$delegate;
    public FalsingManager falsingManager;
    public ViewPropertyAnimator longPressAnimator;
    public long longPressDurationMs;
    public VibratorHelper vibratorHelper;
    public View view;
    public KeyguardQuickAffordanceViewModel viewModel;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Companion {
        public static boolean isUsingAccurateTool$default(MotionEvent motionEvent) {
            int toolType = motionEvent.getToolType(0);
            return toolType == 2 || toolType == 3;
        }
    }

    public final void cancel() {
        ViewPropertyAnimator viewPropertyAnimator = this.longPressAnimator;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        this.longPressAnimator = null;
        this.view.animate().scaleX(1.0f).scaleY(1.0f);
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        FalsingManager falsingManager;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked == 3) {
                        cancel();
                        return true;
                    }
                } else if (!Companion.isUsingAccurateTool$default(motionEvent)) {
                    if (MathUtils.dist(motionEvent.getRawX(), motionEvent.getRawY(), ((PointF) this.downDisplayCoords$delegate.getValue()).x, ((PointF) this.downDisplayCoords$delegate.getValue()).y) > ViewConfiguration.getTouchSlop()) {
                        cancel();
                        return false;
                    }
                }
            } else {
                if (!Companion.isUsingAccurateTool$default(motionEvent)) {
                    cancel();
                    return false;
                }
                if (this.viewModel.configKey != null) {
                    if (MathUtils.dist(motionEvent.getRawX(), motionEvent.getRawY(), ((PointF) this.downDisplayCoords$delegate.getValue()).x, ((PointF) this.downDisplayCoords$delegate.getValue()).y) <= ViewConfiguration.getTouchSlop() && (falsingManager = this.falsingManager) != null && !falsingManager.isFalseTap(0)) {
                        String str = this.viewModel.configKey;
                        View view2 = this.view;
                        KeyguardQuickAffordanceOnTouchListener$dispatchClick$1 keyguardQuickAffordanceOnTouchListener$dispatchClick$1 = new KeyguardQuickAffordanceOnTouchListener$dispatchClick$1();
                        keyguardQuickAffordanceOnTouchListener$dispatchClick$1.this$0 = this;
                        keyguardQuickAffordanceOnTouchListener$dispatchClick$1.$configKey = str;
                        VarHandle.storeStoreFence();
                        view2.setOnClickListener(keyguardQuickAffordanceOnTouchListener$dispatchClick$1);
                        this.view.performClick();
                        this.view.setOnClickListener(null);
                        return false;
                    }
                }
            }
        } else if (this.viewModel.configKey != null) {
            ((PointF) this.downDisplayCoords$delegate.getValue()).set(motionEvent.getRawX(), motionEvent.getRawY());
            if (!Companion.isUsingAccurateTool$default(motionEvent)) {
                this.longPressAnimator = this.view.animate().scaleX(1.5f).scaleY(1.5f).setDuration(this.longPressDurationMs);
            }
        }
        return false;
    }
}
