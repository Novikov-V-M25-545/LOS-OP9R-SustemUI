package com.android.systemui.qs.panels.ui.compose;

import androidx.compose.ui.draganddrop.DragAndDropEvent;
import androidx.compose.ui.draganddrop.DragAndDrop_androidKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DragAndDropStateKt$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean zContains;
        DragAndDropEvent dragAndDropEvent = (DragAndDropEvent) obj;
        switch (this.$r8$classId) {
            case 0:
                zContains = DragAndDrop_androidKt.mimeTypes(dragAndDropEvent).contains("qstile/tilespec");
                break;
            default:
                zContains = DragAndDrop_androidKt.mimeTypes(dragAndDropEvent).contains("qstile/tilespec");
                break;
        }
        return Boolean.valueOf(zContains);
    }
}
