package com.android.wm.shell.compatui;

import com.android.wm.shell.common.DisplayLayout;
import java.util.List;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CompatUIController$$ExternalSyntheticLambda13 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                ((List) obj2).add(Integer.valueOf(((CompatUIWindowManagerAbstract) obj).mTaskId));
                break;
            default:
                ((CompatUIWindowManagerAbstract) obj).updateDisplayLayout((DisplayLayout) obj2);
                break;
        }
    }
}
