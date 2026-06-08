package com.android.systemui.communal.ui.compose;

import androidx.compose.ui.draganddrop.DragAndDropEvent;
import androidx.compose.ui.draganddrop.DragAndDrop_androidKt;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DragAndDropTargetStateKt$$ExternalSyntheticLambda0 implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z;
        Set setMimeTypes = DragAndDrop_androidKt.mimeTypes((DragAndDropEvent) obj);
        if ((setMimeTypes instanceof Collection) && setMimeTypes.isEmpty()) {
            z = false;
        } else {
            Iterator it = setMimeTypes.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual((String) it.next(), "text/vnd.android.intent")) {
                    z = true;
                    break;
                }
            }
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
