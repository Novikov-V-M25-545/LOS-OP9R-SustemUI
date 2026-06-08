package com.android.systemui.shade.transition;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface LargeScreenShadeInterpolator {
    float getBehindScrimAlpha(float f);

    float getNotificationContentAlpha(float f);

    float getNotificationFooterAlpha(float f);

    float getNotificationScrimAlpha(float f);

    float getQsAlpha(float f);
}
