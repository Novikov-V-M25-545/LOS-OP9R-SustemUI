package com.android.systemui.statusbar.phone.ui;

import com.android.systemui.statusbar.phone.StatusBarIconHolder;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StatusBarIconControllerImpl$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ int f$0;
    public /* synthetic */ StatusBarIconHolder f$1;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.f$0;
        StatusBarIconHolder statusBarIconHolder = this.f$1;
        IconManager iconManager = (IconManager) obj;
        iconManager.getClass();
        if (statusBarIconHolder.getType() != 0) {
            return;
        }
        iconManager.onSetIcon(i, statusBarIconHolder.icon);
    }
}
