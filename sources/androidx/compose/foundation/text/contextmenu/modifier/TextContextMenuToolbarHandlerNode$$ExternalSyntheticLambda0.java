package androidx.compose.foundation.text.contextmenu.modifier;

import androidx.compose.foundation.text.contextmenu.data.TextContextMenuData;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TextContextMenuToolbarHandlerNode$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ TextContextMenuToolbarHandlerNode f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        TextContextMenuToolbarHandlerNode textContextMenuToolbarHandlerNode = this.f$0;
        return textContextMenuToolbarHandlerNode.isAttached ? TextContextMenuModifierKt.collectTextContextMenuData(textContextMenuToolbarHandlerNode) : TextContextMenuData.Empty;
    }
}
