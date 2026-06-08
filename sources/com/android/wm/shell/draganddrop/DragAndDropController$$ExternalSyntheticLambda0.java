package com.android.wm.shell.draganddrop;

import android.app.PendingIntent;
import android.view.DragEvent;
import com.android.wm.shell.draganddrop.DragAndDropController;
import com.android.wm.shell.draganddrop.GlobalDragListener;
import java.util.function.Function;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DragAndDropController$$ExternalSyntheticLambda0 implements Function {
    public /* synthetic */ PendingIntent f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ DragEvent f$2;
    public /* synthetic */ GlobalDragListener.AnonymousClass1 f$3;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        return Boolean.valueOf(((DragAndDropController.DragAndDropListener) obj).onUnhandledDrag(this.f$0, this.f$1, this.f$2, this.f$3));
    }
}
