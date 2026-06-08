package com.android.systemui.media.controls.ui.view;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaCarouselScrollHandler$onTouch$1 implements Runnable {
    public /* synthetic */ int $newScrollX;
    public /* synthetic */ MediaCarouselScrollHandler this$0;

    @Override // java.lang.Runnable
    public final void run() {
        MediaScrollView mediaScrollView = this.this$0.scrollView;
        mediaScrollView.smoothScrollTo(this.$newScrollX, mediaScrollView.getScrollY());
    }
}
