package com.android.settingslib.utils;

import android.app.Dialog;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CustomDialogHelper {
    public Button mBackButton;
    public LinearLayout mCustomLayout;
    public Dialog mDialog;
    public ImageView mDialogIcon;
    public TextView mDialogMessage;
    public TextView mDialogTitle;
    public Button mNegativeButton;
    public Button mPositiveButton;

    public final void setButton(int i, int i2, View.OnClickListener onClickListener) {
        if (i == 4) {
            this.mBackButton.setText(i2);
            this.mBackButton.setVisibility(0);
            this.mBackButton.setOnClickListener(onClickListener);
        } else if (i == 5) {
            this.mNegativeButton.setText(i2);
            this.mNegativeButton.setVisibility(0);
            this.mNegativeButton.setOnClickListener(onClickListener);
        } else {
            if (i != 6) {
                return;
            }
            this.mPositiveButton.setText(i2);
            this.mPositiveButton.setVisibility(0);
            this.mPositiveButton.setOnClickListener(onClickListener);
        }
    }

    public final void setButtonEnabled(boolean z) {
        if (z) {
            this.mPositiveButton.setAlpha(1.0f);
        } else {
            this.mPositiveButton.setAlpha(0.5f);
        }
        this.mPositiveButton.setEnabled(z);
    }

    public final void setVisibility(int i, boolean z) {
        int i2 = z ? 0 : 8;
        if (i == 0) {
            this.mDialogIcon.setVisibility(i2);
            return;
        }
        if (i == 1) {
            this.mDialogTitle.setVisibility(i2);
            return;
        }
        if (i == 2) {
            this.mDialogMessage.setVisibility(i2);
            return;
        }
        if (i == 4) {
            this.mBackButton.setVisibility(i2);
        } else if (i == 5) {
            this.mNegativeButton.setVisibility(i2);
        } else {
            if (i != 6) {
                return;
            }
            this.mPositiveButton.setVisibility(i2);
        }
    }
}
