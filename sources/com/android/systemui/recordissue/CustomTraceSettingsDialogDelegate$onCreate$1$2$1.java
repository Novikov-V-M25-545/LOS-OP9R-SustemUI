package com.android.systemui.recordissue;

import android.widget.CompoundButton;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class CustomTraceSettingsDialogDelegate$onCreate$1$2$1 implements CompoundButton.OnCheckedChangeListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ CustomTraceSettingsDialogDelegate this$0;

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        switch (this.$r8$classId) {
            case 0:
                this.this$0.builder.attachToBugreport = z;
                break;
            case 1:
                this.this$0.builder.winscope = z;
                break;
            default:
                this.this$0.builder.apps = z;
                break;
        }
    }
}
