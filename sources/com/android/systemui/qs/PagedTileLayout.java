package com.android.systemui.qs;

import android.animation.AnimatorSet;
import android.app.ActivityManager;
import android.content.Context;
import android.content.res.Configuration;
import android.database.DataSetObservable;
import android.database.DataSetObserver;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EdgeEffect;
import android.widget.Scroller;
import androidx.core.view.ViewCompat;
import androidx.viewpager.widget.ViewPager;
import com.android.internal.logging.UiEventLogger;
import com.android.keyguard.logging.KeyguardUpdateMonitorLogger$$ExternalSyntheticLambda6;
import com.android.systemui.log.ConstantStringsLoggerImpl;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.qs.QSPanel;
import com.android.systemui.qs.QSPanelControllerBase;
import com.android.systemui.qs.logging.QSLogger;
import com.android.systemui.qs.logging.QSLogger$$ExternalSyntheticLambda0;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class PagedTileLayout extends ViewPager implements QSPanel.QSTileLayout {
    public static final PagedTileLayout$$ExternalSyntheticLambda0 SCROLL_CUBIC = new PagedTileLayout$$ExternalSyntheticLambda0();
    public final AnonymousClass3 mAdapter;
    public AnimatorSet mBounceAnimatorSet;
    public boolean mDistributeTiles;
    public int mExcessHeight;
    public int mLastExcessHeight;
    public float mLastExpansion;
    public int mLastMaxHeight;
    public int mLayoutDirection;
    public int mLayoutOrientation;
    public boolean mListening;
    public QSLogger mLogger;
    public int mMaxColumns;
    public int mMinRows;
    public final AnonymousClass2 mOnPageChangeListener;
    public PageIndicator mPageIndicator;
    public float mPageIndicatorPosition;
    public QSAnimator mPageListener;
    public int mPageToRestore;
    public final ArrayList mPages;
    public final boolean mRunningInTestHarness;
    Scroller mScroller;
    public final ArrayList mTiles;
    public final UiEventLogger mUiEventLogger;

    /* JADX INFO: renamed from: com.android.systemui.qs.PagedTileLayout$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 {
        public int mCurrentScrollState;
        public boolean mIsScrollJankTraceBegin;
        public /* synthetic */ PagedTileLayout this$0;
    }

    /* JADX INFO: renamed from: com.android.systemui.qs.PagedTileLayout$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 {
        public DataSetObservable mObservable;
        public DataSetObserver mViewPagerObserver;
        public /* synthetic */ PagedTileLayout this$0;

        public final void destroyItem(ViewPager viewPager, int i, Object obj) {
            PagedTileLayout pagedTileLayout = this.this$0;
            pagedTileLayout.mLogger.d(Integer.valueOf(i), "Destantiating page at");
            viewPager.removeView((View) obj);
            pagedTileLayout.updateListening();
        }

        public final int getCount() {
            return this.this$0.mPages.size();
        }
    }

    public PagedTileLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mItems = new ArrayList();
        this.mTempItem = new ViewPager.ItemInfo();
        this.mTempRect = new Rect();
        this.mRestoredCurItem = -1;
        this.mFirstOffset = -3.4028235E38f;
        this.mLastOffset = Float.MAX_VALUE;
        this.mOffscreenPageLimit = 1;
        this.mDragInGutterEnabled = true;
        this.mActivePointerId = -1;
        this.mFirstLayout = true;
        ViewPager.AnonymousClass3 anonymousClass3 = new ViewPager.AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        this.mEndScrollRunnable = anonymousClass3;
        this.mScrollState = 0;
        setWillNotDraw(false);
        setDescendantFocusability(LineageHardwareManager.FEATURE_PICTURE_ADJUSTMENT);
        setFocusable(true);
        super.mScroller = new Scroller(context, ViewPager.sInterpolator);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f = context.getResources().getDisplayMetrics().density;
        this.mTouchSlop = viewConfiguration.getScaledPagingTouchSlop();
        this.mMinimumVelocity = (int) (400.0f * f);
        this.mMaximumVelocity = viewConfiguration.getScaledMaximumFlingVelocity();
        this.mLeftEdge = new EdgeEffect(context);
        this.mRightEdge = new EdgeEffect(context);
        this.mFlingDistance = (int) (25.0f * f);
        this.mCloseEnough = (int) (2.0f * f);
        this.mDefaultGutterSize = (int) (f * 16.0f);
        ViewCompat.setAccessibilityDelegate(this, new ViewPager.MyAccessibilityDelegate(this));
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
        ViewPager.AnonymousClass4 anonymousClass4 = new ViewPager.AnonymousClass4();
        anonymousClass4.this$0 = this;
        anonymousClass4.mTempRect = new Rect();
        VarHandle.storeStoreFence();
        ViewCompat.Api21Impl.setOnApplyWindowInsetsListener(this, anonymousClass4);
        this.mTiles = new ArrayList();
        this.mPages = new ArrayList();
        this.mDistributeTiles = false;
        this.mPageToRestore = -1;
        this.mUiEventLogger = QSEvents.qsUiEventsLogger;
        this.mMinRows = 1;
        this.mMaxColumns = 100;
        this.mRunningInTestHarness = ActivityManager.isRunningInTestHarness();
        this.mLastMaxHeight = -1;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        anonymousClass2.mCurrentScrollState = 0;
        anonymousClass2.mIsScrollJankTraceBegin = false;
        VarHandle.storeStoreFence();
        this.mOnPageChangeListener = anonymousClass2;
        AnonymousClass3 anonymousClass32 = new AnonymousClass3();
        anonymousClass32.this$0 = this;
        anonymousClass32.mObservable = new DataSetObservable();
        VarHandle.storeStoreFence();
        this.mAdapter = anonymousClass32;
        this.mScroller = new Scroller(context, SCROLL_CUBIC);
        setAdapter(anonymousClass32);
        super.mOnPageChangeListener = anonymousClass2;
        setCurrentItem(0, false);
        this.mLayoutOrientation = getResources().getConfiguration().orientation;
        this.mLayoutDirection = getLayoutDirection();
    }

    @Override // com.android.systemui.qs.QSPanel.QSTileLayout
    public final void addTile(QSPanelControllerBase.TileRecord tileRecord) {
        this.mTiles.add(tileRecord);
        forceTilesRedistribution("adding new tile");
        requestLayout();
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public final void computeScroll() {
        if (!this.mScroller.isFinished() && this.mScroller.computeScrollOffset()) {
            if (!this.mFakeDragging) {
                beginFakeDrag();
            }
            try {
                super.fakeDragBy(getScrollX() - this.mScroller.getCurrX());
                postInvalidateOnAnimation();
            } catch (NullPointerException e) {
                LogBuffer logBuffer = this.mLogger.buffer;
                LogLevel logLevel = LogLevel.ERROR;
                KeyguardUpdateMonitorLogger$$ExternalSyntheticLambda6 keyguardUpdateMonitorLogger$$ExternalSyntheticLambda6 = new KeyguardUpdateMonitorLogger$$ExternalSyntheticLambda6();
                keyguardUpdateMonitorLogger$$ExternalSyntheticLambda6.f$0 = "FakeDragBy called before begin";
                VarHandle.storeStoreFence();
                logBuffer.commit(logBuffer.obtain("QSLog", logLevel, keyguardUpdateMonitorLogger$$ExternalSyntheticLambda6, e));
                int size = this.mPages.size() - 1;
                PagedTileLayout$$ExternalSyntheticLambda2 pagedTileLayout$$ExternalSyntheticLambda2 = new PagedTileLayout$$ExternalSyntheticLambda2();
                pagedTileLayout$$ExternalSyntheticLambda2.f$0 = this;
                pagedTileLayout$$ExternalSyntheticLambda2.f$1 = size;
                VarHandle.storeStoreFence();
                post(pagedTileLayout$$ExternalSyntheticLambda2);
            }
        } else if (this.mFakeDragging) {
            endFakeDrag();
            AnimatorSet animatorSet = this.mBounceAnimatorSet;
            if (animatorSet != null) {
                animatorSet.start();
            }
            setOffscreenPageLimit(1);
        }
        super.computeScroll();
    }

    public final TileLayout createTileLayout() {
        TileLayout tileLayout = (TileLayout) LayoutInflater.from(getContext()).inflate(R.layout.qs_paged_page, (ViewGroup) this, false);
        tileLayout.setMinRows(this.mMinRows);
        tileLayout.setMaxColumns(this.mMaxColumns);
        tileLayout.setSelected(false);
        tileLayout.setSquishinessFraction(this.mPages.isEmpty() ? 1.0f : ((TileLayout) this.mPages.get(0)).mSquishinessFraction);
        return tileLayout;
    }

    @Override // androidx.viewpager.widget.ViewPager
    public final void endFakeDrag() {
        try {
            super.endFakeDrag();
        } catch (NullPointerException e) {
            LogBuffer logBuffer = this.mLogger.buffer;
            LogLevel logLevel = LogLevel.ERROR;
            KeyguardUpdateMonitorLogger$$ExternalSyntheticLambda6 keyguardUpdateMonitorLogger$$ExternalSyntheticLambda6 = new KeyguardUpdateMonitorLogger$$ExternalSyntheticLambda6();
            keyguardUpdateMonitorLogger$$ExternalSyntheticLambda6.f$0 = "endFakeDrag called without velocityTracker";
            VarHandle.storeStoreFence();
            logBuffer.commit(logBuffer.obtain("QSLog", logLevel, keyguardUpdateMonitorLogger$$ExternalSyntheticLambda6, e));
        }
    }

    public final void forceTilesRedistribution(String str) {
        this.mLogger.d(str, "forcing tile redistribution across pages, reason");
        this.mDistributeTiles = true;
    }

    public final int getDeltaXForPageScrolling(int i) {
        if (i == 0 && this.mCurItem != 0) {
            return -getWidth();
        }
        if (i != 1 || this.mCurItem == this.mPages.size() - 1) {
            return 0;
        }
        return getWidth();
    }

    public final int getNumPages() {
        int size = this.mTiles.size();
        TileLayout tileLayout = (TileLayout) this.mPages.get(0);
        int iMax = Math.max(size / Math.max(tileLayout.mColumns * tileLayout.mRows, 1), 1);
        TileLayout tileLayout2 = (TileLayout) this.mPages.get(0);
        return size > Math.max(tileLayout2.mColumns * tileLayout2.mRows, 1) * iMax ? iMax + 1 : iMax;
    }

    @Override // com.android.systemui.qs.QSPanel.QSTileLayout
    public final int getNumVisibleTiles() {
        if (this.mPages.size() == 0) {
            return 0;
        }
        ArrayList arrayList = this.mPages;
        boolean zIsLayoutRtl = isLayoutRtl();
        int size = this.mCurItem;
        if (zIsLayoutRtl) {
            size = (this.mPages.size() - 1) - size;
        }
        return ((TileLayout) arrayList.get(size)).mRecords.size();
    }

    @Override // com.android.systemui.qs.QSPanel.QSTileLayout
    public final int getTilesHeight() {
        TileLayout tileLayout = (TileLayout) this.mPages.get(0);
        if (tileLayout == null) {
            return 0;
        }
        return tileLayout.getTilesHeight();
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        int size = this.mPages.size();
        for (int i = 0; i < size; i++) {
            View view = (View) this.mPages.get(i);
            if (view.getParent() == null) {
                view.dispatchConfigurationChanged(configuration);
            }
        }
        int i2 = this.mLayoutOrientation;
        int i3 = configuration.orientation;
        if (i2 == i3) {
            this.mLogger.d(configuration, "Orientation didn't change, tiles might be not redistributed, new config");
            return;
        }
        this.mLayoutOrientation = i3;
        forceTilesRedistribution("orientation changed to " + this.mLayoutOrientation);
        setCurrentItem(0, false);
        this.mPageToRestore = 0;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.mPages.add(createTileLayout());
        AnonymousClass3 anonymousClass3 = this.mAdapter;
        synchronized (anonymousClass3) {
            try {
                DataSetObserver dataSetObserver = anonymousClass3.mViewPagerObserver;
                if (dataSetObserver != null) {
                    dataSetObserver.onChanged();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        anonymousClass3.mObservable.notifyChanged();
    }

    @Override // android.view.View
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float f;
        float axisValue;
        if ((motionEvent.getSource() & 2) != 0 && motionEvent.getAction() == 8) {
            if ((motionEvent.getMetaState() & 1) != 0) {
                axisValue = motionEvent.getAxisValue(9);
                f = 0.0f;
            } else {
                f = -motionEvent.getAxisValue(9);
                axisValue = motionEvent.getAxisValue(10);
            }
            if (axisValue != 0.0f || f != 0.0f) {
                int i = 0;
                if (!isLayoutRtl() ? axisValue > 0.0f || f > 0.0f : axisValue < 0.0f || f < 0.0f) {
                    i = 1;
                }
                if (this.mScroller.isFinished()) {
                    scrollByX(getDeltaXForPageScrolling(i), 300);
                }
                return true;
            }
        }
        return super.onGenericMotionEvent(motionEvent);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        AnonymousClass3 anonymousClass3 = this.mAdapter;
        if (anonymousClass3 == null || anonymousClass3.getCount() <= 0) {
            return;
        }
        accessibilityEvent.setItemCount(this.mAdapter.getCount());
        boolean zIsLayoutRtl = isLayoutRtl();
        int size = this.mCurItem;
        if (zIsLayoutRtl) {
            size = (this.mPages.size() - 1) - size;
        }
        accessibilityEvent.setFromIndex(size);
        boolean zIsLayoutRtl2 = isLayoutRtl();
        int size2 = this.mCurItem;
        if (zIsLayoutRtl2) {
            size2 = (this.mPages.size() - 1) - size2;
        }
        accessibilityEvent.setToIndex(size2);
    }

    public final void onInitializeAccessibilityNodeInfoInternal(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfoInternal(accessibilityNodeInfo);
        if (this.mCurItem != 0) {
            accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT);
        }
        if (this.mCurItem != this.mPages.size() - 1) {
            accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (((TileLayout) this.mPages.get(0)).getParent() == null) {
            ((TileLayout) this.mPages.get(0)).layout(i, i2, i3, i4);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = this.mTiles.size();
        if (this.mDistributeTiles || this.mLastMaxHeight != View.MeasureSpec.getSize(i2) || this.mLastExcessHeight != this.mExcessHeight) {
            this.mLastMaxHeight = View.MeasureSpec.getSize(i2);
            this.mLastExcessHeight = this.mExcessHeight;
            if (((TileLayout) this.mPages.get(0)).updateMaxRows(size) || this.mDistributeTiles) {
                this.mDistributeTiles = false;
                int numPages = getNumPages();
                int size2 = this.mPages.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    ((TileLayout) this.mPages.get(i3)).removeAllViews();
                }
                PageIndicator pageIndicator = this.mPageIndicator;
                if (pageIndicator != null) {
                    pageIndicator.setNumPages(numPages);
                }
                if (size2 != numPages) {
                    while (this.mPages.size() < numPages) {
                        ConstantStringsLoggerImpl constantStringsLoggerImpl = this.mLogger.$$delegate_0;
                        constantStringsLoggerImpl.buffer.log(constantStringsLoggerImpl.tag, LogLevel.DEBUG, "Adding new page", null);
                        this.mPages.add(createTileLayout());
                    }
                    while (this.mPages.size() > numPages) {
                        ConstantStringsLoggerImpl constantStringsLoggerImpl2 = this.mLogger.$$delegate_0;
                        constantStringsLoggerImpl2.buffer.log(constantStringsLoggerImpl2.tag, LogLevel.DEBUG, "Removing page", null);
                        ArrayList arrayList = this.mPages;
                        arrayList.remove(arrayList.size() - 1);
                    }
                    setAdapter(this.mAdapter);
                    AnonymousClass3 anonymousClass3 = this.mAdapter;
                    synchronized (anonymousClass3) {
                        try {
                            DataSetObserver dataSetObserver = anonymousClass3.mViewPagerObserver;
                            if (dataSetObserver != null) {
                                dataSetObserver.onChanged();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    anonymousClass3.mObservable.notifyChanged();
                    int i4 = this.mPageToRestore;
                    if (i4 != -1) {
                        setCurrentItem(i4, false);
                        this.mPageToRestore = -1;
                    }
                }
                TileLayout tileLayout = (TileLayout) this.mPages.get(0);
                int iMax = Math.max(tileLayout.mColumns * tileLayout.mRows, 1);
                int size3 = this.mTiles.size();
                LogBuffer logBuffer = this.mLogger.buffer;
                LogMessage logMessageObtain = logBuffer.obtain("QSLog", LogLevel.DEBUG, new QSLogger$$ExternalSyntheticLambda0(12), null);
                LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
                logMessageImpl.int1 = iMax;
                logMessageImpl.int2 = size3;
                logBuffer.commit(logMessageObtain);
                int i5 = 0;
                for (int i6 = 0; i6 < size3; i6++) {
                    QSPanelControllerBase.TileRecord tileRecord = (QSPanelControllerBase.TileRecord) this.mTiles.get(i6);
                    if (((TileLayout) this.mPages.get(i5)).mRecords.size() == iMax) {
                        i5++;
                    }
                    QSLogger qSLogger = this.mLogger;
                    String simpleName = tileRecord.tile.getClass().getSimpleName();
                    LogBuffer logBuffer2 = qSLogger.buffer;
                    LogMessage logMessageObtain2 = logBuffer2.obtain("QSLog", LogLevel.DEBUG, new QSLogger$$ExternalSyntheticLambda0(1), null);
                    LogMessageImpl logMessageImpl2 = (LogMessageImpl) logMessageObtain2;
                    logMessageImpl2.str1 = simpleName;
                    logMessageImpl2.int1 = i5;
                    logBuffer2.commit(logMessageObtain2);
                    ((TileLayout) this.mPages.get(i5)).addTile(tileRecord);
                }
            }
            int i7 = ((TileLayout) this.mPages.get(0)).mRows;
            for (int i8 = 0; i8 < this.mPages.size(); i8++) {
                ((TileLayout) this.mPages.get(i8)).mRows = i7;
            }
        }
        super.onMeasure(i, i2);
        int childCount = getChildCount();
        int i9 = 0;
        for (int i10 = 0; i10 < childCount; i10++) {
            int measuredHeight = getChildAt(i10).getMeasuredHeight();
            if (measuredHeight > i9) {
                i9 = measuredHeight;
            }
        }
        if (((TileLayout) this.mPages.get(0)).getParent() == null) {
            ((TileLayout) this.mPages.get(0)).measure(i, i2);
            int measuredHeight2 = ((TileLayout) this.mPages.get(0)).getMeasuredHeight();
            if (measuredHeight2 > i9) {
                i9 = measuredHeight2;
            }
        }
        setMeasuredDimension(getMeasuredWidth(), getPaddingBottom() + i9);
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
        boolean z = this.mLayoutDirection == 1;
        int size = this.mCurItem;
        if (z) {
            size = (this.mPages.size() - 1) - size;
        }
        super.onRtlPropertiesChanged(i);
        if (this.mLayoutDirection != i) {
            this.mLayoutDirection = i;
            setAdapter(this.mAdapter);
            setCurrentItem(size, false);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x001e, code lost:
    
        r5 = 4096;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean performAccessibilityAction(int r5, android.os.Bundle r6) {
        /*
            r4 = this;
            android.view.accessibility.AccessibilityNodeInfo$AccessibilityAction r0 = android.view.accessibility.AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT
            int r0 = r0.getId()
            android.view.accessibility.AccessibilityNodeInfo$AccessibilityAction r1 = android.view.accessibility.AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT
            int r1 = r1.getId()
            r2 = 4096(0x1000, float:5.74E-42)
            r3 = 8192(0x2000, float:1.148E-41)
            if (r5 == r0) goto L14
            if (r5 != r1) goto L23
        L14:
            boolean r1 = r4.isLayoutRtl()
            if (r1 != 0) goto L20
            if (r5 != r0) goto L1e
        L1c:
            r5 = r3
            goto L23
        L1e:
            r5 = r2
            goto L23
        L20:
            if (r5 != r0) goto L1c
            goto L1e
        L23:
            boolean r6 = super.performAccessibilityAction(r5, r6)
            if (r6 == 0) goto L30
            if (r5 == r3) goto L2d
            if (r5 != r2) goto L30
        L2d:
            r4.requestAccessibilityFocus()
        L30:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.PagedTileLayout.performAccessibilityAction(int, android.os.Bundle):boolean");
    }

    @Override // com.android.systemui.qs.QSPanel.QSTileLayout
    public final void removeTile(QSPanelControllerBase.TileRecord tileRecord) {
        if (this.mTiles.remove(tileRecord)) {
            forceTilesRedistribution("removing tile");
            requestLayout();
        }
    }

    @Override // com.android.systemui.qs.QSPanel.QSTileLayout
    public final void restoreInstanceState(Bundle bundle) {
        this.mPageToRestore = bundle.getInt("current_page", -1);
    }

    @Override // com.android.systemui.qs.QSPanel.QSTileLayout
    public final void saveInstanceState(Bundle bundle) {
        int size = this.mPageToRestore;
        if (size == -1) {
            boolean zIsLayoutRtl = isLayoutRtl();
            int i = this.mCurItem;
            size = zIsLayoutRtl ? (this.mPages.size() - 1) - i : i;
        }
        bundle.putInt("current_page", size);
    }

    public final void scrollByX(int i, int i2) {
        if (i != 0) {
            this.mScroller.startScroll(getScrollX(), getScrollY(), i, 0, i2);
            postInvalidateOnAnimation();
        }
    }

    @Override // androidx.viewpager.widget.ViewPager
    public final void setCurrentItem(int i, boolean z) {
        if (isLayoutRtl()) {
            i = (this.mPages.size() - 1) - i;
        }
        this.mPopulatePending = false;
        setCurrentItemInternal(i, 0, z, false);
    }

    @Override // com.android.systemui.qs.QSPanel.QSTileLayout
    public final void setExpansion(float f, float f2) {
        this.mLastExpansion = f;
        updateSelected();
    }

    @Override // com.android.systemui.qs.QSPanel.QSTileLayout
    public final void setListening(boolean z, UiEventLogger uiEventLogger) {
        if (this.mListening == z) {
            return;
        }
        this.mListening = z;
        updateListening();
    }

    @Override // com.android.systemui.qs.QSPanel.QSTileLayout
    public final void setLogger(QSLogger qSLogger) {
        this.mLogger = qSLogger;
    }

    @Override // com.android.systemui.qs.QSPanel.QSTileLayout
    public final boolean setMaxColumns(int i) {
        this.mMaxColumns = i;
        boolean z = false;
        for (int i2 = 0; i2 < this.mPages.size(); i2++) {
            TileLayout tileLayout = (TileLayout) this.mPages.get(i2);
            tileLayout.mMaxColumns = i;
            if (tileLayout.updateColumns()) {
                forceTilesRedistribution("maxColumns in pages changed");
                z = true;
            }
        }
        return z;
    }

    @Override // com.android.systemui.qs.QSPanel.QSTileLayout
    public final boolean setMinRows(int i) {
        this.mMinRows = i;
        boolean z = false;
        for (int i2 = 0; i2 < this.mPages.size(); i2++) {
            if (((TileLayout) this.mPages.get(i2)).setMinRows(i)) {
                forceTilesRedistribution("minRows changed in page");
                z = true;
            }
        }
        return z;
    }

    @Override // com.android.systemui.qs.QSPanel.QSTileLayout
    public final void setSquishinessFraction(float f) {
        int size = this.mPages.size();
        for (int i = 0; i < size; i++) {
            ((TileLayout) this.mPages.get(i)).setSquishinessFraction(f);
        }
    }

    public final void updateListening() {
        ArrayList arrayList = this.mPages;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            TileLayout tileLayout = (TileLayout) obj;
            tileLayout.setListening(tileLayout.getParent() != null && this.mListening, null);
        }
    }

    @Override // com.android.systemui.qs.QSPanel.QSTileLayout
    public final boolean updateResources() {
        boolean zUpdateResources = false;
        for (int i = 0; i < this.mPages.size(); i++) {
            zUpdateResources |= ((TileLayout) this.mPages.get(i)).updateResources();
        }
        if (zUpdateResources) {
            forceTilesRedistribution("resources in pages changed");
            requestLayout();
            return zUpdateResources;
        }
        ConstantStringsLoggerImpl constantStringsLoggerImpl = this.mLogger.$$delegate_0;
        constantStringsLoggerImpl.buffer.log(constantStringsLoggerImpl.tag, LogLevel.DEBUG, "resource in pages didn't change, tiles might be not redistributed", null);
        return zUpdateResources;
    }

    public final void updateSelected() {
        float f = this.mLastExpansion;
        if (f <= 0.0f || f >= 1.0f) {
            boolean z = f == 1.0f;
            setImportantForAccessibility(4);
            boolean zIsLayoutRtl = isLayoutRtl();
            int size = this.mCurItem;
            if (zIsLayoutRtl) {
                size = (this.mPages.size() - 1) - size;
            }
            int i = 0;
            while (i < this.mPages.size()) {
                TileLayout tileLayout = (TileLayout) this.mPages.get(i);
                tileLayout.setSelected(i == size ? z : false);
                if (tileLayout.isSelected()) {
                    for (int i2 = 0; i2 < tileLayout.mRecords.size(); i2++) {
                        QSTile qSTile = ((QSPanelControllerBase.TileRecord) tileLayout.mRecords.get(i2)).tile;
                        this.mUiEventLogger.logWithInstanceId(QSEvent.QS_TILE_VISIBLE, 0, qSTile.getMetricsSpec(), qSTile.getInstanceId());
                    }
                }
                i++;
            }
            setImportantForAccessibility(0);
        }
    }
}
