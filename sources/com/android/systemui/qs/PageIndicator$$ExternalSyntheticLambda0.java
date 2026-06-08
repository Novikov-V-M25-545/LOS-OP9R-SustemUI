package com.android.systemui.qs;

import androidx.core.util.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PageIndicator$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ PageIndicator f$0;

    @Override // androidx.core.util.Consumer
    public final void accept(Object obj) {
        PageIndicator pageIndicator = this.f$0;
        Integer num = (Integer) obj;
        if (pageIndicator.mPageScrollActionListener != null) {
            int i = num.intValue() == 21 ? 0 : 1;
            PagedTileLayout pagedTileLayout = pageIndicator.mPageScrollActionListener.f$0;
            if (pagedTileLayout.mScroller.isFinished()) {
                pagedTileLayout.scrollByX(pagedTileLayout.getDeltaXForPageScrolling(i), 300);
            }
        }
    }
}
