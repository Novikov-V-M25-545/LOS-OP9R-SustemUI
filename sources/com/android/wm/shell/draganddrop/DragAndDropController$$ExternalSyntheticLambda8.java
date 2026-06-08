package com.android.wm.shell.draganddrop;

import com.android.wm.shell.draganddrop.DragAndDropController;
import java.util.function.Supplier;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DragAndDropController$$ExternalSyntheticLambda8 implements Supplier {
    public /* synthetic */ DragAndDropController f$0;

    @Override // java.util.function.Supplier
    public final Object get() {
        DragAndDropController dragAndDropController = this.f$0;
        dragAndDropController.getClass();
        DragAndDropController.IDragAndDropImpl iDragAndDropImpl = new DragAndDropController.IDragAndDropImpl();
        iDragAndDropImpl.attachInterface(iDragAndDropImpl, "com.android.wm.shell.draganddrop.IDragAndDrop");
        iDragAndDropImpl.mController = dragAndDropController;
        return iDragAndDropImpl;
    }
}
