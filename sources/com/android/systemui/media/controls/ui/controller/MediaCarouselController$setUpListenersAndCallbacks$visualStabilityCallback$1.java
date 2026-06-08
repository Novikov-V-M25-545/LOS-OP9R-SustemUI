package com.android.systemui.media.controls.ui.controller;

import android.view.ViewGroup;
import com.android.systemui.media.controls.ui.view.MediaScrollView;
import com.android.systemui.statusbar.notification.collection.provider.OnReorderingAllowedListener;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaCarouselController$setUpListenersAndCallbacks$visualStabilityCallback$1 implements OnReorderingAllowedListener {
    public /* synthetic */ MediaCarouselController this$0;

    @Override // com.android.systemui.statusbar.notification.collection.provider.OnReorderingAllowedListener
    public final void onReorderingAllowed() {
        MediaCarouselController mediaCarouselController = this.this$0;
        int width = 0;
        if (mediaCarouselController.needsReordering) {
            mediaCarouselController.needsReordering = false;
            mediaCarouselController.reorderAllPlayers();
            mediaCarouselController.updatePageArrows();
        }
        Iterator it = mediaCarouselController.keysNeedRemoval.iterator();
        while (it.hasNext()) {
            MediaCarouselController.removePlayer$default(mediaCarouselController, (String) it.next(), mediaCarouselController.isUserInitiatedRemovalQueued, 2);
        }
        if (mediaCarouselController.keysNeedRemoval.size() > 0) {
            mediaCarouselController.updateHostVisibility.invoke();
        }
        mediaCarouselController.keysNeedRemoval.clear();
        mediaCarouselController.isUserInitiatedRemovalQueued = false;
        Function0 function0 = mediaCarouselController.updateUserVisibility;
        if (function0 != null) {
            ((MediaHierarchyManager$setUpListenersAndCallbacks$5) function0).invoke();
        }
        MediaScrollView mediaScrollView = mediaCarouselController.mediaCarouselScrollHandler.scrollView;
        if (mediaScrollView.isLayoutRtl()) {
            ViewGroup viewGroup = mediaScrollView.contentContainer;
            if (viewGroup == null) {
                viewGroup = null;
            }
            width = viewGroup.getWidth() - mediaScrollView.getWidth();
        }
        mediaScrollView.setScrollX(width);
    }
}
