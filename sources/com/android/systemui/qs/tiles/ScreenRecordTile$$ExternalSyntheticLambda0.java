package com.android.systemui.qs.tiles;

import android.app.Dialog;
import com.android.systemui.animation.Expandable;
import com.android.systemui.screenrecord.ScreenRecordUxController;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ScreenRecordTile$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ ScreenRecordTile f$0;
    public /* synthetic */ Expandable f$1;

    @Override // java.lang.Runnable
    public final void run() {
        ScreenRecordTile screenRecordTile = this.f$0;
        Expandable expandable = this.f$1;
        ScreenRecordUxController screenRecordUxController = screenRecordTile.mController;
        ScreenRecordTile$$ExternalSyntheticLambda1 screenRecordTile$$ExternalSyntheticLambda1 = new ScreenRecordTile$$ExternalSyntheticLambda1();
        screenRecordTile$$ExternalSyntheticLambda1.f$0 = screenRecordTile;
        VarHandle.storeStoreFence();
        Dialog dialogCreateScreenRecordDialog = screenRecordUxController.createScreenRecordDialog(screenRecordTile$$ExternalSyntheticLambda1);
        ScreenRecordTile$$ExternalSyntheticLambda2 screenRecordTile$$ExternalSyntheticLambda2 = new ScreenRecordTile$$ExternalSyntheticLambda2();
        screenRecordTile$$ExternalSyntheticLambda2.f$0 = screenRecordTile;
        screenRecordTile$$ExternalSyntheticLambda2.f$1 = expandable;
        screenRecordTile$$ExternalSyntheticLambda2.f$2 = dialogCreateScreenRecordDialog;
        VarHandle.storeStoreFence();
        ScreenRecordTile$$ExternalSyntheticLambda3 screenRecordTile$$ExternalSyntheticLambda3 = new ScreenRecordTile$$ExternalSyntheticLambda3();
        screenRecordTile$$ExternalSyntheticLambda3.f$0 = screenRecordTile;
        screenRecordTile$$ExternalSyntheticLambda3.f$1 = screenRecordTile$$ExternalSyntheticLambda2;
        VarHandle.storeStoreFence();
        screenRecordTile.mKeyguardDismissUtil.executeWhenUnlocked(screenRecordTile$$ExternalSyntheticLambda3, false, true);
    }
}
