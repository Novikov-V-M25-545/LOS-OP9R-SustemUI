package com.android.wm.shell.bubbles;

import android.graphics.Bitmap;
import com.android.launcher3.icons.BitmapInfo;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface BubbleViewProvider {
    BitmapInfo getAppBadge();

    Bitmap getBubbleIcon();

    int getDotColor();

    BubbleExpandedView getExpandedView();

    BadgedImageView getIconView$1();

    String getKey();

    int getTaskId();

    void setTaskViewVisibility();

    boolean showDot();
}
