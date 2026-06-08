package com.android.systemui.recordissue;

import android.widget.CompoundButton;
import android.widget.TextView;
import kotlin.Lazy;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class CustomTraceSettingsDialogDelegate$onCreate$1$4$1 implements CompoundButton.OnCheckedChangeListener {
    public /* synthetic */ Lazy $disabledAlpha$delegate;
    public /* synthetic */ TextView $longTraceDurationText;
    public /* synthetic */ TextView $longTraceSizeText;
    public /* synthetic */ CustomTraceSettingsDialogDelegate this$0;

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        this.this$0.builder.longTrace = z;
        this.$longTraceDurationText.setEnabled(z);
        this.$longTraceSizeText.setEnabled(z);
        float fFloatValue = z ? 1.0f : ((Number) this.$disabledAlpha$delegate.getValue()).floatValue();
        this.$longTraceDurationText.setAlpha(fFloatValue);
        this.$longTraceSizeText.setAlpha(fFloatValue);
    }
}
