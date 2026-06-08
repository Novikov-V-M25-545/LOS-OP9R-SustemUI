package com.android.systemui.qs;

import android.animation.AnimatorSet;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PagedTileLayout$$ExternalSyntheticLambda2 implements Runnable {
    public /* synthetic */ PagedTileLayout f$0;
    public /* synthetic */ int f$1;

    @Override // java.lang.Runnable
    public final void run() {
        PagedTileLayout pagedTileLayout = this.f$0;
        int i = this.f$1;
        PagedTileLayout$$ExternalSyntheticLambda0 pagedTileLayout$$ExternalSyntheticLambda0 = PagedTileLayout.SCROLL_CUBIC;
        pagedTileLayout.setCurrentItem(i, true);
        AnimatorSet animatorSet = pagedTileLayout.mBounceAnimatorSet;
        if (animatorSet != null) {
            animatorSet.start();
        }
        pagedTileLayout.setOffscreenPageLimit(1);
    }
}
