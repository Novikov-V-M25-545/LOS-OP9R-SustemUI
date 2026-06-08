package androidx.compose.foundation.text.contextmenu.builder;

import androidx.collection.MutableObjectList;
import androidx.compose.foundation.text.contextmenu.data.TextContextMenuSeparator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TextContextMenuBuilderScope {
    public MutableObjectList components;
    public MutableObjectList filters;

    public final void separator() {
        this.components.add(TextContextMenuSeparator.INSTANCE);
    }
}
