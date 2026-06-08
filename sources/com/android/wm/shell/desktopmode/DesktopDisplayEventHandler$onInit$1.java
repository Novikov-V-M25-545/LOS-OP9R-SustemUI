package com.android.wm.shell.desktopmode;

import android.content.Context;
import com.android.wm.shell.sysui.UserChangeListener;
import java.util.Set;
import kotlin.collections.ArraysKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopDisplayEventHandler$onInit$1 implements UserChangeListener {
    public /* synthetic */ DesktopDisplayEventHandler this$0;

    @Override // com.android.wm.shell.sysui.UserChangeListener
    public final void onUserChanged(int i, Context context) {
        DesktopDisplayEventHandler desktopDisplayEventHandler = this.this$0;
        Set set = ArraysKt.toSet(desktopDisplayEventHandler.rootTaskDisplayAreaOrganizer.getDisplayIds());
        DesktopDisplayEventHandler.logV$2("onUserChanged newUserId=%d displays=%s", Integer.valueOf(i), set);
        desktopDisplayEventHandler.createDefaultDesksIfNeeded(set, Integer.valueOf(i));
    }
}
