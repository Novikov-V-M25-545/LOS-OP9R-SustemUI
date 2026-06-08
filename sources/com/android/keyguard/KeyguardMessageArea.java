package com.android.keyguard;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.TextView;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class KeyguardMessageArea extends TextView {
    public ViewGroup mContainer;
    public boolean mIsDisabled;
    public boolean mIsVisible;
    public CharSequence mMessage;
    public final int mStyleResId;
    public int mTopMargin;

    public KeyguardMessageArea(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mIsDisabled = false;
        setLayerType(2, null);
        if (attributeSet != null) {
            this.mStyleResId = attributeSet.getStyleAttribute();
        } else {
            this.mStyleResId = R.style.Keyguard_TextView;
        }
        onThemeChanged();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mContainer = (ViewGroup) getRootView().findViewById(R.id.keyguard_message_area_container);
    }

    public final void onDensityOrFontScaleChanged() {
        TypedArray typedArrayObtainStyledAttributes = ((TextView) this).mContext.obtainStyledAttributes(this.mStyleResId, new int[]{android.R.attr.textSize});
        setTextSize(0, typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0));
        typedArrayObtainStyledAttributes.recycle();
    }

    public void onThemeChanged() {
        update();
    }

    public void setMessage(CharSequence charSequence, boolean z) {
        if (TextUtils.isEmpty(charSequence)) {
            this.mMessage = null;
            update();
        } else {
            this.mMessage = charSequence;
            update();
        }
    }

    public final void update() {
        if (this.mIsDisabled) {
            setVisibility(8);
            return;
        }
        CharSequence charSequence = this.mMessage;
        setVisibility((TextUtils.isEmpty(charSequence) || !this.mIsVisible) ? 4 : 0);
        setText(charSequence);
        updateTextColor();
    }

    public abstract void updateTextColor();

    public void setNextMessageColor(ColorStateList colorStateList) {
    }
}
