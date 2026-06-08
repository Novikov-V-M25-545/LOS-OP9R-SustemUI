package com.android.wm.shell.common.pip;

import com.android.wm.shell.common.pip.PipMediaController;
import java.util.List;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PipMediaController$notifyActionsChanged$1 implements Consumer {
    public /* synthetic */ List $actions;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ((PipMediaController.ActionListener) obj).onMediaActionsChanged(this.$actions);
    }
}
