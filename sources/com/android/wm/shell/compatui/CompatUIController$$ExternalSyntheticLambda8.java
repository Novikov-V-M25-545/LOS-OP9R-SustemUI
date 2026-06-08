package com.android.wm.shell.compatui;

import android.app.TaskInfo;
import com.android.wm.shell.ShellTaskOrganizer;
import java.util.function.BiConsumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CompatUIController$$ExternalSyntheticLambda8 implements BiConsumer {
    public /* synthetic */ CompatUIController f$0;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        CompatUIController compatUIController = this.f$0;
        compatUIController.mIsFirstReachabilityEducationRunning = false;
        compatUIController.createOrUpdateUserAspectRatioSettingsLayout((TaskInfo) obj, (ShellTaskOrganizer.TaskListener) obj2);
    }
}
