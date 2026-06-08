package com.android.keyguard;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.text.method.SingleLineTransformationMethod;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import com.android.systemui.res.R$styleable;
import java.lang.invoke.VarHandle;
import java.util.Locale;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public class CarrierText extends TextView {
    public final String mDebugLocation;
    public final boolean mShowAirplaneMode;
    public final boolean mShowMissingSim;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class CarrierTextTransformationMethod extends SingleLineTransformationMethod {
        public boolean mAllCaps;
        public Locale mLocale;

        @Override // android.text.method.ReplacementTransformationMethod, android.text.method.TransformationMethod
        public final CharSequence getTransformation(CharSequence charSequence, View view) {
            CharSequence transformation = super.getTransformation(charSequence, view);
            return (!this.mAllCaps || transformation == null) ? transformation : transformation.toString().toUpperCase(this.mLocale);
        }
    }

    public CarrierText(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setSelected(false);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        if (i == 0) {
            setEllipsize(TextUtils.TruncateAt.MARQUEE);
        } else {
            setEllipsize(TextUtils.TruncateAt.END);
        }
    }

    public CarrierText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.CarrierText, 0, 0);
        try {
            boolean z = typedArrayObtainStyledAttributes.getBoolean(0, false);
            this.mShowAirplaneMode = typedArrayObtainStyledAttributes.getBoolean(2, false);
            this.mShowMissingSim = typedArrayObtainStyledAttributes.getBoolean(3, false);
            this.mDebugLocation = typedArrayObtainStyledAttributes.getString(1);
            typedArrayObtainStyledAttributes.recycle();
            Context context2 = ((TextView) this).mContext;
            CarrierTextTransformationMethod carrierTextTransformationMethod = new CarrierTextTransformationMethod();
            carrierTextTransformationMethod.mLocale = context2.getResources().getConfiguration().locale;
            carrierTextTransformationMethod.mAllCaps = z;
            VarHandle.storeStoreFence();
            setTransformationMethod(carrierTextTransformationMethod);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }
}
