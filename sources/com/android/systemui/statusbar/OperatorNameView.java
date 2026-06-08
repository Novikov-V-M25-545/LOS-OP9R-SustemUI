package com.android.systemui.statusbar;

import android.content.Context;
import android.telephony.ServiceState;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.TextView;
import com.android.systemui.statusbar.OperatorNameViewController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class OperatorNameView extends TextView {
    public OperatorNameView(Context context) {
        this(context, null);
    }

    public final void updateText(OperatorNameViewController.SubInfo subInfo) {
        ServiceState serviceState;
        CharSequence charSequence = subInfo.mCarrierName;
        if (TextUtils.isEmpty(charSequence) || subInfo.mSimState != 5 || (serviceState = subInfo.mServiceState) == null || serviceState.getState() != 0) {
            charSequence = null;
        }
        setText(charSequence);
    }

    public OperatorNameView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public OperatorNameView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
