package com.android.systemui.privacy;

import android.view.View;
import android.widget.ImageView;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PrivacyDialogV2$setItemExpansionBehavior$2 implements View.OnClickListener {
    public /* synthetic */ ImageView $expandToggle;
    public /* synthetic */ View $expandedLayout;
    public /* synthetic */ PrivacyDialogV2 this$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (this.$expandedLayout.getVisibility() == 0) {
            PrivacyDialogV2 privacyDialogV2 = this.this$0;
            AccessibilityNodeInfoCompat.AccessibilityActionCompat accessibilityActionCompat = AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_COLLAPSE;
            view.getClass();
            privacyDialogV2.updateExpansion(accessibilityActionCompat, view, this.$expandedLayout, this.$expandToggle);
            return;
        }
        PrivacyDialogV2 privacyDialogV22 = this.this$0;
        AccessibilityNodeInfoCompat.AccessibilityActionCompat accessibilityActionCompat2 = AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_EXPAND;
        view.getClass();
        privacyDialogV22.updateExpansion(accessibilityActionCompat2, view, this.$expandedLayout, this.$expandToggle);
    }
}
