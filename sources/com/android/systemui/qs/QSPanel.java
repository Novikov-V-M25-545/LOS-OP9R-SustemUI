package com.android.systemui.qs;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.ArrayMap;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.qs.QSPanelControllerBase;
import com.android.systemui.qs.logging.QSLogger;
import com.android.systemui.tuner.TunerService;
import com.android.systemui.util.Utils;
import com.android.systemui.util.animation.UniqueObjectHostView;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class QSPanel extends LinearLayout implements TunerService.Tunable {
    public static final /* synthetic */ int $r8$clinit = 0;
    public View mBrightnessView;
    public boolean mCanCollapse;
    public final ArrayMap mChildrenLayoutTop;
    public final Rect mClippingRect;
    public Runnable mCollapseExpandAction;
    public int mContentMarginEnd;
    public final Context mContext;
    public boolean mExpanded;
    public View mFooter;
    public PageIndicator mFooterPageIndicator;
    public boolean mHadConfigurationChangeWhileDetached;
    public LinearLayout mHorizontalContentContainer;
    public LinearLayout mHorizontalLinearLayout;
    public boolean mListening;
    public UniqueObjectHostView mMediaHostView;
    public final int mMediaTopMargin;
    public final int mMediaTotalBottomMargin;
    public int mMovableContentStartIndex;
    public final List mOnConfigurationChangedListeners;
    public QSLogger mQsLogger;
    public boolean mShouldMoveMediaOnExpansion;
    public float mSquishinessFraction;
    public QSTileLayout mTileLayout;
    public boolean mUsingHorizontalLayout;
    public boolean mUsingMediaPlayer;

    /* JADX INFO: renamed from: com.android.systemui.qs.QSPanel$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements QSTile.Callback {
        public /* synthetic */ QSPanel this$0;
        public /* synthetic */ QSPanelControllerBase.TileRecord val$tileRecord;

        @Override // com.android.systemui.plugins.qs.QSTile.Callback
        public final void onStateChanged(QSTile.State state) {
            QSPanel qSPanel = this.this$0;
            QSPanelControllerBase.TileRecord tileRecord = this.val$tileRecord;
            qSPanel.getClass();
            tileRecord.tileView.onStateChanged(state);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface OnConfigurationChangedListener {
    }

    public QSPanel(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mOnConfigurationChangedListeners = new ArrayList();
        this.mSquishinessFraction = 1.0f;
        this.mChildrenLayoutTop = new ArrayMap();
        this.mClippingRect = new Rect();
        this.mShouldMoveMediaOnExpansion = true;
        this.mCanCollapse = true;
        this.mUsingMediaPlayer = Utils.useQsMediaPlayer(context);
        this.mMediaTotalBottomMargin = getResources().getDimensionPixelSize(R.dimen.quick_settings_bottom_margin_media);
        this.mMediaTopMargin = getResources().getDimensionPixelSize(R.dimen.qs_tile_margin_vertical);
        this.mContext = context;
        setOrientation(1);
        this.mMovableContentStartIndex = getChildCount();
    }

    public static void switchToParent(View view, ViewGroup viewGroup, int i, String str) {
        if (viewGroup == null) {
            Log.w(str, "Trying to move view to null parent", new IllegalStateException());
            return;
        }
        ViewGroup viewGroup2 = (ViewGroup) view.getParent();
        if (viewGroup2 != viewGroup) {
            if (viewGroup2 != null) {
                viewGroup2.removeView(view);
            }
            viewGroup.addView(view, i);
        } else {
            if (viewGroup.indexOfChild(view) == i) {
                return;
            }
            viewGroup.removeView(view);
            viewGroup.addView(view, i);
        }
    }

    public QSEvent closePanelEvent() {
        return QSEvent.QS_PANEL_COLLAPSED;
    }

    public String getDumpableTag() {
        return "QSPanel";
    }

    public View getMediaPlaceholder() {
        return null;
    }

    public QSTileLayout getOrCreateTileLayout() {
        if (this.mTileLayout == null) {
            QSTileLayout qSTileLayout = (QSTileLayout) LayoutInflater.from(this.mContext).inflate(R.layout.qs_paged_tile_layout, (ViewGroup) this, false);
            this.mTileLayout = qSTileLayout;
            qSTileLayout.setLogger(this.mQsLogger);
            this.mTileLayout.setSquishinessFraction(this.mSquishinessFraction);
        }
        return this.mTileLayout;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (!isAttachedToWindow()) {
            this.mHadConfigurationChangeWhileDetached = true;
        }
        List list = this.mOnConfigurationChangedListeners;
        QSPanel$$ExternalSyntheticLambda0 qSPanel$$ExternalSyntheticLambda0 = new QSPanel$$ExternalSyntheticLambda0();
        qSPanel$$ExternalSyntheticLambda0.f$0 = configuration;
        VarHandle.storeStoreFence();
        ((ArrayList) list).forEach(qSPanel$$ExternalSyntheticLambda0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.mHadConfigurationChangeWhileDetached = false;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.mFooter = findViewById(R.id.qs_footer);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.mCanCollapse) {
            accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_COLLAPSE);
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            this.mChildrenLayoutTop.put(childAt, Integer.valueOf(childAt.getTop()));
        }
        updateViewPositions();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        QSTileLayout qSTileLayout = this.mTileLayout;
        if (qSTileLayout instanceof PagedTileLayout) {
            PageIndicator pageIndicator = this.mFooterPageIndicator;
            if (pageIndicator != null) {
                pageIndicator.setNumPages(((PagedTileLayout) qSTileLayout).getNumPages());
            }
            if (((View) this.mTileLayout).getParent() == this) {
                int size = 10000 - View.MeasureSpec.getSize(i2);
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(10000, 1073741824);
                ((PagedTileLayout) this.mTileLayout).mExcessHeight = size;
                i2 = iMakeMeasureSpec;
            }
        }
        super.onMeasure(i, i2);
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() != 8) {
                int measuredHeight = childAt.getMeasuredHeight() + paddingTop;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
                paddingTop = marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + measuredHeight;
            }
        }
        setMeasuredDimension(getMeasuredWidth(), paddingTop);
    }

    @Override // com.android.systemui.tuner.TunerService.Tunable
    public void onTuningChanged(String str, String str2) {
        View view;
        if (!"qs_show_brightness".equals(str) || (view = this.mBrightnessView) == null) {
            return;
        }
        view.setVisibility(TunerService.parseIntegerSwitch(str2, true) ? 0 : 8);
    }

    public QSEvent openPanelEvent() {
        return QSEvent.QS_PANEL_EXPANDED;
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        Runnable runnable;
        if ((i != 262144 && i != 524288) || (runnable = this.mCollapseExpandAction) == null) {
            return super.performAccessibilityAction(i, bundle);
        }
        runnable.run();
        return true;
    }

    public final void setBrightnessView(View view) {
        View view2 = this.mBrightnessView;
        if (view2 != null) {
            removeView(view2);
            this.mChildrenLayoutTop.remove(this.mBrightnessView);
            this.mMovableContentStartIndex--;
        }
        addView(view, 0);
        this.mBrightnessView = view;
        setBrightnessViewMargin();
        this.mMovableContentStartIndex++;
    }

    public final void setBrightnessViewMargin() {
        View view = this.mBrightnessView;
        if (view != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.rounded_slider_boundary_offset);
            marginLayoutParams.topMargin = this.mContext.getResources().getDimensionPixelSize(R.dimen.qs_brightness_margin_top) - dimensionPixelSize;
            marginLayoutParams.bottomMargin = this.mContext.getResources().getDimensionPixelSize(R.dimen.qs_brightness_margin_bottom) - dimensionPixelSize;
            this.mBrightnessView.setLayoutParams(marginLayoutParams);
        }
    }

    public final void setColumnRowLayout(boolean z) {
        this.mTileLayout.setMinRows(z ? 2 : 1);
        this.mTileLayout.setMaxColumns(z ? 2 : 4);
        LinearLayout linearLayout = z ? this.mHorizontalContentContainer : this;
        Object obj = this.mTileLayout;
        if (obj != null && ((View) obj).getParent() != linearLayout) {
            Object obj2 = this.mTileLayout;
            int i = linearLayout == this ? this.mMovableContentStartIndex : 0;
            switchToParent((View) obj2, linearLayout, i, getDumpableTag());
            int i2 = i + 1;
            View view = this.mFooter;
            if (view != null) {
                switchToParent(view, linearLayout, i2, getDumpableTag());
            }
        }
        LinearLayout linearLayout2 = this.mHorizontalLinearLayout;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(z ? 0 : 8);
        }
    }

    public void setHorizontalContentContainerClipping() {
        LinearLayout linearLayout = this.mHorizontalContentContainer;
        if (linearLayout != null) {
            linearLayout.setClipChildren(true);
            this.mHorizontalContentContainer.setClipToPadding(false);
            LinearLayout linearLayout2 = this.mHorizontalContentContainer;
            QSPanel$$ExternalSyntheticLambda1 qSPanel$$ExternalSyntheticLambda1 = new QSPanel$$ExternalSyntheticLambda1();
            qSPanel$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            linearLayout2.addOnLayoutChangeListener(qSPanel$$ExternalSyntheticLambda1);
            Rect rect = this.mClippingRect;
            rect.left = 0;
            rect.top = -1000;
            this.mHorizontalContentContainer.setClipBounds(rect);
        }
    }

    public final void updateMediaHostContentMargins(ViewGroup viewGroup) {
        if (this.mUsingMediaPlayer) {
            int i = this.mUsingHorizontalLayout ? this.mContentMarginEnd : 0;
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) viewGroup.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.setMarginStart(0);
                layoutParams.setMarginEnd(i);
                viewGroup.setLayoutParams(layoutParams);
            }
        }
    }

    public void updatePadding() {
        Resources resources = this.mContext.getResources();
        setPaddingRelative(getPaddingStart(), resources.getDimensionPixelSize(R.dimen.qs_panel_padding_top), getPaddingEnd(), resources.getDimensionPixelSize(R.dimen.qs_panel_padding_bottom));
    }

    public final void updatePageIndicator() {
        PageIndicator pageIndicator;
        if (!(this.mTileLayout instanceof PagedTileLayout) || (pageIndicator = this.mFooterPageIndicator) == null) {
            return;
        }
        pageIndicator.setVisibility(8);
        PagedTileLayout pagedTileLayout = (PagedTileLayout) this.mTileLayout;
        PageIndicator pageIndicator2 = this.mFooterPageIndicator;
        pagedTileLayout.mPageIndicator = pageIndicator2;
        pageIndicator2.setNumPages(pagedTileLayout.mPages.size());
        pagedTileLayout.mPageIndicator.setLocation(pagedTileLayout.mPageIndicatorPosition);
        PageIndicator pageIndicator3 = pagedTileLayout.mPageIndicator;
        PagedTileLayout$$ExternalSyntheticLambda1 pagedTileLayout$$ExternalSyntheticLambda1 = new PagedTileLayout$$ExternalSyntheticLambda1();
        pagedTileLayout$$ExternalSyntheticLambda1.f$0 = pagedTileLayout;
        VarHandle.storeStoreFence();
        pageIndicator3.mPageScrollActionListener = pagedTileLayout$$ExternalSyntheticLambda1;
    }

    public final void updateResources() {
        updatePadding();
        updatePageIndicator();
        setBrightnessViewMargin();
        QSTileLayout qSTileLayout = this.mTileLayout;
        if (qSTileLayout != null) {
            qSTileLayout.updateResources();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004c A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void updateViewPositions() {
        /*
            r9 = this;
            com.android.systemui.qs.QSPanel$QSTileLayout r0 = r9.mTileLayout
            int r0 = r0.getTilesHeight()
            com.android.systemui.qs.QSPanel$QSTileLayout r1 = r9.mTileLayout
            int r1 = r1.getHeight()
            int r0 = r0 - r1
            r1 = 0
            r2 = r1
            r3 = r2
        L10:
            int r4 = r9.getChildCount()
            if (r2 >= r4) goto L4f
            android.view.View r4 = r9.getChildAt(r2)
            if (r3 == 0) goto L47
            com.android.systemui.util.animation.UniqueObjectHostView r5 = r9.mMediaHostView
            if (r4 != r5) goto L26
            boolean r5 = r9.mShouldMoveMediaOnExpansion
            if (r5 != 0) goto L26
            r5 = r1
            goto L27
        L26:
            r5 = r0
        L27:
            android.util.ArrayMap r6 = r9.mChildrenLayoutTop
            java.lang.Object r6 = r6.get(r4)
            java.lang.Integer r6 = (java.lang.Integer) r6
            if (r6 != 0) goto L32
            goto L4c
        L32:
            int r6 = r6.intValue()
            int r7 = r4.getLeft()
            int r6 = r6 + r5
            int r5 = r4.getRight()
            int r8 = r4.getHeight()
            int r8 = r8 + r6
            r4.setLeftTopRightBottom(r7, r6, r5, r8)
        L47:
            com.android.systemui.qs.QSPanel$QSTileLayout r5 = r9.mTileLayout
            if (r4 != r5) goto L4c
            r3 = 1
        L4c:
            int r2 = r2 + 1
            goto L10
        L4f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.QSPanel.updateViewPositions():void");
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface QSTileLayout {
        void addTile(QSPanelControllerBase.TileRecord tileRecord);

        int getHeight();

        int getNumVisibleTiles();

        int getTilesHeight();

        void removeTile(QSPanelControllerBase.TileRecord tileRecord);

        void setListening(boolean z, UiEventLogger uiEventLogger);

        boolean setMaxColumns(int i);

        boolean setMinRows(int i);

        void setSquishinessFraction(float f);

        boolean updateResources();

        default void restoreInstanceState(Bundle bundle) {
        }

        default void saveInstanceState(Bundle bundle) {
        }

        default void setLogger(QSLogger qSLogger) {
        }

        default void setExpansion(float f, float f2) {
        }
    }
}
