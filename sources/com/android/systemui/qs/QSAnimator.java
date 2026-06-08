package com.android.systemui.qs;

import android.animation.ValueAnimator;
import android.util.Log;
import android.util.Pair;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.android.app.animation.Interpolators;
import com.android.systemui.haptics.qs.QSLongPressEffect;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.qs.PathInterpolatorBuilder;
import com.android.systemui.qs.QSPanelControllerBase;
import com.android.systemui.qs.TouchAnimator;
import com.android.systemui.qs.tileimpl.IgnorableChildLinearLayout;
import com.android.systemui.qs.tileimpl.QSIconViewImpl;
import com.android.systemui.qs.tileimpl.QSTileViewImpl;
import com.android.systemui.util.animation.UniqueObjectHostView;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class QSAnimator implements QSHost$Callback, TouchAnimator.Listener, View.OnLayoutChangeListener, View.OnAttachStateChangeListener {
    public TouchAnimator mAllPagesDelayedAnimator;
    public ArrayList mAllViews;
    public ArrayList mAnimatedQsViews;
    public TouchAnimator mBrightnessOpacityAnimator;
    public TouchAnimator mBrightnessTranslationAnimator;
    public int mCurrentPage;
    public DelayableExecutor mExecutor;
    public TouchAnimator mFirstPageAnimator;
    public QSHostAdapter mHost;
    public float mLastPosition;
    public int mLastQQSTileHeight;
    public boolean mNeedsAnimatorUpdate;
    public AnonymousClass1 mNonFirstPageListener;
    public SparseArray mNonFirstPageQSAnimators;
    public TouchAnimator mNonfirstPageAlphaAnimator;
    public int mNumQuickTiles;
    public boolean mOnFirstPage;
    public boolean mOnKeyguard;
    public HeightExpansionAnimator mOtherFirstPageTilesHeightAnimator;
    public PagedTileLayout mPagedLayout;
    public HeightExpansionAnimator mQQSTileHeightAnimator;
    public int mQQSTop;
    public TouchAnimator mQQSTranslationYAnimator;
    public QSExpansionPathInterpolator mQSExpansionPathInterpolator;
    public QSPanelController mQsPanelController;
    public View mQsRootView;
    public QuickQSPanelController mQuickQSPanelController;
    public QuickQSPanel mQuickQsPanel;
    public boolean mShowCollapsedOnKeyguard;
    public int[] mTmpLoc1;
    public int[] mTmpLoc2;
    public TouchAnimator mTranslationXAnimator;
    public TouchAnimator mTranslationYAnimator;
    public QSAnimator$$ExternalSyntheticLambda0 mUpdateAnimators;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class HeightExpansionAnimator {
        public final ValueAnimator mAnimator;
        public final QSAnimator mListener;
        public final AnonymousClass1 mUpdateListener;
        public final List mViews = new ArrayList();

        /* JADX INFO: renamed from: com.android.systemui.qs.QSAnimator$HeightExpansionAnimator$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass1 implements ValueAnimator.AnimatorUpdateListener {
            public float mLastT;
            public /* synthetic */ HeightExpansionAnimator this$0;

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float animatedFraction = valueAnimator.getAnimatedFraction();
                int size = ((ArrayList) this.this$0.mViews).size();
                int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                for (int i = 0; i < size; i++) {
                    View view = (View) ((ArrayList) this.this$0.mViews).get(i);
                    if (view instanceof QSTileViewImpl) {
                        QSTileViewImpl qSTileViewImpl = (QSTileViewImpl) view;
                        if (qSTileViewImpl.heightOverride != iIntValue) {
                            qSTileViewImpl.heightOverride = iIntValue;
                            QSLongPressEffect qSLongPressEffect = qSTileViewImpl.longPressEffect;
                            if ((qSLongPressEffect != null ? qSLongPressEffect.state : null) != QSLongPressEffect.State.RUNNING_BACKWARDS_FROM_CANCEL) {
                                qSTileViewImpl.updateHeight();
                            }
                        }
                    } else {
                        view.setBottom(view.getTop() + iIntValue);
                    }
                }
                if (animatedFraction == 0.0f) {
                    this.this$0.mListener.onAnimationAtStart();
                } else if (animatedFraction == 1.0f) {
                    this.this$0.mListener.onAnimationAtEnd();
                } else {
                    float f = this.mLastT;
                    if (f <= 0.0f || f == 1.0f) {
                        this.this$0.mListener.onAnimationStarted();
                    }
                }
                this.mLastT = animatedFraction;
            }
        }

        public HeightExpansionAnimator(QSAnimator qSAnimator, int i, int i2) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = this;
            anonymousClass1.mLastT = -1.0f;
            VarHandle.storeStoreFence();
            this.mUpdateListener = anonymousClass1;
            this.mListener = qSAnimator;
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i, i2);
            this.mAnimator = valueAnimatorOfInt;
            valueAnimatorOfInt.setRepeatCount(-1);
            valueAnimatorOfInt.setRepeatMode(2);
            valueAnimatorOfInt.addUpdateListener(anonymousClass1);
        }

        public final void resetViewsHeights() {
            int size = ((ArrayList) this.mViews).size();
            for (int i = 0; i < size; i++) {
                View view = (View) ((ArrayList) this.mViews).get(i);
                if (view instanceof QSTileViewImpl) {
                    QSTileViewImpl qSTileViewImpl = (QSTileViewImpl) view;
                    if (qSTileViewImpl.heightOverride != -1) {
                        qSTileViewImpl.heightOverride = -1;
                        QSLongPressEffect qSLongPressEffect = qSTileViewImpl.longPressEffect;
                        if ((qSLongPressEffect != null ? qSLongPressEffect.state : null) != QSLongPressEffect.State.RUNNING_BACKWARDS_FROM_CANCEL) {
                            qSTileViewImpl.updateHeight();
                        }
                    }
                    qSTileViewImpl.updateHeight();
                } else {
                    view.setBottom(view.getMeasuredHeight() + view.getTop());
                }
            }
        }
    }

    public static void getRelativePosition(int[] iArr, View view, View view2) {
        iArr[0] = view.getWidth() / 2;
        iArr[1] = 0;
        getRelativePositionInt(iArr, view, view2);
    }

    public static void getRelativePositionInt(int[] iArr, View view, View view2) {
        if (view == view2 || view == null) {
            return;
        }
        if (!view.getClass().equals(SideLabelTileLayout.class)) {
            iArr[0] = view.getLeft() + iArr[0];
            iArr[1] = view.getTop() + iArr[1];
        }
        if (!(view instanceof PagedTileLayout)) {
            iArr[0] = iArr[0] - view.getScrollX();
            iArr[1] = iArr[1] - view.getScrollY();
        }
        getRelativePositionInt(iArr, (View) view.getParent(), view2);
    }

    public final void addNonFirstPageAnimators(int i) {
        Pair pair;
        List list;
        QSTileViewImpl qSTileViewImpl;
        int i2;
        int measuredHeight;
        if (this.mPagedLayout == null) {
            pair = null;
        } else {
            TouchAnimator.Builder builder = new TouchAnimator.Builder();
            builder.mInterpolator = this.mQSExpansionPathInterpolator.getYInterpolator();
            TouchAnimator.Builder builder2 = new TouchAnimator.Builder();
            builder2.mStartDelay = 0.15f;
            builder2.mEndDelay = 0.7f;
            SideLabelTileLayout sideLabelTileLayout = (SideLabelTileLayout) this.mQuickQsPanel.mTileLayout;
            View view = this.mQsRootView;
            PagedTileLayout pagedTileLayout = this.mPagedLayout;
            pagedTileLayout.getClass();
            ArrayList arrayList = new ArrayList();
            int i3 = 0;
            boolean z = true;
            if (i >= 0) {
                TileLayout tileLayout = (TileLayout) pagedTileLayout.mPages.get(0);
                int iMax = Math.max(tileLayout.mColumns * tileLayout.mRows, 1);
                int i4 = (i + 1) * iMax;
                for (int i5 = i * iMax; i5 < i4 && i5 < pagedTileLayout.mTiles.size(); i5++) {
                    arrayList.add(((QSPanelControllerBase.TileRecord) pagedTileLayout.mTiles.get(i5)).tile.getTileSpec());
                }
            }
            boolean zIsEmpty = arrayList.isEmpty();
            List list2 = arrayList;
            if (zIsEmpty) {
                List specs = this.mHost.getSpecs();
                Log.e("QSAnimator", "Trying to create animators for empty page " + i + ". Tiles: " + specs);
                list2 = specs;
            }
            int i6 = -1;
            int i7 = -1;
            int i8 = 0;
            HeightExpansionAnimator heightExpansionAnimator = null;
            List list3 = list2;
            while (i8 < list3.size()) {
                QSPanelController qSPanelController = this.mQsPanelController;
                String str = (String) list3.get(i8);
                ArrayList arrayList2 = qSPanelController.mRecords;
                int i9 = i3;
                int size = arrayList2.size();
                boolean z2 = z;
                int i10 = i9;
                List list4 = list3;
                while (true) {
                    if (i10 >= size) {
                        list = list4;
                        qSTileViewImpl = null;
                        break;
                    }
                    Object obj = arrayList2.get(i10);
                    i10++;
                    QSPanelControllerBase.TileRecord tileRecord = (QSPanelControllerBase.TileRecord) obj;
                    List list5 = list4;
                    if (Objects.equals(tileRecord.tile.getTileSpec(), str)) {
                        qSTileViewImpl = tileRecord.tileView;
                        list = list5;
                        break;
                    }
                    list4 = list5;
                }
                getRelativePosition(this.mTmpLoc2, qSTileViewImpl, view);
                float f = -(this.mTmpLoc2[z2 ? 1 : 0] - (((int) (((sideLabelTileLayout.mCellHeight * ((sideLabelTileLayout.mSquishinessFraction * 0.9f) + 0.1f)) + sideLabelTileLayout.mCellMarginVertical) * (i8 / sideLabelTileLayout.mColumns))) + this.mQQSTop));
                float[] fArr = new float[2];
                fArr[i9] = f;
                fArr[z2 ? 1 : 0] = 0.0f;
                builder.addFloat(qSTileViewImpl, "translationY", fArr);
                int measuredHeight2 = (qSTileViewImpl.getMeasuredHeight() - this.mLastQQSTileHeight) / 2;
                QSIconViewImpl qSIconViewImpl = qSTileViewImpl.icon;
                float f2 = -measuredHeight2;
                SideLabelTileLayout sideLabelTileLayout2 = sideLabelTileLayout;
                float[] fArr2 = new float[2];
                fArr2[i9] = f2;
                fArr2[z2 ? 1 : 0] = 0.0f;
                builder.addFloat(qSIconViewImpl, "translationY", fArr2);
                ViewGroup viewGroup = qSTileViewImpl.sideView;
                if (viewGroup == null) {
                    viewGroup = null;
                }
                float[] fArr3 = new float[2];
                fArr3[i9] = f2;
                fArr3[z2 ? 1 : 0] = 0.0f;
                builder.addFloat(viewGroup, "translationY", fArr3);
                TextView textView = qSTileViewImpl.secondaryLabel;
                if (textView == null) {
                    textView = null;
                }
                if (textView.getVisibility() == 0) {
                    TextView textView2 = qSTileViewImpl.secondaryLabel;
                    if (textView2 == null) {
                        textView2 = null;
                    }
                    i2 = 2;
                    measuredHeight = textView2.getMeasuredHeight() / 2;
                } else {
                    i2 = 2;
                    measuredHeight = i9;
                }
                int i11 = measuredHeight2 - measuredHeight;
                IgnorableChildLinearLayout ignorableChildLinearLayout = qSTileViewImpl.labelContainer;
                if (ignorableChildLinearLayout == null) {
                    ignorableChildLinearLayout = null;
                }
                float f3 = -i11;
                float[] fArr4 = new float[i2];
                fArr4[i9] = f3;
                fArr4[z2 ? 1 : 0] = 0.0f;
                builder.addFloat(ignorableChildLinearLayout, "translationY", fArr4);
                TextView textView3 = qSTileViewImpl.secondaryLabel;
                if (textView3 == null) {
                    textView3 = null;
                }
                builder.addFloat(textView3, "alpha", 0.0f, 0.3f, 1.0f);
                IgnorableChildLinearLayout ignorableChildLinearLayout2 = qSTileViewImpl.labelContainer;
                if (ignorableChildLinearLayout2 == null) {
                    ignorableChildLinearLayout2 = null;
                }
                builder2.addFloat(ignorableChildLinearLayout2, "alpha", 0.0f, 1.0f);
                builder2.addFloat(qSTileViewImpl.icon, "alpha", 0.0f, 1.0f);
                ViewGroup viewGroup2 = qSTileViewImpl.sideView;
                if (viewGroup2 == null) {
                    viewGroup2 = null;
                }
                builder2.addFloat(viewGroup2, "alpha", 0.0f, 1.0f);
                int top = qSTileViewImpl.getTop();
                if (top != i6) {
                    i7++;
                    i6 = top;
                }
                if (i8 < this.mQuickQsPanel.mTileLayout.getNumVisibleTiles() || i7 < 2) {
                    builder.addFloat(qSTileViewImpl, "alpha", 0.6f, 1.0f);
                } else {
                    float[] fArr5 = new float[i7];
                    fArr5[i7 - 1] = 1.0f;
                    builder.addFloat(qSTileViewImpl, "alpha", fArr5);
                }
                if (heightExpansionAnimator == null) {
                    heightExpansionAnimator = new HeightExpansionAnimator(this, this.mLastQQSTileHeight, qSTileViewImpl.getMeasuredHeight());
                    heightExpansionAnimator.mAnimator.setInterpolator(this.mQSExpansionPathInterpolator.getYInterpolator());
                }
                heightExpansionAnimator.mViews.add(qSTileViewImpl);
                qSTileViewImpl.setClipChildren(z2);
                qSTileViewImpl.setClipToPadding(z2);
                this.mAllViews.add(qSTileViewImpl);
                ArrayList arrayList3 = this.mAllViews;
                TextView textView4 = qSTileViewImpl.secondaryLabel;
                if (textView4 == null) {
                    textView4 = null;
                }
                arrayList3.add(textView4);
                this.mAllViews.add(qSTileViewImpl.icon);
                ArrayList arrayList4 = this.mAllViews;
                ViewGroup viewGroup3 = qSTileViewImpl.sideView;
                if (viewGroup3 == null) {
                    viewGroup3 = null;
                }
                arrayList4.add(viewGroup3);
                ArrayList arrayList5 = this.mAllViews;
                IgnorableChildLinearLayout ignorableChildLinearLayout3 = qSTileViewImpl.labelContainer;
                if (ignorableChildLinearLayout3 == null) {
                    ignorableChildLinearLayout3 = null;
                }
                arrayList5.add(ignorableChildLinearLayout3);
                i8++;
                z = z2 ? 1 : 0;
                i3 = i9;
                list3 = list;
                sideLabelTileLayout = sideLabelTileLayout2;
            }
            builder.addFloat(builder2.build(), "position", 0.0f, 1.0f);
            pair = new Pair(heightExpansionAnimator, builder.build());
        }
        if (pair != null) {
            this.mNonFirstPageQSAnimators.put(i, pair);
        }
    }

    public final void clearAnimationState() {
        int size = this.mAllViews.size();
        this.mQuickQsPanel.setAlpha(0.0f);
        for (int i = 0; i < size; i++) {
            View view = (View) this.mAllViews.get(i);
            view.setAlpha(1.0f);
            view.setTranslationX(0.0f);
            view.setTranslationY(0.0f);
            view.setScaleY(1.0f);
            if (view instanceof SideLabelTileLayout) {
                SideLabelTileLayout sideLabelTileLayout = (SideLabelTileLayout) view;
                sideLabelTileLayout.setClipChildren(false);
                sideLabelTileLayout.setClipToPadding(false);
            }
        }
        HeightExpansionAnimator heightExpansionAnimator = this.mQQSTileHeightAnimator;
        if (heightExpansionAnimator != null) {
            heightExpansionAnimator.resetViewsHeights();
        }
        HeightExpansionAnimator heightExpansionAnimator2 = this.mOtherFirstPageTilesHeightAnimator;
        if (heightExpansionAnimator2 != null) {
            heightExpansionAnimator2.resetViewsHeights();
        }
        for (int i2 = 0; i2 < this.mNonFirstPageQSAnimators.size(); i2++) {
            ((HeightExpansionAnimator) ((Pair) this.mNonFirstPageQSAnimators.valueAt(i2)).first).resetViewsHeights();
        }
        int size2 = this.mAnimatedQsViews.size();
        for (int i3 = 0; i3 < size2; i3++) {
            ((View) this.mAnimatedQsViews.get(i3)).setVisibility(0);
        }
    }

    @Override // com.android.systemui.qs.TouchAnimator.Listener
    public final void onAnimationAtEnd() {
        this.mQuickQsPanel.setVisibility(4);
        int size = this.mAnimatedQsViews.size();
        for (int i = 0; i < size; i++) {
            ((View) this.mAnimatedQsViews.get(i)).setVisibility(0);
        }
    }

    @Override // com.android.systemui.qs.TouchAnimator.Listener
    public final void onAnimationAtStart() {
        this.mQuickQsPanel.setVisibility(0);
    }

    @Override // com.android.systemui.qs.TouchAnimator.Listener
    public final void onAnimationStarted() {
        updateQQSVisibility();
        if (this.mOnFirstPage) {
            int size = this.mAnimatedQsViews.size();
            for (int i = 0; i < size; i++) {
                ((View) this.mAnimatedQsViews.get(i)).setVisibility(4);
            }
        }
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (i == i5 && i2 == i6 && i3 == i7 && i4 == i8) {
            return;
        }
        ((ExecutorImpl) this.mExecutor).execute(this.mUpdateAnimators);
    }

    public final void onPageChanged(int i, boolean z) {
        if (i != -1 && this.mCurrentPage != i) {
            this.mCurrentPage = i;
            if (!z && !this.mNonFirstPageQSAnimators.contains(i)) {
                addNonFirstPageAnimators(i);
            }
        }
        if (this.mOnFirstPage == z) {
            return;
        }
        if (!z) {
            clearAnimationState();
        }
        this.mOnFirstPage = z;
    }

    @Override // com.android.systemui.qs.QSHost$Callback
    public final void onTilesChanged() {
        this.mExecutor.executeDelayed(this.mUpdateAnimators, 100L);
        this.mNeedsAnimatorUpdate = true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        updateAnimators();
        setPosition(this.mLastPosition);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.mHost.removeCallback(this);
    }

    public final void setPosition(float f) {
        if (this.mNeedsAnimatorUpdate) {
            updateAnimators();
        }
        if (this.mFirstPageAnimator == null) {
            return;
        }
        if (this.mOnKeyguard) {
            f = this.mShowCollapsedOnKeyguard ? 0.0f : 1.0f;
        }
        this.mLastPosition = f;
        if (this.mOnFirstPage) {
            this.mQuickQsPanel.setAlpha(1.0f);
            this.mFirstPageAnimator.setPosition(f);
            this.mTranslationYAnimator.setPosition(f);
            this.mTranslationXAnimator.setPosition(f);
            HeightExpansionAnimator heightExpansionAnimator = this.mOtherFirstPageTilesHeightAnimator;
            if (heightExpansionAnimator != null) {
                heightExpansionAnimator.mAnimator.setCurrentFraction(f);
            }
        } else {
            this.mNonfirstPageAlphaAnimator.setPosition(f);
        }
        for (int i = 0; i < this.mNonFirstPageQSAnimators.size(); i++) {
            Pair pair = (Pair) this.mNonFirstPageQSAnimators.valueAt(i);
            if (pair != null) {
                ((HeightExpansionAnimator) pair.first).mAnimator.setCurrentFraction(f);
                ((TouchAnimator) pair.second).setPosition(f);
            }
        }
        HeightExpansionAnimator heightExpansionAnimator2 = this.mQQSTileHeightAnimator;
        if (heightExpansionAnimator2 != null) {
            heightExpansionAnimator2.mAnimator.setCurrentFraction(f);
        }
        this.mQQSTranslationYAnimator.setPosition(f);
        this.mAllPagesDelayedAnimator.setPosition(f);
        TouchAnimator touchAnimator = this.mBrightnessOpacityAnimator;
        if (touchAnimator != null) {
            touchAnimator.setPosition(f);
        }
        TouchAnimator touchAnimator2 = this.mBrightnessTranslationAnimator;
        if (touchAnimator2 != null) {
            touchAnimator2.setPosition(f);
        }
    }

    public final void translateContent(View view, View view2, View view3, int i, int i2, int[] iArr, TouchAnimator.Builder builder, TouchAnimator.Builder builder2, TouchAnimator.Builder builder3) {
        getRelativePosition(iArr, view, view3);
        int i3 = iArr[0];
        int i4 = iArr[1];
        getRelativePosition(iArr, view2, view3);
        int i5 = iArr[0];
        int i6 = iArr[1];
        builder.addFloat(view, "translationX", 0.0f, (i5 - i3) - i);
        builder.addFloat(view2, "translationX", -r9, 0.0f);
        builder3.addFloat(view, "translationY", 0.0f, (i6 - i4) - i2);
        builder2.addFloat(view2, "translationY", -r12, 0.0f);
        this.mAllViews.add(view);
        this.mAllViews.add(view2);
    }

    public final void updateAnimators() {
        String str;
        String str2;
        TouchAnimator.Builder builder;
        Object obj;
        int i;
        UniqueObjectHostView uniqueObjectHostView;
        QSTileViewImpl qSTileViewImpl;
        int i2;
        String str3;
        TouchAnimator.Builder builder2;
        Object obj2;
        int i3;
        String str4;
        String str5;
        TouchAnimator.Builder builder3;
        QSTileViewImpl qSTileViewImpl2;
        int i4 = 0;
        this.mNeedsAnimatorUpdate = false;
        TouchAnimator.Builder builder4 = new TouchAnimator.Builder();
        TouchAnimator.Builder builder5 = new TouchAnimator.Builder();
        TouchAnimator.Builder builder6 = new TouchAnimator.Builder();
        TouchAnimator.Builder builder7 = new TouchAnimator.Builder();
        TouchAnimator.Builder builder8 = new TouchAnimator.Builder();
        TouchAnimator.Builder builder9 = new TouchAnimator.Builder();
        builder9.mInterpolator = Interpolators.ACCELERATE;
        List<QSTile> currentQSTiles = this.mHost.interactor.getCurrentQSTiles();
        clearAnimationState();
        this.mNonFirstPageQSAnimators.clear();
        this.mAllViews.clear();
        this.mAnimatedQsViews.clear();
        this.mQQSTileHeightAnimator = null;
        this.mOtherFirstPageTilesHeightAnimator = null;
        this.mNumQuickTiles = this.mQuickQsPanel.mMaxTiles;
        Object tileLayout = this.mQsPanelController.getTileLayout();
        this.mAllViews.add((View) tileLayout);
        this.mLastQQSTileHeight = 0;
        String str6 = "translationY";
        String str7 = "alpha";
        if (this.mQsPanelController.mRecords.isEmpty()) {
            str = "translationY";
            str2 = "alpha";
            builder = builder4;
            obj = tileLayout;
            i = 2;
        } else {
            int i5 = 0;
            for (QSTile qSTile : currentQSTiles) {
                ArrayList arrayList = this.mQsPanelController.mRecords;
                int size = arrayList.size();
                int i6 = i4;
                while (true) {
                    if (i6 >= size) {
                        qSTileViewImpl = null;
                        break;
                    }
                    Object obj3 = arrayList.get(i6);
                    int i7 = i6 + 1;
                    QSPanelControllerBase.TileRecord tileRecord = (QSPanelControllerBase.TileRecord) obj3;
                    if (tileRecord.tile == qSTile) {
                        qSTileViewImpl = tileRecord.tileView;
                        break;
                    }
                    i6 = i7;
                }
                if (qSTileViewImpl == null) {
                    Log.e("QSAnimator", "tileView is null " + qSTile.getTileSpec());
                    i2 = i5;
                } else {
                    PagedTileLayout pagedTileLayout = this.mPagedLayout;
                    if (pagedTileLayout != null) {
                        if (i5 >= (pagedTileLayout.mPages.size() == 0 ? 0 : ((TileLayout) pagedTileLayout.mPages.get(0)).mRecords.size())) {
                            break;
                        }
                    }
                    View view = this.mQsRootView;
                    if (i5 < this.mQuickQSPanelController.getTileLayout().getNumVisibleTiles()) {
                        ArrayList arrayList2 = this.mQuickQSPanelController.mRecords;
                        int size2 = arrayList2.size();
                        i2 = i5;
                        int i8 = 0;
                        while (true) {
                            if (i8 >= size2) {
                                qSTileViewImpl2 = null;
                                break;
                            }
                            Object obj4 = arrayList2.get(i8);
                            int i9 = i8 + 1;
                            QSPanelControllerBase.TileRecord tileRecord2 = (QSPanelControllerBase.TileRecord) obj4;
                            ArrayList arrayList3 = arrayList2;
                            if (tileRecord2.tile == qSTile) {
                                qSTileViewImpl2 = tileRecord2.tileView;
                                break;
                            } else {
                                arrayList2 = arrayList3;
                                i8 = i9;
                            }
                        }
                        if (qSTileViewImpl2 != null) {
                            getRelativePosition(this.mTmpLoc1, qSTileViewImpl2, view);
                            getRelativePosition(this.mTmpLoc2, qSTileViewImpl, view);
                            int[] iArr = this.mTmpLoc2;
                            int i10 = iArr[1];
                            int[] iArr2 = this.mTmpLoc1;
                            int i11 = i10 - iArr2[1];
                            int i12 = iArr[0] - iArr2[0];
                            builder6.addFloat(qSTileViewImpl2, str6, 0.0f, i11);
                            builder5.addFloat(qSTileViewImpl, str6, -i11, 0.0f);
                            builder7.addFloat(qSTileViewImpl2, "translationX", 0.0f, i12);
                            builder7.addFloat(qSTileViewImpl, "translationX", -i12, 0.0f);
                            if (this.mQQSTileHeightAnimator == null) {
                                this.mQQSTileHeightAnimator = new HeightExpansionAnimator(this, qSTileViewImpl2.getMeasuredHeight(), qSTileViewImpl.getMeasuredHeight());
                                this.mLastQQSTileHeight = qSTileViewImpl2.getMeasuredHeight();
                            }
                            this.mQQSTileHeightAnimator.mViews.add(qSTileViewImpl2);
                            String str8 = str7;
                            str3 = str6;
                            builder2 = builder4;
                            obj2 = tileLayout;
                            i3 = i2;
                            translateContent(qSTileViewImpl2.icon, qSTileViewImpl.icon, view, i12, i11, this.mTmpLoc1, builder7, builder5, builder6);
                            View view2 = qSTileViewImpl2.labelContainer;
                            if (view2 == null) {
                                view2 = null;
                            }
                            View view3 = qSTileViewImpl.labelContainer;
                            if (view3 == null) {
                                view3 = null;
                            }
                            translateContent(view2, view3, view, i12, i11, this.mTmpLoc1, builder7, builder5, builder6);
                            View view4 = qSTileViewImpl2.sideView;
                            if (view4 == null) {
                                view4 = null;
                            }
                            View view5 = qSTileViewImpl.sideView;
                            if (view5 == null) {
                                view5 = null;
                            }
                            translateContent(view4, view5, view, i12, i11, this.mTmpLoc1, builder7, builder5, builder6);
                            TextView textView = qSTileViewImpl2.secondaryLabel;
                            if (textView == null) {
                                textView = null;
                            }
                            str4 = str8;
                            builder9.addFloat(textView, str4, 0.0f, 1.0f);
                            TextView textView2 = qSTileViewImpl2.secondaryLabel;
                            if (textView2 == null) {
                                textView2 = null;
                            }
                            builder8.addFloat(textView2, str4, 0.0f, 0.0f);
                            this.mAnimatedQsViews.add(qSTileViewImpl);
                            this.mAllViews.add(qSTileViewImpl2);
                            ArrayList arrayList4 = this.mAllViews;
                            TextView textView3 = qSTileViewImpl2.secondaryLabel;
                            if (textView3 == null) {
                                textView3 = null;
                            }
                            arrayList4.add(textView3);
                        }
                    } else {
                        str3 = str6;
                        builder2 = builder4;
                        obj2 = tileLayout;
                        i3 = i5;
                        str4 = str7;
                        PagedTileLayout pagedTileLayout2 = this.mPagedLayout;
                        if (pagedTileLayout2 != null) {
                            int i13 = pagedTileLayout2.mPages.size() == 0 ? 0 : ((TileLayout) pagedTileLayout2.mPages.get(0)).mColumns;
                            if (i3 < (((this.mNumQuickTiles + i13) - 1) / i13) * i13) {
                            }
                            this.mAllViews.add(qSTileViewImpl);
                            int i14 = i3 + 1;
                            str7 = str4;
                            builder4 = builder3;
                            tileLayout = obj2;
                            i4 = 0;
                            str6 = str5;
                            i5 = i14;
                        }
                        getRelativePosition(this.mTmpLoc1, (SideLabelTileLayout) this.mQuickQsPanel.mTileLayout, view);
                        this.mQQSTop = this.mTmpLoc1[1];
                        getRelativePosition(this.mTmpLoc2, qSTileViewImpl, view);
                        str5 = str3;
                        builder5.addFloat(qSTileViewImpl, str5, -(this.mTmpLoc2[1] - (((int) (((r2.mCellHeight * ((r2.mSquishinessFraction * 0.9f) + 0.1f)) + r2.mCellMarginVertical) * (i3 / r2.mColumns))) + this.mTmpLoc1[1])), 0.0f);
                        if (this.mOtherFirstPageTilesHeightAnimator == null) {
                            this.mOtherFirstPageTilesHeightAnimator = new HeightExpansionAnimator(this, this.mLastQQSTileHeight, qSTileViewImpl.getMeasuredHeight());
                        }
                        this.mOtherFirstPageTilesHeightAnimator.mViews.add(qSTileViewImpl);
                        qSTileViewImpl.setClipChildren(true);
                        qSTileViewImpl.setClipToPadding(true);
                        TextView textView4 = qSTileViewImpl.secondaryLabel;
                        if (textView4 == null) {
                            textView4 = null;
                        }
                        builder3 = builder2;
                        builder3.addFloat(textView4, str4, 0.0f, 1.0f);
                        ArrayList arrayList5 = this.mAllViews;
                        TextView textView5 = qSTileViewImpl.secondaryLabel;
                        if (textView5 == null) {
                            textView5 = null;
                        }
                        arrayList5.add(textView5);
                        this.mAllViews.add(qSTileViewImpl);
                        int i142 = i3 + 1;
                        str7 = str4;
                        builder4 = builder3;
                        tileLayout = obj2;
                        i4 = 0;
                        str6 = str5;
                        i5 = i142;
                    }
                    builder3 = builder2;
                    str5 = str3;
                    this.mAllViews.add(qSTileViewImpl);
                    int i1422 = i3 + 1;
                    str7 = str4;
                    builder4 = builder3;
                    tileLayout = obj2;
                    i4 = 0;
                    str6 = str5;
                    i5 = i1422;
                }
                i5 = i2;
                i4 = 0;
            }
            str = str6;
            str2 = str7;
            builder = builder4;
            obj = tileLayout;
            i = 2;
            int i15 = this.mCurrentPage;
            if (i15 != 0) {
                addNonFirstPageAnimators(i15);
            }
        }
        this.mBrightnessTranslationAnimator = null;
        this.mBrightnessOpacityAnimator = null;
        View view6 = ((QSPanel) this.mQsPanelController.mView).mBrightnessView;
        View view7 = ((QSPanel) this.mQuickQSPanelController.mView).mBrightnessView;
        if (view7 != null && view7.getVisibility() == 0) {
            this.mAnimatedQsViews.add(view6);
            this.mAllViews.add(view7);
            int[] iArr3 = new int[i];
            int[] iArr4 = new int[i];
            View view8 = this.mQsRootView;
            getRelativePositionInt(iArr3, view6, view8);
            getRelativePositionInt(iArr4, view7, view8);
            int i16 = iArr3[1] - iArr4[1];
            TouchAnimator.Builder builder10 = new TouchAnimator.Builder();
            float[] fArr = new float[i];
            // fill-array-data instruction
            fArr[0] = 0.3f;
            fArr[1] = 1.0f;
            builder10.addFloat(view6, "sliderScaleY", fArr);
            float[] fArr2 = new float[i];
            fArr2[0] = 0.0f;
            fArr2[1] = i16;
            builder10.addFloat(view7, str, fArr2);
            builder10.mInterpolator = this.mQSExpansionPathInterpolator.getYInterpolator();
            this.mBrightnessTranslationAnimator = builder10.build();
        } else if (view6 != null) {
            View view9 = this.mQsRootView;
            View view10 = (View) this.mQsPanelController.getTileLayout();
            View view11 = (View) this.mQuickQSPanelController.getTileLayout();
            getRelativePosition(this.mTmpLoc1, view10, view9);
            getRelativePosition(this.mTmpLoc2, view11, view9);
            int i17 = this.mTmpLoc2[1] - this.mTmpLoc1[1];
            TouchAnimator.Builder builder11 = new TouchAnimator.Builder();
            float measuredHeight = (view6.getMeasuredHeight() * 0.5f) + i17;
            float[] fArr3 = new float[i];
            fArr3[0] = measuredHeight;
            fArr3[1] = 0.0f;
            builder11.addFloat(view6, str, fArr3);
            float[] fArr4 = new float[i];
            // fill-array-data instruction
            fArr4[0] = 0.0f;
            fArr4[1] = 1.0f;
            builder11.addFloat(view6, "sliderScaleY", fArr4);
            builder11.mInterpolator = this.mQSExpansionPathInterpolator.getYInterpolator();
            this.mBrightnessTranslationAnimator = builder11.build();
            TouchAnimator.Builder builder12 = new TouchAnimator.Builder();
            float[] fArr5 = new float[i];
            // fill-array-data instruction
            fArr5[0] = 0.0f;
            fArr5[1] = 1.0f;
            builder12.addFloat(view6, str2, fArr5);
            builder12.mStartDelay = 0.2f;
            builder12.mEndDelay = 0.5f;
            this.mBrightnessOpacityAnimator = builder12.build();
            this.mAllViews.add(view6);
        }
        float[] fArr6 = new float[i];
        // fill-array-data instruction
        fArr6[0] = 0.0f;
        fArr6[1] = 1.0f;
        Object obj5 = obj;
        builder.addFloat(obj5, str2, fArr6);
        float[] fArr7 = new float[i];
        // fill-array-data instruction
        fArr7[0] = 0.0f;
        fArr7[1] = 1.0f;
        builder.addFloat(builder9.build(), "position", fArr7);
        builder.mListener = this;
        this.mFirstPageAnimator = builder.build();
        TouchAnimator.Builder builder13 = new TouchAnimator.Builder();
        builder13.mStartDelay = 0.86f;
        if (!this.mQsPanelController.shouldUseHorizontalLayout() || (uniqueObjectHostView = this.mQsPanelController.mMediaHost.hostView) == null) {
            this.mQsPanelController.mMediaHost.hostView.setAlpha(1.0f);
        } else {
            float[] fArr8 = new float[i];
            // fill-array-data instruction
            fArr8[0] = 0.0f;
            fArr8[1] = 1.0f;
            builder13.addFloat(uniqueObjectHostView, str2, fArr8);
        }
        this.mAllPagesDelayedAnimator = builder13.build();
        builder5.mInterpolator = this.mQSExpansionPathInterpolator.getYInterpolator();
        builder6.mInterpolator = this.mQSExpansionPathInterpolator.getYInterpolator();
        PathInterpolatorBuilder pathInterpolatorBuilder = this.mQSExpansionPathInterpolator.pathInterpolatorBuilder;
        pathInterpolatorBuilder.getClass();
        builder7.mInterpolator = new PathInterpolatorBuilder.PathInterpolator(pathInterpolatorBuilder.mDist, pathInterpolatorBuilder.mX);
        if (this.mOnFirstPage) {
            this.mQQSTranslationYAnimator = builder6.build();
        }
        this.mTranslationYAnimator = builder5.build();
        this.mTranslationXAnimator = builder7.build();
        HeightExpansionAnimator heightExpansionAnimator = this.mQQSTileHeightAnimator;
        if (heightExpansionAnimator != null) {
            heightExpansionAnimator.mAnimator.setInterpolator(this.mQSExpansionPathInterpolator.getYInterpolator());
        }
        HeightExpansionAnimator heightExpansionAnimator2 = this.mOtherFirstPageTilesHeightAnimator;
        if (heightExpansionAnimator2 != null) {
            heightExpansionAnimator2.mAnimator.setInterpolator(this.mQSExpansionPathInterpolator.getYInterpolator());
        }
        float[] fArr9 = new float[i];
        // fill-array-data instruction
        fArr9[0] = 1.0f;
        fArr9[1] = 0.0f;
        builder8.addFloat(this.mQuickQsPanel, str2, fArr9);
        float[] fArr10 = new float[i];
        // fill-array-data instruction
        fArr10[0] = 0.0f;
        fArr10[1] = 1.0f;
        builder8.addFloat(obj5, str2, fArr10);
        builder8.mListener = this.mNonFirstPageListener;
        builder8.mEndDelay = 0.9f;
        this.mNonfirstPageAlphaAnimator = builder8.build();
    }

    public final void updateQQSVisibility() {
        this.mQuickQsPanel.setVisibility((!this.mOnKeyguard || this.mShowCollapsedOnKeyguard) ? 0 : 4);
    }

    /* JADX INFO: renamed from: com.android.systemui.qs.QSAnimator$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements TouchAnimator.Listener {
        public /* synthetic */ QSAnimator this$0;

        @Override // com.android.systemui.qs.TouchAnimator.Listener
        public final void onAnimationAtEnd() {
            this.this$0.mQuickQsPanel.setVisibility(4);
        }

        @Override // com.android.systemui.qs.TouchAnimator.Listener
        public final void onAnimationStarted() {
            this.this$0.mQuickQsPanel.setVisibility(0);
        }

        @Override // com.android.systemui.qs.TouchAnimator.Listener
        public final void onAnimationAtStart() {
        }
    }
}
