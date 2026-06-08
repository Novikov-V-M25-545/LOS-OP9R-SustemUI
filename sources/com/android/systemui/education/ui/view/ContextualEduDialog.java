package com.android.systemui.education.ui.view;

import android.R;
import android.app.Dialog;
import android.os.Bundle;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.ImageView;
import android.widget.TextView;
import com.android.systemui.education.ui.viewmodel.ContextualEduToastViewModel;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ContextualEduDialog extends Dialog {
    public AccessibilityManager accessibilityManager;
    public ContextualEduToastViewModel model;

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        Window window = getWindow();
        if (window != null) {
            window.requestFeature(1);
            window.setType(2008);
            window.addFlags(40);
            window.clearFlags(2);
            window.setBackgroundDrawableResource(R.color.transparent);
        }
        setCanceledOnTouchOutside(false);
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setGravity(81);
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            layoutParams.width = -2;
            layoutParams.height = -2;
            layoutParams.copyFrom(window2.getAttributes());
            layoutParams.y = window2.getContext().getResources().getDimensionPixelSize(com.android.wm.shell.R.dimen.contextual_edu_dialog_bottom_margin);
            window2.setAttributes(layoutParams);
        }
        Window window3 = getWindow();
        if (window3 != null) {
            window3.setTitle(getContext().getString(com.android.wm.shell.R.string.contextual_education_dialog_title));
        }
        setContentView(com.android.wm.shell.R.layout.contextual_edu_dialog);
        TextView textView = (TextView) findViewById(com.android.wm.shell.R.id.edu_message);
        if (textView != null) {
            textView.setText(this.model.message);
        }
        ImageView imageView = (ImageView) findViewById(com.android.wm.shell.R.id.edu_icon);
        if (imageView != null) {
            imageView.setImageResource(this.model.icon);
        }
        if (this.accessibilityManager.isEnabled()) {
            AccessibilityManager accessibilityManager = this.accessibilityManager;
            AccessibilityEvent accessibilityEvent = new AccessibilityEvent(LineageHardwareManager.FEATURE_READING_ENHANCEMENT);
            accessibilityEvent.getText().add(this.model.message);
            accessibilityManager.sendAccessibilityEvent(accessibilityEvent);
        }
        super.onCreate(bundle);
    }
}
