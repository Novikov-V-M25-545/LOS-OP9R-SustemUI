package com.android.wm.shell.appzoomout;

import android.window.DisplayAreaAppearedInfo;
import com.android.wm.shell.common.DisplayController;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class AppZoomOutController$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ AppZoomOutController f$0;

    @Override // java.lang.Runnable
    public final void run() {
        AppZoomOutController appZoomOutController = this.f$0;
        appZoomOutController.mTaskOrganizer.addFocusListener(appZoomOutController);
        DisplayController displayController = appZoomOutController.mDisplayController;
        displayController.addDisplayWindowListener(appZoomOutController.mDisplaysChangedListener);
        displayController.addDisplayChangingController(appZoomOutController);
        appZoomOutController.updateDisplayLayout(appZoomOutController.mContext.getDisplayId());
        AppZoomOutDisplayAreaOrganizer appZoomOutDisplayAreaOrganizer = appZoomOutController.mAppDisplayAreaOrganizer;
        List listRegisterOrganizer = appZoomOutDisplayAreaOrganizer.registerOrganizer(10);
        for (int i = 0; i < listRegisterOrganizer.size(); i++) {
            DisplayAreaAppearedInfo displayAreaAppearedInfo = (DisplayAreaAppearedInfo) listRegisterOrganizer.get(i);
            appZoomOutDisplayAreaOrganizer.onDisplayAreaAppeared(displayAreaAppearedInfo.getDisplayAreaInfo(), displayAreaAppearedInfo.getLeash());
        }
        TopLevelZoomOutDisplayAreaOrganizer topLevelZoomOutDisplayAreaOrganizer = appZoomOutController.mTopLevelDisplayAreaOrganizer;
        List listRegisterOrganizer2 = topLevelZoomOutDisplayAreaOrganizer.registerOrganizer(4);
        int size = listRegisterOrganizer2.size();
        for (int i2 = 0; i2 < size; i2++) {
            DisplayAreaAppearedInfo displayAreaAppearedInfo2 = (DisplayAreaAppearedInfo) listRegisterOrganizer2.get(i2);
            topLevelZoomOutDisplayAreaOrganizer.onDisplayAreaAppeared(displayAreaAppearedInfo2.getDisplayAreaInfo(), displayAreaAppearedInfo2.getLeash());
        }
    }
}
