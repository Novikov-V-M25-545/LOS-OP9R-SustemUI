package com.android.systemui.media.controls.ui.controller;

import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import com.android.systemui.media.controls.util.MediaUiEvent;
import com.android.systemui.media.controls.util.MediaUiEventLogger;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaCarouselController$onDesiredLocationChanged$1$1$1 implements Runnable {
    public /* synthetic */ int $desiredLocation;
    public /* synthetic */ MediaCarouselController this$0;

    @Override // java.lang.Runnable
    public final void run() {
        MediaUiEvent mediaUiEvent;
        MediaUiEventLogger mediaUiEventLogger = this.this$0.logger;
        int i = this.$desiredLocation;
        mediaUiEventLogger.getClass();
        if (i == 0) {
            mediaUiEvent = MediaUiEvent.MEDIA_CAROUSEL_LOCATION_QS;
        } else if (i == 1) {
            mediaUiEvent = MediaUiEvent.MEDIA_CAROUSEL_LOCATION_QQS;
        } else if (i == 2) {
            mediaUiEvent = MediaUiEvent.MEDIA_CAROUSEL_LOCATION_LOCKSCREEN;
        } else if (i == 3) {
            mediaUiEvent = MediaUiEvent.MEDIA_CAROUSEL_LOCATION_DREAM;
        } else if (i == 4) {
            mediaUiEvent = MediaUiEvent.MEDIA_CAROUSEL_LOCATION_COMMUNAL;
        } else {
            if (i != 5) {
                throw new IllegalArgumentException(SubMenuBuilder$$ExternalSyntheticOutline0.m(i, "Unknown media carousel location "));
            }
            mediaUiEvent = MediaUiEvent.MEDIA_CAROUSEL_LOCATION_STATUS_BAR_POPUP;
        }
        mediaUiEventLogger.logger.log(mediaUiEvent);
    }
}
