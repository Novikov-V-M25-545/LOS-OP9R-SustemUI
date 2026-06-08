package com.android.systemui.privacy;

import android.view.View;
import androidx.core.view.accessibility.AccessibilityViewCommand;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PrivacyDialogV2$updateExpansion$expandCollapseAccessibilityListener$1 implements AccessibilityViewCommand {
    public static final PrivacyDialogV2$updateExpansion$expandCollapseAccessibilityListener$1 INSTANCE = new PrivacyDialogV2$updateExpansion$expandCollapseAccessibilityListener$1();

    @Override // androidx.core.view.accessibility.AccessibilityViewCommand
    public final boolean perform(View view) {
        return view.callOnClick();
    }
}
