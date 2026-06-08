package com.android.systemui.statusbar.notification.collection.render;

import android.os.Trace;
import androidx.compose.foundation.gestures.ContentInViewNode$Request$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ShadeNode {
    public final NodeController controller;
    public ShadeNode parent;

    public ShadeNode(NodeController nodeController) {
        this.controller = nodeController;
    }

    public final void addChildAt(ShadeNode shadeNode, int i) {
        NodeController nodeController = shadeNode.controller;
        boolean zIsTagEnabled = Trace.isTagEnabled(4096L);
        NodeController nodeController2 = this.controller;
        String strM = zIsTagEnabled ? ContentInViewNode$Request$$ExternalSyntheticOutline0.m("ShadeNode#", Reflection.getOrCreateKotlinClass(nodeController2.getClass()).getSimpleName(), "#addChildAt") : null;
        boolean z = strM != null;
        if (z) {
            strM.getClass();
            Trace.traceBegin(4096L, strM);
        }
        try {
            nodeController2.addChildAt(nodeController, i);
            nodeController.onViewAdded();
        } finally {
            if (z) {
                Trace.traceEnd(4096L);
            }
        }
    }

    public final void moveChildTo(ShadeNode shadeNode, int i) {
        NodeController nodeController = shadeNode.controller;
        boolean zIsTagEnabled = Trace.isTagEnabled(4096L);
        NodeController nodeController2 = this.controller;
        String strM = zIsTagEnabled ? ContentInViewNode$Request$$ExternalSyntheticOutline0.m("ShadeNode#", Reflection.getOrCreateKotlinClass(nodeController2.getClass()).getSimpleName(), "#moveChildTo") : null;
        boolean z = strM != null;
        if (z) {
            strM.getClass();
            Trace.traceBegin(4096L, strM);
        }
        try {
            nodeController2.moveChildTo(nodeController, i);
            nodeController.getClass();
        } finally {
            if (z) {
                Trace.traceEnd(4096L);
            }
        }
    }
}
