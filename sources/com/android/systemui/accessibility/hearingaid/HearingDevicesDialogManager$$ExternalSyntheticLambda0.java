package com.android.systemui.accessibility.hearingaid;

import androidx.concurrent.futures.CallbackToFutureAdapter;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class HearingDevicesDialogManager$$ExternalSyntheticLambda0 implements CallbackToFutureAdapter.Resolver {
    public /* synthetic */ HearingDevicesDialogManager f$0;

    @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
    public final Object attachCompleter(CallbackToFutureAdapter.Completer completer) {
        HearingDevicesDialogManager hearingDevicesDialogManager = this.f$0;
        Executor executor = hearingDevicesDialogManager.mBackgroundExecutor;
        HearingDevicesDialogManager$$ExternalSyntheticLambda2 hearingDevicesDialogManager$$ExternalSyntheticLambda2 = new HearingDevicesDialogManager$$ExternalSyntheticLambda2();
        hearingDevicesDialogManager$$ExternalSyntheticLambda2.f$0 = hearingDevicesDialogManager;
        hearingDevicesDialogManager$$ExternalSyntheticLambda2.f$1 = completer;
        VarHandle.storeStoreFence();
        executor.execute(hearingDevicesDialogManager$$ExternalSyntheticLambda2);
        return "isAnyPairedHearingDevice check";
    }
}
