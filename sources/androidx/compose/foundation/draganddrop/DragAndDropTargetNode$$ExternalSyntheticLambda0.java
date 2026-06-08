package androidx.compose.foundation.draganddrop;

import androidx.compose.ui.draganddrop.DragAndDropEvent;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DragAndDropTargetNode$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ DragAndDropTargetNode f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Boolean bool = (Boolean) this.f$0.shouldStartDragAndDrop.invoke((DragAndDropEvent) obj);
        bool.booleanValue();
        return bool;
    }
}
