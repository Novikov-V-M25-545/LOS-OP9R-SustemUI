package com.android.systemui.media.controls.ui.controller;

import com.android.systemui.media.controls.ui.controller.MediaHostStatesManager;
import com.android.systemui.media.controls.ui.view.MediaHostState;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaCarouselController$setUpListenersAndCallbacks$3 implements MediaHostStatesManager.Callback {
    public /* synthetic */ MediaCarouselController this$0;

    @Override // com.android.systemui.media.controls.ui.controller.MediaHostStatesManager.Callback
    public final void onHostStateChanged(int i, MediaHostState mediaHostState) throws Throwable {
        MediaCarouselController mediaCarouselController = this.this$0;
        Function0 function0 = mediaCarouselController.updateUserVisibility;
        if (function0 == null) {
            function0 = null;
        }
        ((MediaHierarchyManager$setUpListenersAndCallbacks$5) function0).invoke();
        int i2 = mediaCarouselController.desiredLocation;
        if (i == i2) {
            mediaCarouselController.onDesiredLocationChanged(i2, mediaHostState, false, 200L, 0L);
        }
    }
}
