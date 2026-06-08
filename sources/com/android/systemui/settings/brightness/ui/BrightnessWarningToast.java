package com.android.systemui.settings.brightness.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.Resources;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import com.android.systemui.toast.SystemUIToast;
import com.android.systemui.toast.ToastFactory;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BrightnessWarningToast {
    public ToastFactory toastFactory;
    public View toastView;
    public WindowManager windowManager;

    /* JADX INFO: renamed from: com.android.systemui.settings.brightness.ui.BrightnessWarningToast$show$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ SystemUIToast $systemUIToast;
        public /* synthetic */ BrightnessWarningToast this$0;

        @Override // java.lang.Runnable
        public final void run() {
            Animator animator = this.$systemUIToast.mOutAnimator;
            if (animator != null) {
                animator.start();
                final BrightnessWarningToast brightnessWarningToast = this.this$0;
                animator.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.settings.brightness.ui.BrightnessWarningToast.show.1.1
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator2) {
                        if (brightnessWarningToast.isToastActive()) {
                            BrightnessWarningToast brightnessWarningToast2 = brightnessWarningToast;
                            brightnessWarningToast2.windowManager.removeViewImmediate(brightnessWarningToast2.toastView);
                        }
                        brightnessWarningToast.toastView = null;
                    }
                });
            }
        }
    }

    public final boolean isToastActive() {
        View view = this.toastView;
        return view != null && view.isAttachedToWindow();
    }

    public final void show(Context context) {
        if (isToastActive()) {
            return;
        }
        Resources resources = context.getResources();
        SystemUIToast systemUIToastCreateToast = this.toastFactory.createToast(context, context, resources.getString(R.string.quick_settings_brightness_unable_adjust_msg), context.getPackageName(), context.getUserId(), resources.getConfiguration().orientation);
        this.toastView = systemUIToastCreateToast.mToastView;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.height = -2;
        layoutParams.width = -2;
        layoutParams.format = -3;
        layoutParams.setTitle("Brightness warning toast");
        layoutParams.type = 2017;
        layoutParams.flags = 152;
        layoutParams.y = systemUIToastCreateToast.getYOffset().intValue();
        int absoluteGravity = Gravity.getAbsoluteGravity(systemUIToastCreateToast.getGravity().intValue(), resources.getConfiguration().getLayoutDirection());
        layoutParams.gravity = absoluteGravity;
        if ((absoluteGravity & 7) == 7) {
            layoutParams.horizontalWeight = 1.0f;
        }
        if ((absoluteGravity & 112) == 112) {
            layoutParams.verticalWeight = 1.0f;
        }
        this.windowManager.addView(this.toastView, layoutParams);
        Animator animator = systemUIToastCreateToast.mInAnimator;
        if (animator != null) {
            animator.start();
        }
        View view = this.toastView;
        if (view != null) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.$systemUIToast = systemUIToastCreateToast;
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            view.postDelayed(anonymousClass1, 3000L);
        }
    }
}
