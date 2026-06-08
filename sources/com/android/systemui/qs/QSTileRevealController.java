package com.android.systemui.qs;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.os.Handler;
import android.util.ArraySet;
import android.util.Property;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import com.android.systemui.Prefs;
import com.android.systemui.qs.QSPanelControllerBase;
import com.android.systemui.qs.customize.QSCustomizerController;
import com.android.systemui.qs.tileimpl.QSTileViewImpl;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class QSTileRevealController {
    public Context mContext;
    public Handler mHandler;
    public PagedTileLayout mPagedTileLayout;
    public QSPanelController mQSPanelController;
    public QSCustomizerController mQsCustomizerController;
    public AnonymousClass1 mRevealQsTiles;
    public ArraySet mTilesToReveal;

    /* JADX INFO: renamed from: com.android.systemui.qs.QSTileRevealController$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ QSTileRevealController this$0;

        @Override // java.lang.Runnable
        public final void run() {
            QSTileRevealController qSTileRevealController = this.this$0;
            final PagedTileLayout pagedTileLayout = qSTileRevealController.mPagedTileLayout;
            ArraySet arraySet = qSTileRevealController.mTilesToReveal;
            final QSTileRevealController$1$$ExternalSyntheticLambda0 qSTileRevealController$1$$ExternalSyntheticLambda0 = new QSTileRevealController$1$$ExternalSyntheticLambda0();
            qSTileRevealController$1$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            pagedTileLayout.getClass();
            boolean z = arraySet.isEmpty() || pagedTileLayout.mPages.size() < 2;
            boolean z2 = (pagedTileLayout.getScrollX() == 0 && pagedTileLayout.mFakeDragging) ? false : true;
            if (z || z2 || pagedTileLayout.mRunningInTestHarness || !pagedTileLayout.beginFakeDrag()) {
                return;
            }
            int size = pagedTileLayout.mPages.size() - 1;
            TileLayout tileLayout = (TileLayout) pagedTileLayout.mPages.get(size);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = tileLayout.mRecords;
            int size2 = arrayList2.size();
            int i = 0;
            while (i < size2) {
                Object obj = arrayList2.get(i);
                i++;
                QSPanelControllerBase.TileRecord tileRecord = (QSPanelControllerBase.TileRecord) obj;
                if (arraySet.contains(tileRecord.tile.getTileSpec())) {
                    QSTileViewImpl qSTileViewImpl = tileRecord.tileView;
                    int size3 = arrayList.size();
                    qSTileViewImpl.setAlpha(0.0f);
                    qSTileViewImpl.setScaleX(0.0f);
                    qSTileViewImpl.setScaleY(0.0f);
                    ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(qSTileViewImpl, PropertyValuesHolder.ofFloat((Property<?, Float>) View.ALPHA, 1.0f), PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_X, 1.0f), PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_Y, 1.0f));
                    objectAnimatorOfPropertyValuesHolder.setDuration(450L);
                    objectAnimatorOfPropertyValuesHolder.setStartDelay(size3 * 85);
                    objectAnimatorOfPropertyValuesHolder.setInterpolator(new OvershootInterpolator(1.3f));
                    arrayList.add(objectAnimatorOfPropertyValuesHolder);
                }
            }
            if (arrayList.isEmpty()) {
                pagedTileLayout.endFakeDrag();
                return;
            }
            AnimatorSet animatorSet = new AnimatorSet();
            pagedTileLayout.mBounceAnimatorSet = animatorSet;
            animatorSet.playTogether(arrayList);
            pagedTileLayout.mBounceAnimatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.qs.PagedTileLayout.1
                public final /* synthetic */ QSTileRevealController$1$$ExternalSyntheticLambda0 val$postAnimation;

                public AnonymousClass1(final QSTileRevealController$1$$ExternalSyntheticLambda0 qSTileRevealController$1$$ExternalSyntheticLambda02) {
                    qSTileRevealController$1$$ExternalSyntheticLambda0 = qSTileRevealController$1$$ExternalSyntheticLambda02;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    PagedTileLayout.this.mBounceAnimatorSet = null;
                    qSTileRevealController$1$$ExternalSyntheticLambda0.run();
                }
            });
            pagedTileLayout.setOffscreenPageLimit(size);
            int width = pagedTileLayout.getWidth() * size;
            if (pagedTileLayout.isLayoutRtl()) {
                width = -width;
            }
            pagedTileLayout.scrollByX(width, 750);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Factory {
        public Context mContext;
        public QSCustomizerController mQsCustomizerController;
    }

    public final void addTileSpecsToRevealed(ArraySet arraySet) {
        Context context = this.mContext;
        ArraySet arraySet2 = new ArraySet(Prefs.get(context).getStringSet("QsTileSpecsRevealed", Collections.EMPTY_SET));
        arraySet2.addAll(arraySet);
        Prefs.get(this.mContext).edit().putStringSet("QsTileSpecsRevealed", arraySet2).apply();
    }
}
