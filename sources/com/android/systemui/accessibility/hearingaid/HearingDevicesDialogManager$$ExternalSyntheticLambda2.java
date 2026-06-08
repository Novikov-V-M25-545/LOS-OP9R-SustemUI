package com.android.systemui.accessibility.hearingaid;

import androidx.concurrent.futures.CallbackToFutureAdapter;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class HearingDevicesDialogManager$$ExternalSyntheticLambda2 implements Runnable {
    public /* synthetic */ HearingDevicesDialogManager f$0;
    public /* synthetic */ CallbackToFutureAdapter.Completer f$1;

    @Override // java.lang.Runnable
    public final void run() {
        this.f$1.set(Boolean.valueOf(this.f$0.mDevicesChecker.isAnyPairedHearingDevice()));
    }
}
