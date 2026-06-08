package com.android.systemui.navigationbar;

import android.graphics.Rect;
import com.android.wm.shell.pip.Pip;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class TaskbarDelegate$$ExternalSyntheticLambda0 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ TaskbarDelegate f$0;

    public /* synthetic */ TaskbarDelegate$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        TaskbarDelegate taskbarDelegate = this.f$0;
        switch (i) {
            case 0:
                ((Pip) obj).removePipExclusionBoundsChangeListener(taskbarDelegate.mPipListener);
                break;
            case 1:
                ((Pip) obj).addPipExclusionBoundsChangeListener(taskbarDelegate.mPipListener);
                break;
            default:
                taskbarDelegate.mEdgeBackGestureHandler.mPipExcludedBounds.set((Rect) obj);
                break;
        }
    }
}
