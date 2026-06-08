package com.android.wm.shell.onehanded;

import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class OneHandedAccessibilityUtil {
    public AccessibilityManager mAccessibilityManager;
    public String mDescription;
    public String mPackageName;
    public String mStartOneHandedDescription;
    public String mStopOneHandedDescription;

    public final void announcementForScreenReader(String str) {
        if (this.mAccessibilityManager.isTouchExplorationEnabled()) {
            this.mDescription = str;
            AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
            accessibilityEventObtain.setPackageName(this.mPackageName);
            accessibilityEventObtain.setEventType(LineageHardwareManager.FEATURE_READING_ENHANCEMENT);
            accessibilityEventObtain.getText().add(this.mDescription);
            this.mAccessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
        }
    }
}
