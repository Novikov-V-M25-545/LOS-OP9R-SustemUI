package androidx.leanback.widget;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.FocusFinder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.leanback.widget.ItemAlignment;
import androidx.leanback.widget.WindowAlignment;
import androidx.recyclerview.widget.GapWorker;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.OrientationHelper$1;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class GridLayoutManager extends RecyclerView.LayoutManager {
    public static final Rect sTempRect = null;
    public static final int[] sTwoInts;
    public final ViewsStateBundle mChildrenStates;
    public GridLinearSmoothScroller mCurrentSmoothScroller;
    public int mFixedRowSizeSecondary;
    public Grid mGrid;
    public final ItemAlignment mItemAlignment;
    public int mNumRows;
    public RecyclerView.Recycler mRecycler;
    public final AnonymousClass1 mRequestLayoutRunnable;
    public int mSaveContextLevel;
    public int mScrollOffsetSecondary;
    public RecyclerView.State mState;
    public final WindowAlignment mWindowAlignment;
    public final OrientationHelper$1 mOrientationHelper = new OrientationHelper$1(this, 0);
    public final SparseIntArray mPositionToRowInPostLayout = new SparseIntArray();
    public int mFlag = 221696;
    public int mFocusPosition = -1;
    public int mFocusPositionOffset = 0;
    public final int mNumRowsRequested = 1;

    /* JADX INFO: renamed from: androidx.leanback.widget.GridLayoutManager$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ GridLayoutManager this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.requestLayout();
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class GridLinearSmoothScroller extends LinearSmoothScroller {
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class LayoutParams extends RecyclerView.LayoutParams {
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SavedState implements Parcelable {
        public static final Parcelable.Creator CREATOR = new AnonymousClass1();
        public Bundle mChildStates;
        public int mIndex;

        /* JADX INFO: renamed from: androidx.leanback.widget.GridLayoutManager$SavedState$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass1 implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                SavedState savedState = new SavedState();
                savedState.mChildStates = Bundle.EMPTY;
                savedState.mIndex = parcel.readInt();
                savedState.mChildStates = parcel.readBundle(GridLayoutManager.class.getClassLoader());
                return savedState;
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i) {
                return new SavedState[i];
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.mIndex);
            parcel.writeBundle(this.mChildStates);
        }
    }

    static {
        new Rect();
        sTwoInts = new int[2];
    }

    public GridLayoutManager() {
        WindowAlignment windowAlignment = new WindowAlignment();
        WindowAlignment.Axis axis = new WindowAlignment.Axis();
        windowAlignment.vertical = axis;
        WindowAlignment.Axis axis2 = new WindowAlignment.Axis();
        windowAlignment.horizontal = axis2;
        windowAlignment.mMainAxis = axis2;
        windowAlignment.mSecondAxis = axis;
        VarHandle.storeStoreFence();
        this.mWindowAlignment = windowAlignment;
        ItemAlignment itemAlignment = new ItemAlignment();
        itemAlignment.vertical = new ItemAlignment.Axis(1);
        itemAlignment.horizontal = new ItemAlignment.Axis(0);
        VarHandle.storeStoreFence();
        this.mItemAlignment = itemAlignment;
        this.mChildrenStates = new ViewsStateBundle();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mRequestLayoutRunnable = anonymousClass1;
        if (this.mItemPrefetchEnabled) {
            this.mItemPrefetchEnabled = false;
            this.mPrefetchMaxCountObserved = 0;
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                recyclerView.mRecycler.updateViewCacheSize();
            }
        }
    }

    public static int getAdapterPositionByView(View view) {
        LayoutParams layoutParams;
        if (view == null || (layoutParams = (LayoutParams) view.getLayoutParams()) == null || layoutParams.mViewHolder.isRemoved()) {
            return -1;
        }
        return layoutParams.mViewHolder.getAbsoluteAdapterPosition();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean canScrollHorizontally() {
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean canScrollVertically() {
        return this.mNumRows > 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean checkLayoutParams(RecyclerView.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void collectAdjacentPrefetchPositions(int i, int i2, RecyclerView.State state, GapWorker.LayoutPrefetchRegistryImpl layoutPrefetchRegistryImpl) {
        try {
            saveContext(null, state);
            if (getChildCount() != 0 && i != 0) {
                this.mGrid.collectAdjacentPrefetchPositions(0, i, layoutPrefetchRegistryImpl);
            }
        } finally {
            leaveContext();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void collectInitialPrefetchPositions(int i, GapWorker.LayoutPrefetchRegistryImpl layoutPrefetchRegistryImpl) {
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final RecyclerView.LayoutParams generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new LayoutParams(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int getDecoratedBottom(View view) {
        int decoratedBottom = super.getDecoratedBottom(view);
        ((LayoutParams) view.getLayoutParams()).getClass();
        return decoratedBottom + 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void getDecoratedBoundsWithMargins(Rect rect, View view) {
        super.getDecoratedBoundsWithMargins(rect, view);
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int i = rect.left;
        layoutParams.getClass();
        rect.left = i + 0;
        rect.top += 0;
        rect.right += 0;
        rect.bottom += 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int getDecoratedLeft(View view) {
        int decoratedLeft = super.getDecoratedLeft(view);
        ((LayoutParams) view.getLayoutParams()).getClass();
        return decoratedLeft + 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int getDecoratedRight(View view) {
        int decoratedRight = super.getDecoratedRight(view);
        ((LayoutParams) view.getLayoutParams()).getClass();
        return decoratedRight + 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int getDecoratedTop(View view) {
        int decoratedTop = super.getDecoratedTop(view);
        ((LayoutParams) view.getLayoutParams()).getClass();
        return decoratedTop + 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int getRowCountForAccessibility(RecyclerView.Recycler recycler, RecyclerView.State state) {
        return super.getRowCountForAccessibility(recycler, state);
    }

    public final void leaveContext() {
        int i = this.mSaveContextLevel - 1;
        this.mSaveContextLevel = i;
        if (i == 0) {
            this.mRecycler = null;
            this.mState = null;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onAdapterChanged(RecyclerView.Adapter adapter) {
        if (adapter != null) {
            this.mGrid = null;
            this.mFlag &= -1025;
            this.mFocusPosition = -1;
            this.mFocusPositionOffset = 0;
            this.mChildrenStates.getClass();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean onAddFocusables(RecyclerView recyclerView, ArrayList arrayList, int i, int i2) {
        if ((this.mFlag & 32768) == 0) {
            if (recyclerView.hasFocus()) {
                recyclerView.findFocus();
                int adapterPositionByView = getAdapterPositionByView(getChildAt(-1));
                View viewFindViewByPosition = adapterPositionByView == -1 ? null : findViewByPosition(adapterPositionByView);
                if (viewFindViewByPosition != null) {
                    viewFindViewByPosition.addFocusables(arrayList, i, i2);
                }
            } else {
                int size = arrayList.size();
                View viewFindViewByPosition2 = findViewByPosition(this.mFocusPosition);
                if (viewFindViewByPosition2 != null) {
                    viewFindViewByPosition2.addFocusables(arrayList, i, i2);
                }
                if (arrayList.size() == size && recyclerView.isFocusable()) {
                    arrayList.add(recyclerView);
                }
            }
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onInitializeAccessibilityNodeInfo(RecyclerView.Recycler recycler, RecyclerView.State state, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        saveContext(recycler, state);
        int itemCount = state.getItemCount();
        int i = this.mFlag;
        boolean z = (262144 & i) != 0;
        if ((i & LineageHardwareManager.FEATURE_TOUCH_HOVERING) == 0) {
            accessibilityNodeInfoCompat.addAction(z ? AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_RIGHT : AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_LEFT);
            accessibilityNodeInfoCompat.setScrollable(true);
        } else if (itemCount > 1) {
            throw null;
        }
        if ((this.mFlag & LineageHardwareManager.FEATURE_AUTO_CONTRAST) == 0) {
            accessibilityNodeInfoCompat.addAction(z ? AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_LEFT : AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_RIGHT);
            accessibilityNodeInfoCompat.setScrollable(true);
        } else if (itemCount > 1) {
            throw null;
        }
        accessibilityNodeInfoCompat.setCollectionInfo(AccessibilityNodeInfoCompat.CollectionInfoCompat.obtain(getRowCountForAccessibility(recycler, state), super.getColumnCountForAccessibility(recycler, state), 0));
        accessibilityNodeInfoCompat.setClassName(GridView.class.getName());
        leaveContext();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onInitializeAccessibilityNodeInfoForItem(RecyclerView.Recycler recycler, RecyclerView.State state, View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        view.getLayoutParams();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final View onInterceptFocusSearch(View view, int i) {
        View viewFindNextFocus;
        if ((this.mFlag & 32768) != 0) {
            return view;
        }
        FocusFinder focusFinder = FocusFinder.getInstance();
        if (i == 2 || i == 1) {
            if (canScrollVertically()) {
                focusFinder.findNextFocus(null, view, i == 2 ? 130 : 33);
            }
            viewFindNextFocus = focusFinder.findNextFocus(null, view, (this.mRecyclerView.getLayoutDirection() == 1) ^ (i == 2) ? 66 : 17);
        } else {
            viewFindNextFocus = focusFinder.findNextFocus(null, view, i);
        }
        viewFindNextFocus.getClass();
        return viewFindNextFocus;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onItemsAdded(int i, int i2) {
        this.mChildrenStates.getClass();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onItemsChanged() {
        this.mFocusPositionOffset = 0;
        this.mChildrenStates.getClass();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onItemsMoved(int i, int i2) {
        int i3;
        int i4 = this.mFocusPosition;
        if (i4 != -1 && (i3 = this.mFocusPositionOffset) != Integer.MIN_VALUE) {
            int i5 = i4 + i3;
            if (i <= i5 && i5 < i + 1) {
                this.mFocusPositionOffset = (i2 - i) + i3;
            } else if (i < i5 && i2 > i5 - 1) {
                this.mFocusPositionOffset = i3 - 1;
            } else if (i > i5 && i2 < i5) {
                this.mFocusPositionOffset = i3 + 1;
            }
        }
        this.mChildrenStates.getClass();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onItemsRemoved(int i, int i2) {
        this.mChildrenStates.getClass();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onItemsUpdated(int i, int i2) {
        int i3 = i2 + i;
        while (i < i3) {
            this.mChildrenStates.getClass();
            i++;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        int i;
        if (this.mNumRows != 0 && state.getItemCount() >= 0) {
            if ((this.mFlag & 64) != 0 && getChildCount() > 0) {
                this.mFlag |= 128;
                return;
            }
            int i2 = this.mFlag;
            if ((i2 & 512) == 0) {
                this.mGrid = null;
                this.mFlag = i2 & (-1025);
                removeAndRecycleAllViews(recycler);
                return;
            }
            this.mFlag = (i2 & (-4)) | 1;
            saveContext(recycler, state);
            if (state.mInPreLayout) {
                if (getChildCount() > 0) {
                    LayoutParams layoutParams = (LayoutParams) getChildAt(0).getLayoutParams();
                    int i3 = this.mGrid.mFirstVisibleIndex;
                    layoutParams.mViewHolder.getLayoutPosition();
                }
                getChildCount();
                this.mFlag &= -4;
                leaveContext();
                return;
            }
            if (state.mRunPredictiveAnimations) {
                this.mPositionToRowInPostLayout.clear();
                if (getChildCount() > 0) {
                    getChildAt(0);
                    throw null;
                }
            }
            int i4 = this.mFocusPosition;
            if (i4 != -1 && (i = this.mFocusPositionOffset) != Integer.MIN_VALUE) {
                this.mFocusPosition = i4 + i;
            }
            this.mFocusPositionOffset = 0;
            findViewByPosition(this.mFocusPosition);
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0044  */
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onMeasure(androidx.recyclerview.widget.RecyclerView.Recycler r5, androidx.recyclerview.widget.RecyclerView.State r6, int r7, int r8) {
        /*
            r4 = this;
            r4.saveContext(r5, r6)
            int r5 = android.view.View.MeasureSpec.getSize(r7)
            int r6 = android.view.View.MeasureSpec.getSize(r8)
            int r7 = android.view.View.MeasureSpec.getMode(r8)
            int r8 = r4.getPaddingTop()
            int r0 = r4.getPaddingBottom()
            int r0 = r0 + r8
            r8 = 1
            int r1 = r4.mNumRowsRequested
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r7 == r2) goto L3b
            if (r7 == 0) goto L2f
            r3 = 1073741824(0x40000000, float:2.0)
            if (r7 != r3) goto L26
            goto L3b
        L26:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "wrong spec"
            r4.<init>(r5)
            throw r4
        L2f:
            int r6 = r6 - r0
            r4.mFixedRowSizeSecondary = r6
            if (r1 != 0) goto L35
            goto L36
        L35:
            r8 = r1
        L36:
            r4.mNumRows = r8
            int r6 = r6 * r8
            int r6 = r6 + r0
            goto L60
        L3b:
            if (r1 != 0) goto L44
            r4.mNumRows = r8
            int r8 = r6 - r0
            r4.mFixedRowSizeSecondary = r8
            goto L55
        L44:
            if (r1 != 0) goto L4e
            r8 = 0
            r4.mFixedRowSizeSecondary = r8
            int r8 = r6 / 0
            r4.mNumRows = r8
            goto L55
        L4e:
            r4.mNumRows = r1
            int r8 = r6 - r0
            int r8 = r8 / r1
            r4.mFixedRowSizeSecondary = r8
        L55:
            if (r7 != r2) goto L60
            int r7 = r4.mFixedRowSizeSecondary
            int r8 = r4.mNumRows
            int r7 = r7 * r8
            int r7 = r7 + r0
            if (r7 >= r6) goto L60
            r6 = r7
        L60:
            androidx.recyclerview.widget.RecyclerView r7 = r4.mRecyclerView
            androidx.recyclerview.widget.RecyclerView.access$500(r7, r5, r6)
            r4.leaveContext()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.leanback.widget.GridLayoutManager.onMeasure(androidx.recyclerview.widget.RecyclerView$Recycler, androidx.recyclerview.widget.RecyclerView$State, int, int):void");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean onRequestChildFocus(RecyclerView recyclerView, View view, View view2) {
        if ((this.mFlag & 32768) == 0 && getAdapterPositionByView(view) != -1) {
            int i = this.mFlag;
            if ((i & 35) == 0 && (i & 64) == 0) {
                int adapterPositionByView = getAdapterPositionByView(view);
                if (view != null && view2 != null) {
                    ((LayoutParams) view.getLayoutParams()).getClass();
                }
                if (adapterPositionByView != this.mFocusPosition) {
                    this.mFocusPosition = adapterPositionByView;
                    this.mFocusPositionOffset = 0;
                    throw null;
                }
                if (view != null) {
                    if (!view.hasFocus()) {
                        throw null;
                    }
                    if ((this.mFlag & LineageHardwareManager.FEATURE_COLOR_BALANCE) != 0) {
                        WindowAlignment windowAlignment = this.mWindowAlignment;
                        WindowAlignment.Axis axis = windowAlignment.mMainAxis;
                        ((LayoutParams) view.getLayoutParams()).getClass();
                        int scroll = axis.getScroll(view.getLeft() + 0 + 0);
                        if (view2 != null) {
                            ((LayoutParams) view.getLayoutParams()).getClass();
                        }
                        ((LayoutParams) view.getLayoutParams()).getClass();
                        int scroll2 = windowAlignment.mSecondAxis.getScroll(view.getTop() + 0 + 0);
                        int[] iArr = sTwoInts;
                        if (scroll == 0 && scroll2 == 0) {
                            iArr[0] = 0;
                            iArr[1] = 0;
                            return true;
                        }
                        iArr[0] = scroll;
                        iArr[1] = scroll2;
                        if ((this.mFlag & 3) != 1) {
                            throw null;
                        }
                        scrollDirectionPrimary(scroll);
                        scrollDirectionSecondary(scroll2);
                        return true;
                    }
                }
            }
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            this.mFocusPosition = ((SavedState) parcelable).mIndex;
            this.mFocusPositionOffset = 0;
            this.mChildrenStates.getClass();
            this.mFlag |= LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT;
            requestLayout();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState();
        savedState.mChildStates = Bundle.EMPTY;
        savedState.mIndex = this.mFocusPosition;
        this.mChildrenStates.getClass();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            getAdapterPositionByView(getChildAt(i));
        }
        savedState.mChildStates = null;
        return savedState;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0026  */
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean performAccessibilityAction(androidx.recyclerview.widget.RecyclerView.Recycler r5, androidx.recyclerview.widget.RecyclerView.State r6, int r7, android.os.Bundle r8) {
        /*
            r4 = this;
            int r8 = r4.mFlag
            r0 = 131072(0x20000, float:1.83671E-40)
            r8 = r8 & r0
            r0 = 1
            if (r8 == 0) goto L6e
            r4.saveContext(r5, r6)
            int r5 = r4.mFlag
            r8 = 262144(0x40000, float:3.67342E-40)
            r5 = r5 & r8
            r8 = 0
            if (r5 == 0) goto L15
            r5 = r0
            goto L16
        L15:
            r5 = r8
        L16:
            androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat r1 = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_LEFT
            int r1 = r1.getId()
            r2 = 8192(0x2000, float:1.148E-41)
            r3 = 4096(0x1000, float:5.74E-42)
            if (r7 != r1) goto L28
            if (r5 == 0) goto L26
        L24:
            r7 = r3
            goto L33
        L26:
            r7 = r2
            goto L33
        L28:
            androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat r1 = androidx.core.view.accessibility.AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_RIGHT
            int r1 = r1.getId()
            if (r7 != r1) goto L33
            if (r5 == 0) goto L24
            goto L26
        L33:
            int r5 = r4.mFocusPosition
            if (r5 != 0) goto L3b
            if (r7 != r2) goto L3b
            r1 = r0
            goto L3c
        L3b:
            r1 = r8
        L3c:
            int r6 = r6.getItemCount()
            int r6 = r6 - r0
            if (r5 != r6) goto L46
            if (r7 != r3) goto L46
            r8 = r0
        L46:
            r5 = 0
            if (r1 != 0) goto L6a
            if (r8 != 0) goto L6a
            if (r7 == r3) goto L5c
            if (r7 == r2) goto L50
            goto L65
        L50:
            int r6 = r4.getItemCount()
            if (r6 != 0) goto L5b
            r5 = -1
            r4.processSelectionMoves(r5)
            goto L65
        L5b:
            throw r5
        L5c:
            int r6 = r4.getItemCount()
            if (r6 != 0) goto L69
            r4.processSelectionMoves(r0)
        L65:
            r4.leaveContext()
            return r0
        L69:
            throw r5
        L6a:
            android.view.accessibility.AccessibilityEvent.obtain(r3)
            throw r5
        L6e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.leanback.widget.GridLayoutManager.performAccessibilityAction(androidx.recyclerview.widget.RecyclerView$Recycler, androidx.recyclerview.widget.RecyclerView$State, int, android.os.Bundle):boolean");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void removeAndRecycleAllViews(RecyclerView.Recycler recycler) {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            removeViewAt(childCount);
            recycler.recycleView(childAt);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean requestChildRectangleOnScreen(RecyclerView recyclerView, View view, Rect rect, boolean z) {
        return false;
    }

    public final void saveContext(RecyclerView.Recycler recycler, RecyclerView.State state) {
        int i = this.mSaveContextLevel;
        if (i == 0) {
            this.mRecycler = recycler;
            this.mState = state;
        }
        this.mSaveContextLevel = i + 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x002d A[PHI: r0
  0x002d: PHI (r0v30 int) = (r0v29 int), (r0v32 int) binds: [B:19:0x002b, B:12:0x001b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int scrollDirectionPrimary(int r11) {
        /*
            Method dump skipped, instruction units count: 360
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.leanback.widget.GridLayoutManager.scrollDirectionPrimary(int):int");
    }

    public final void scrollDirectionSecondary(int i) {
        int i2;
        if (i == 0) {
            return;
        }
        int i3 = -i;
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            getChildAt(i4).offsetTopAndBottom(i3);
        }
        this.mScrollOffsetSecondary += i;
        WindowAlignment.Axis axis = this.mWindowAlignment.mSecondAxis;
        axis.getClass();
        int i5 = 0 - this.mScrollOffsetSecondary;
        int i6 = (this.mFlag & LineageHardwareManager.FEATURE_TOUCHSCREEN_GESTURES) != 0 ? 0 : this.mNumRows - 1;
        if ((this.mFlag & LineageHardwareManager.FEATURE_TOUCHSCREEN_GESTURES) != 0) {
            i2 = 0;
            for (int i7 = this.mNumRows - 1; i7 > i6; i7--) {
                int i8 = this.mFixedRowSizeSecondary;
                if (i8 == 0) {
                    i8 = 0;
                }
                i2 += i8;
            }
        } else {
            i2 = 0;
            for (int i9 = 0; i9 < i6; i9++) {
                int i10 = this.mFixedRowSizeSecondary;
                if (i10 == 0) {
                    i10 = 0;
                }
                i2 += i10;
            }
        }
        int i11 = this.mFixedRowSizeSecondary;
        axis.updateMinMax(i5, (i11 != 0 ? i11 : 0) + i2 + i5);
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollHorizontallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void scrollToPosition(int i) {
        if (this.mFocusPosition == i || i == -1) {
            return;
        }
        findViewByPosition(i);
        LinearSmoothScroller linearSmoothScroller = this.mSmoothScroller;
        boolean z = linearSmoothScroller != null && linearSmoothScroller.mRunning;
        if (!z) {
            throw null;
        }
        int i2 = this.mFlag;
        if ((i2 & 512) == 0 || (i2 & 64) != 0) {
            this.mFocusPosition = i;
            this.mFocusPositionOffset = ConstraintSet.Layout.UNSET_GONE_MARGIN;
        } else {
            if (!z) {
                throw null;
            }
            throw null;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollVerticallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void smoothScrollToPosition(RecyclerView recyclerView, int i) {
        if (this.mFocusPosition == i || i == -1) {
            return;
        }
        findViewByPosition(i);
        LinearSmoothScroller linearSmoothScroller = this.mSmoothScroller;
        if (linearSmoothScroller == null || !linearSmoothScroller.mRunning) {
            throw null;
        }
        int i2 = this.mFlag;
        if ((i2 & 512) != 0 && (i2 & 64) == 0) {
            throw null;
        }
        this.mFocusPosition = i;
        this.mFocusPositionOffset = ConstraintSet.Layout.UNSET_GONE_MARGIN;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void startSmoothScroll(LinearSmoothScroller linearSmoothScroller) {
        super.startSmoothScroll(linearSmoothScroller);
        boolean z = linearSmoothScroller.mRunning;
        this.mCurrentSmoothScroller = (GridLinearSmoothScroller) linearSmoothScroller;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final RecyclerView.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof LayoutParams) {
            return new LayoutParams((LayoutParams) layoutParams);
        }
        if (layoutParams instanceof RecyclerView.LayoutParams) {
            return new LayoutParams((RecyclerView.LayoutParams) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new LayoutParams(layoutParams);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutCompleted(RecyclerView.State state) {
    }

    public final void processSelectionMoves(int i) {
    }
}
