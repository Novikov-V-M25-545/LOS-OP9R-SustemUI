package com.android.wm.shell.splitscreen;

import android.window.TransitionInfo;
import com.android.wm.shell.windowdecor.WindowDecorViewModel;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StageCoordinator$$ExternalSyntheticLambda29 implements Consumer {
    public /* synthetic */ TransitionInfo.Change f$0;
    public /* synthetic */ TransitionInfo.Change f$1;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        TransitionInfo.Change change = this.f$0;
        TransitionInfo.Change change2 = this.f$1;
        WindowDecorViewModel windowDecorViewModel = (WindowDecorViewModel) obj;
        if (change != null) {
            windowDecorViewModel.onTaskInfoChanged(change.getTaskInfo());
        }
        if (change2 != null) {
            windowDecorViewModel.onTaskInfoChanged(change2.getTaskInfo());
        }
    }
}
