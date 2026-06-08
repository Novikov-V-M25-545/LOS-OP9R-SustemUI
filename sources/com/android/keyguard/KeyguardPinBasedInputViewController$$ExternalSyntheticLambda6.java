package com.android.keyguard;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.TypedValue;
import com.android.wm.shell.R;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardPinBasedInputViewController$$ExternalSyntheticLambda6 implements Consumer {
    public /* synthetic */ KeyguardPinBasedInputViewController f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        KeyguardPinBasedInputViewController keyguardPinBasedInputViewController = this.f$0;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Drawable background = keyguardPinBasedInputViewController.mPasswordEntry.getBackground();
        if (background instanceof StateListDrawable) {
            Drawable stateDrawable = ((StateListDrawable) background).getStateDrawable(0);
            if (stateDrawable instanceof GradientDrawable) {
                GradientDrawable gradientDrawable = (GradientDrawable) stateDrawable;
                int color = keyguardPinBasedInputViewController.mView.getResources().getColor(R.color.bouncer_password_focus_color);
                if (zBooleanValue) {
                    gradientDrawable.setStroke((int) TypedValue.applyDimension(1, 3.0f, keyguardPinBasedInputViewController.mView.getResources().getDisplayMetrics()), color);
                } else {
                    gradientDrawable.setStroke(0, color);
                }
            }
        }
    }
}
