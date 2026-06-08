package com.android.systemui.globalactions;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.ListPopupWindow;
import android.widget.ListView;
import androidx.constraintlayout.widget.ConstraintSet;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class GlobalActionsPopupMenu extends ListPopupWindow {
    public ListAdapter mAdapter;
    public Context mContext;
    public int mGlobalActionsSidePadding;
    public int mMaximumWidthThresholdDp;
    public int mMenuVerticalPadding;
    public GlobalActionsDialogLite$ActionsDialogLite$$ExternalSyntheticLambda5 mOnItemLongClickListener;

    @Override // android.widget.ListPopupWindow
    public final void setAdapter(ListAdapter listAdapter) {
        this.mAdapter = listAdapter;
        super.setAdapter(listAdapter);
    }

    @Override // android.widget.ListPopupWindow
    public final void show() {
        super.show();
        if (this.mOnItemLongClickListener != null) {
            getListView().setOnItemLongClickListener(this.mOnItemLongClickListener);
        }
        ListView listView = getListView();
        this.mContext.getResources();
        setVerticalOffset((-getAnchorView().getHeight()) / 2);
        if (this.mAdapter == null) {
            return;
        }
        int i = Resources.getSystem().getDisplayMetrics().widthPixels;
        float f = i / Resources.getSystem().getDisplayMetrics().density;
        double d = i;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec((int) (0.9d * d), ConstraintSet.Layout.UNSET_GONE_MARGIN);
        int iMax = 0;
        for (int i2 = 0; i2 < this.mAdapter.getCount(); i2++) {
            View view = this.mAdapter.getView(i2, null, listView);
            view.measure(iMakeMeasureSpec, 0);
            iMax = Math.max(view.getMeasuredWidth(), iMax);
        }
        if (f < this.mMaximumWidthThresholdDp) {
            iMax = Math.max(iMax, (int) (d * 0.5d));
        }
        int i3 = this.mMenuVerticalPadding;
        listView.setPadding(0, i3, 0, i3);
        setWidth(iMax);
        if (getAnchorView().getLayoutDirection() == 0) {
            setHorizontalOffset((getAnchorView().getWidth() - this.mGlobalActionsSidePadding) - iMax);
        } else {
            setHorizontalOffset(this.mGlobalActionsSidePadding);
        }
        super.show();
    }
}
