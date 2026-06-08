package com.android.systemui.keyguard.ui.binder;

import com.android.systemui.deviceentry.ui.view.UdfpsAccessibilityOverlayOverlappingView;
import com.android.systemui.keyguard.ui.viewmodel.AccessibilityActionsViewModel;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt$repeatWhenAttached$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class AccessibilityActionsViewBinder {
    public static RepeatWhenAttachedKt$repeatWhenAttached$1 bind(UdfpsAccessibilityOverlayOverlappingView udfpsAccessibilityOverlayOverlappingView, AccessibilityActionsViewModel accessibilityActionsViewModel) {
        return RepeatWhenAttachedKt.repeatWhenAttached$default(udfpsAccessibilityOverlayOverlappingView, null, new AccessibilityActionsViewBinder$bind$disposableHandle$1(udfpsAccessibilityOverlayOverlappingView, accessibilityActionsViewModel, null), 3);
    }
}
