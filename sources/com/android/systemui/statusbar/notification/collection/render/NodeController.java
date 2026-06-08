package com.android.systemui.statusbar.notification.collection.render;

import android.view.View;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface NodeController {
    default void addChildAt(NodeController nodeController, int i) {
        throw new RuntimeException("Not supported");
    }

    default View getChildAt(int i) {
        throw new RuntimeException("Not supported");
    }

    default int getChildCount() {
        return 0;
    }

    String getNodeLabel();

    View getView();

    default void moveChildTo(NodeController nodeController, int i) {
        throw new RuntimeException("Not supported");
    }

    boolean offerToKeepInParentForAnimation();

    default void removeChild(NodeController nodeController, boolean z) {
        throw new RuntimeException("Not supported");
    }

    boolean removeFromParentIfKeptForAnimation();

    void resetKeepInParentForAnimation();

    default void onViewAdded() {
    }
}
