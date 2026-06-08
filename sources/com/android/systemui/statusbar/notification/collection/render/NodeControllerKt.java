package com.android.systemui.statusbar.notification.collection.render;

import java.util.Iterator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class NodeControllerKt {
    public static final void treeSpecToStrHelper(NodeSpecImpl nodeSpecImpl, StringBuilder sb, String str) {
        sb.append(str + "{" + nodeSpecImpl.controller.getNodeLabel() + "}\n");
        if (nodeSpecImpl.children.isEmpty()) {
            return;
        }
        String strConcat = str.concat("  ");
        Iterator it = nodeSpecImpl.children.iterator();
        while (it.hasNext()) {
            treeSpecToStrHelper((NodeSpecImpl) it.next(), sb, strConcat);
        }
    }
}
