package com.android.systemui.statusbar.layout;

import android.graphics.Rect;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class StatusBarContentInsetsProviderKt {
    /* JADX WARN: Removed duplicated region for block: B:93:0x0192 A[PHI: r2
  0x0192: PHI (r2v13 boolean) = (r2v10 boolean), (r2v14 boolean), (r2v14 boolean), (r2v14 boolean) binds: [B:102:0x01a3, B:99:0x019d, B:96:0x0198, B:92:0x0190] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0194 A[PHI: r2
  0x0194: PHI (r2v11 boolean) = (r2v10 boolean), (r2v14 boolean), (r2v14 boolean), (r2v14 boolean) binds: [B:102:0x01a3, B:99:0x019d, B:96:0x0198, B:92:0x0190] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final android.graphics.Rect calculateInsetsForRotationWithRotatedResources(int r17, int r18, com.android.systemui.SysUICutoutInformation r19, android.graphics.Rect r20, int r21, int r22, int r23, boolean r24, int r25, int r26, int r27) {
        /*
            Method dump skipped, instruction units count: 473
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.layout.StatusBarContentInsetsProviderKt.calculateInsetsForRotationWithRotatedResources(int, int, com.android.systemui.SysUICutoutInformation, android.graphics.Rect, int, int, int, boolean, int, int, int):android.graphics.Rect");
    }

    public static final Rect getPrivacyChipBoundingRectForInsets(Rect rect, int i, int i2, boolean z) {
        if (z) {
            int i3 = rect.left;
            return new Rect(i3 - i, rect.top, i3 + i2, rect.bottom);
        }
        int i4 = rect.right;
        return new Rect(i4 - i2, rect.top, i4 + i, rect.bottom);
    }
}
