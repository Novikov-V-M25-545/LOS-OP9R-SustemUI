package androidx.compose.foundation.text.contextmenu.modifier;

import androidx.collection.MutableObjectList;
import androidx.compose.foundation.text.contextmenu.builder.TextContextMenuBuilderScope;
import androidx.compose.foundation.text.contextmenu.data.TextContextMenuComponent;
import androidx.compose.foundation.text.contextmenu.data.TextContextMenuData;
import androidx.compose.foundation.text.contextmenu.data.TextContextMenuSeparator;
import androidx.compose.ui.node.DelegatableNode;
import androidx.compose.ui.node.TraversableNodeKt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class TextContextMenuModifierKt {
    public static final TextContextMenuData collectTextContextMenuData(DelegatableNode delegatableNode) {
        TextContextMenuSeparator textContextMenuSeparator;
        TextContextMenuBuilderScope textContextMenuBuilderScope = new TextContextMenuBuilderScope();
        MutableObjectList mutableObjectList = new MutableObjectList();
        textContextMenuBuilderScope.components = mutableObjectList;
        textContextMenuBuilderScope.filters = new MutableObjectList();
        VarHandle.storeStoreFence();
        TextContextMenuModifierKt$$ExternalSyntheticLambda0 textContextMenuModifierKt$$ExternalSyntheticLambda0 = new TextContextMenuModifierKt$$ExternalSyntheticLambda0(0);
        textContextMenuModifierKt$$ExternalSyntheticLambda0.f$0 = textContextMenuBuilderScope;
        VarHandle.storeStoreFence();
        TextContextMenuModifierKt$$ExternalSyntheticLambda0 textContextMenuModifierKt$$ExternalSyntheticLambda02 = new TextContextMenuModifierKt$$ExternalSyntheticLambda0(1);
        textContextMenuModifierKt$$ExternalSyntheticLambda02.f$0 = textContextMenuModifierKt$$ExternalSyntheticLambda0;
        VarHandle.storeStoreFence();
        TraversableNodeKt.traverseAncestors(delegatableNode, TextContextMenuDataTraverseKey.INSTANCE, textContextMenuModifierKt$$ExternalSyntheticLambda02);
        MutableObjectList mutableObjectList2 = new MutableObjectList();
        Object[] objArr = mutableObjectList.content;
        int i = mutableObjectList._size;
        int i2 = 0;
        TextContextMenuComponent textContextMenuComponent = null;
        boolean z = true;
        while (true) {
            textContextMenuSeparator = TextContextMenuSeparator.INSTANCE;
            if (i2 >= i) {
                break;
            }
            TextContextMenuComponent textContextMenuComponent2 = (TextContextMenuComponent) objArr[i2];
            if (!z || textContextMenuComponent2 != textContextMenuSeparator) {
                if (textContextMenuComponent2 == textContextMenuSeparator && textContextMenuComponent == textContextMenuSeparator) {
                    z = false;
                    break;
                    break;
                }
                if (textContextMenuComponent2 != textContextMenuSeparator) {
                    MutableObjectList mutableObjectList3 = textContextMenuBuilderScope.filters;
                    Object[] objArr2 = mutableObjectList3.content;
                    int i3 = mutableObjectList3._size;
                    for (int i4 = 0; i4 < i3; i4++) {
                        if (!((Boolean) ((Function1) objArr2[i4]).invoke(textContextMenuComponent2)).booleanValue()) {
                            z = false;
                            break;
                        }
                    }
                }
                mutableObjectList2.add(textContextMenuComponent2);
                z = false;
                textContextMenuComponent = textContextMenuComponent2;
            }
            i2++;
        }
        if (((TextContextMenuComponent) (mutableObjectList2.isEmpty() ? null : mutableObjectList2.content[mutableObjectList2._size - 1])) == textContextMenuSeparator) {
            mutableObjectList2.removeAt(mutableObjectList2._size - 1);
        }
        MutableObjectList.ObjectListMutableList objectListMutableList = mutableObjectList2.list;
        if (objectListMutableList == null) {
            objectListMutableList = new MutableObjectList.ObjectListMutableList();
            objectListMutableList.objectList = mutableObjectList2;
            VarHandle.storeStoreFence();
            mutableObjectList2.list = objectListMutableList;
        }
        return new TextContextMenuData(objectListMutableList);
    }
}
