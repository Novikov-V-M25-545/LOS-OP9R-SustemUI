package com.android.systemui.recordissue;

import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class CustomTraceSettingsDialogDelegate$onCreate$1$3 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ CustomTraceSettingsDialogDelegate this$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                this.this$0.builder.bufferSizeKb = ((Integer) obj).intValue();
                break;
            case 1:
                this.this$0.builder.maxLongTraceDurationMinutes = ((Integer) obj).intValue();
                break;
            default:
                this.this$0.builder.maxLongTraceSizeMb = ((Integer) obj).intValue();
                break;
        }
    }
}
