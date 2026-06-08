package com.android.systemui.media.controls.ui.controller;

import android.view.View;
import android.view.ViewGroupOverlay;
import com.android.systemui.util.animation.UniqueObjectHostView;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaHierarchyManager$createUniqueObjectHost$1 implements View.OnAttachStateChangeListener {
    public /* synthetic */ UniqueObjectHostView $viewHost;
    public /* synthetic */ MediaHierarchyManager this$0;

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        MediaHierarchyManager mediaHierarchyManager = this.this$0;
        if (mediaHierarchyManager.rootOverlay == null) {
            mediaHierarchyManager.rootView = this.$viewHost.getViewRootImpl().getView();
            MediaHierarchyManager mediaHierarchyManager2 = this.this$0;
            View view2 = mediaHierarchyManager2.rootView;
            view2.getClass();
            mediaHierarchyManager2.rootOverlay = (ViewGroupOverlay) view2.getOverlay();
        }
        this.$viewHost.removeOnAttachStateChangeListener(this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}
