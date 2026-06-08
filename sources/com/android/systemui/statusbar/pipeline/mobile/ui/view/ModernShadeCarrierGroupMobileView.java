package com.android.systemui.statusbar.pipeline.mobile.ui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.android.keyguard.logging.BiometricMessageDeferralLogger$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ModernShadeCarrierGroupMobileView extends LinearLayout {
    public static final /* synthetic */ int $r8$clinit = 0;
    public ModernShadeCarrierGroupMobileView$Companion$constructAndBind$1$2 binding;
    public int subId;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class Companion {
    }

    public ModernShadeCarrierGroupMobileView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.subId = -1;
    }

    @Override // android.view.View
    public final String toString() {
        return BiometricMessageDeferralLogger$$ExternalSyntheticOutline0.m(this.subId, "ModernShadeCarrierGroupMobileView(subId=", ", viewString=", super.toString());
    }
}
