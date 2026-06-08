package com.android.systemui.accessibility.hearingaid;

import com.android.systemui.accessibility.hearingaid.HearingDevicesDialogDelegate;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class HearingDevicesDialogDelegate$1$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ HearingDevicesDialogDelegate.AnonymousClass1 f$0;
    public /* synthetic */ List f$1;
    public /* synthetic */ int f$2;

    @Override // java.lang.Runnable
    public final void run() {
        HearingDevicesDialogDelegate.AnonymousClass1 anonymousClass1 = this.f$0;
        List list = this.f$1;
        anonymousClass1.this$0.refreshPresetUi(this.f$2, list);
    }
}
