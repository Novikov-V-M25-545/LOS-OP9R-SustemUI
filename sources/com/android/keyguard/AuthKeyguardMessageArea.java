package com.android.keyguard;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AuthKeyguardMessageArea extends KeyguardMessageArea {
    public AuthKeyguardMessageArea(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.android.keyguard.KeyguardMessageArea
    public final void updateTextColor() {
        setTextColor(ColorStateList.valueOf(-1));
    }
}
