package com.android.systemui.statusbar.notification.collection.render;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NodeSpecImpl {
    public final List children = new ArrayList();
    public final NodeController controller;
    public final NodeSpecImpl parent;

    public NodeSpecImpl(NodeSpecImpl nodeSpecImpl, NodeController nodeController) {
        this.parent = nodeSpecImpl;
        this.controller = nodeController;
    }
}
