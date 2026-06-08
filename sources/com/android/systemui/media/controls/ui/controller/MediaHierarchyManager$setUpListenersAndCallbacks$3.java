package com.android.systemui.media.controls.ui.controller;

import com.android.systemui.complication.Complication;
import com.android.systemui.dreams.DreamOverlayStateController;
import java.util.Collection;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaHierarchyManager$setUpListenersAndCallbacks$3 implements DreamOverlayStateController.Callback {
    public /* synthetic */ MediaHierarchyManager this$0;

    @Override // com.android.systemui.dreams.DreamOverlayStateController.Callback
    public final void onComplicationsChanged() {
        Collection<Complication> complications = this.this$0.dreamOverlayStateController.getComplications();
        if ((complications instanceof Collection) && complications.isEmpty()) {
            return;
        }
        for (Complication complication : complications) {
        }
    }

    @Override // com.android.systemui.dreams.DreamOverlayStateController.Callback
    public final void onStateChanged() {
        MediaHierarchyManager mediaHierarchyManager = this.this$0;
        boolean zContainsState = mediaHierarchyManager.dreamOverlayStateController.containsState(1);
        if (mediaHierarchyManager.dreamOverlayActive != zContainsState) {
            mediaHierarchyManager.dreamOverlayActive = zContainsState;
            MediaHierarchyManager.updateDesiredLocation$default(mediaHierarchyManager, true, 2);
        }
    }
}
