package com.android.systemui.media.controls.ui.view;

import android.view.View;
import android.view.ViewGroup;
import com.android.systemui.media.controls.util.MediaUiEvent;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaCarouselScrollHandler$scrollChangedListener$1 implements View.OnScrollChangeListener {
    public /* synthetic */ MediaCarouselScrollHandler this$0;

    @Override // android.view.View.OnScrollChangeListener
    public final void onScrollChange(View view, int i, int i2, int i3, int i4) {
        MediaCarouselScrollHandler mediaCarouselScrollHandler = this.this$0;
        if (mediaCarouselScrollHandler.playerWidthPlusPadding == 0) {
            return;
        }
        MediaScrollView mediaScrollView = mediaCarouselScrollHandler.scrollView;
        int scrollX = mediaScrollView.getScrollX();
        if (mediaScrollView.isLayoutRtl()) {
            ViewGroup viewGroup = mediaScrollView.contentContainer;
            if (viewGroup == null) {
                viewGroup = null;
            }
            scrollX = (viewGroup.getWidth() - mediaScrollView.getWidth()) - scrollX;
        }
        MediaCarouselScrollHandler mediaCarouselScrollHandler2 = this.this$0;
        MediaScrollView mediaScrollView2 = mediaCarouselScrollHandler2.scrollView;
        int i5 = mediaCarouselScrollHandler2.playerWidthPlusPadding;
        int i6 = scrollX / i5;
        int i7 = scrollX % i5;
        boolean z = true;
        boolean z2 = mediaCarouselScrollHandler2.scrollIntoCurrentMedia != 0;
        mediaCarouselScrollHandler2.scrollIntoCurrentMedia = i7;
        boolean z3 = i7 != 0;
        int i8 = mediaCarouselScrollHandler2.visibleMediaIndex;
        if (i6 != i8 || z2 != z3) {
            mediaCarouselScrollHandler2.visibleMediaIndex = i6;
            if (i8 != i6 && mediaCarouselScrollHandler2.visibleToUser) {
                mediaCarouselScrollHandler2.logger.logger.logWithPosition(MediaUiEvent.CAROUSEL_PAGE, 0, (String) null, i6);
            }
            mediaCarouselScrollHandler2.closeGuts.invoke(Boolean.FALSE);
            mediaCarouselScrollHandler2.updatePlayerVisibilities();
        }
        float f = mediaCarouselScrollHandler2.visibleMediaIndex;
        int i9 = mediaCarouselScrollHandler2.playerWidthPlusPadding;
        float childCount = f + (i9 > 0 ? i7 / i9 : 0.0f);
        if (mediaScrollView2.isLayoutRtl()) {
            childCount = (mediaCarouselScrollHandler2.mediaContent.getChildCount() - childCount) - 1;
        }
        mediaCarouselScrollHandler2.pageIndicator.setLocation(childCount);
        if (mediaCarouselScrollHandler2.contentTranslation == 0.0f && mediaCarouselScrollHandler2.scrollIntoCurrentMedia == 0) {
            z = false;
        }
        mediaScrollView2.setClipToOutline(z);
    }
}
