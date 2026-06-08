package com.android.wm.shell.draganddrop;

import com.android.wm.shell.draganddrop.DragAndDropController;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DragAndDropController$IDragAndDropImpl$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ boolean[] f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        boolean z;
        boolean[] zArr = this.f$0;
        DragAndDropController dragAndDropController = (DragAndDropController) obj;
        int i = 0;
        while (true) {
            if (i >= dragAndDropController.mDisplayDropTargets.size()) {
                z = false;
                break;
            } else {
                if (((DragAndDropController.PerDisplay) dragAndDropController.mDisplayDropTargets.valueAt(i)).hasDrawn) {
                    z = true;
                    break;
                }
                i++;
            }
        }
        zArr[0] = z;
    }
}
