package com.android.wm.shell.apptoweb;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.android.wm.shell.R;
import com.android.wm.shell.compatui.DialogContainerSupplier;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class OpenByDefaultDialogView extends ConstraintLayout implements DialogContainerSupplier {
    public Drawable backgroundDim;
    public View dialogContainer;
    public TextView dialogSubheader;
    public TextView dialogTitle;
    public Button dismissButton;
    public RadioButton openInAppButton;
    public RadioButton openInBrowserButton;

    public OpenByDefaultDialogView(Context context) {
        this(context, null, 0, 0, 14, null);
    }

    @Override // com.android.wm.shell.compatui.DialogContainerSupplier
    public final Drawable getBackgroundDimDrawable() {
        Drawable drawable = this.backgroundDim;
        if (drawable == null) {
            return null;
        }
        return drawable;
    }

    @Override // com.android.wm.shell.compatui.DialogContainerSupplier
    public final View getDialogContainerView() {
        View view = this.dialogContainer;
        if (view == null) {
            return null;
        }
        return view;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        setAccessibilityPaneTitle(getContext().getString(R.string.open_by_default_settings_text));
        View viewRequireViewById = requireViewById(R.id.open_by_default_dialog_container);
        this.dialogContainer = viewRequireViewById;
        if (viewRequireViewById == null) {
            viewRequireViewById = null;
        }
        this.dialogTitle = (TextView) viewRequireViewById.requireViewById(R.id.application_name);
        View view = this.dialogContainer;
        if (view == null) {
            view = null;
        }
        this.dialogSubheader = (TextView) view.requireViewById(R.id.dialog_subheader);
        View view2 = this.dialogContainer;
        if (view2 == null) {
            view2 = null;
        }
        this.openInAppButton = (RadioButton) view2.requireViewById(R.id.open_in_app_button);
        View view3 = this.dialogContainer;
        if (view3 == null) {
            view3 = null;
        }
        this.openInBrowserButton = (RadioButton) view3.requireViewById(R.id.open_in_browser_button);
        View view4 = this.dialogContainer;
        if (view4 == null) {
            view4 = null;
        }
        this.dismissButton = (Button) view4.requireViewById(R.id.open_by_default_settings_dialog_confirm_button);
        Drawable drawableMutate = getBackground().mutate();
        this.backgroundDim = drawableMutate;
        if (drawableMutate == null) {
            drawableMutate = null;
        }
        drawableMutate.setAlpha(128);
        TextView textView = this.dialogTitle;
        if (textView == null) {
            textView = null;
        }
        textView.setAccessibilityTraversalBefore(R.id.open_by_default_settings_dialog_confirm_button);
        TextView textView2 = this.dialogTitle;
        if (textView2 == null) {
            textView2 = null;
        }
        textView2.setAccessibilityTraversalAfter(R.id.dialog_subheader);
        TextView textView3 = this.dialogSubheader;
        if (textView3 == null) {
            textView3 = null;
        }
        textView3.setAccessibilityTraversalBefore(R.id.application_name);
        TextView textView4 = this.dialogSubheader;
        if (textView4 == null) {
            textView4 = null;
        }
        textView4.setAccessibilityTraversalAfter(R.id.open_in_app_button);
        RadioButton radioButton = this.openInAppButton;
        if (radioButton == null) {
            radioButton = null;
        }
        radioButton.setAccessibilityTraversalBefore(R.id.dialog_subheader);
        RadioButton radioButton2 = this.openInAppButton;
        if (radioButton2 == null) {
            radioButton2 = null;
        }
        radioButton2.setAccessibilityTraversalAfter(R.id.open_in_browser_button);
        RadioButton radioButton3 = this.openInBrowserButton;
        if (radioButton3 == null) {
            radioButton3 = null;
        }
        radioButton3.setAccessibilityTraversalBefore(R.id.open_in_app_button);
        RadioButton radioButton4 = this.openInBrowserButton;
        if (radioButton4 == null) {
            radioButton4 = null;
        }
        radioButton4.setAccessibilityTraversalAfter(R.id.open_by_default_settings_dialog_confirm_button);
        Button button = this.dismissButton;
        if (button == null) {
            button = null;
        }
        button.setAccessibilityTraversalBefore(R.id.open_in_browser_button);
        Button button2 = this.dismissButton;
        (button2 != null ? button2 : null).setAccessibilityTraversalAfter(R.id.application_name);
    }

    public OpenByDefaultDialogView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
    }

    public OpenByDefaultDialogView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
    }

    public /* synthetic */ OpenByDefaultDialogView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }

    public OpenByDefaultDialogView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }
}
