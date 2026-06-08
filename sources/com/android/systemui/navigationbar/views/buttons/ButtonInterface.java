package com.android.systemui.navigationbar.views.buttons;

import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface ButtonInterface {
    void abortCurrentGesture();

    void setDarkIntensity(float f);

    void setImageDrawable(Drawable drawable);

    default void animateLongPress(boolean z, boolean z2, long j) {
    }
}
