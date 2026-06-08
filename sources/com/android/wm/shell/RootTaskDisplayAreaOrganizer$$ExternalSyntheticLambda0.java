package com.android.wm.shell;

import android.window.DisplayAreaAppearedInfo;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RootTaskDisplayAreaOrganizer$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ RootTaskDisplayAreaOrganizer f$0;

    @Override // java.lang.Runnable
    public final void run() {
        RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer = this.f$0;
        int i = RootTaskDisplayAreaOrganizer.$r8$clinit;
        List listRegisterOrganizer = rootTaskDisplayAreaOrganizer.registerOrganizer(1);
        for (int size = listRegisterOrganizer.size() - 1; size >= 0; size--) {
            rootTaskDisplayAreaOrganizer.onDisplayAreaAppeared(((DisplayAreaAppearedInfo) listRegisterOrganizer.get(size)).getDisplayAreaInfo(), ((DisplayAreaAppearedInfo) listRegisterOrganizer.get(size)).getLeash());
        }
    }
}
