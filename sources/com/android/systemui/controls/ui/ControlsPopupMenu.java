package com.android.systemui.controls.ui;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ListPopupWindow;
import android.widget.ListView;
import android.widget.PopupWindow;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ControlsPopupMenu extends ListPopupWindow {
    public final Drawable dialogBackground;
    public final Drawable dimDrawable;
    public PopupWindow.OnDismissListener dismissListener;
    public int dropDownGravity;
    public final int horizontalMargin;
    public final int listDividerHeight;
    public final int maxWidth;
    public final Resources resources;

    /* JADX INFO: renamed from: com.android.systemui.controls.ui.ControlsPopupMenu$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements PopupWindow.OnDismissListener {
        public /* synthetic */ ControlsPopupMenu this$0;

        @Override // android.widget.PopupWindow.OnDismissListener
        public final void onDismiss() {
            View rootView;
            View anchorView = this.this$0.getAnchorView();
            if (anchorView != null && (rootView = anchorView.getRootView()) != null) {
                rootView.setForeground(null);
            }
            PopupWindow.OnDismissListener onDismissListener = this.this$0.dismissListener;
            if (onDismissListener != null) {
                onDismissListener.onDismiss();
            }
        }
    }

    public ControlsPopupMenu(Context context) {
        super(context);
        Resources resources = context.getResources();
        this.resources = resources;
        this.listDividerHeight = resources.getDimensionPixelSize(R.dimen.control_popup_items_divider_height);
        this.horizontalMargin = resources.getDimensionPixelSize(R.dimen.control_popup_horizontal_margin);
        this.maxWidth = resources.getDimensionPixelSize(R.dimen.control_popup_max_width);
        Drawable drawable = resources.getDrawable(R.drawable.controls_popup_bg);
        drawable.getClass();
        this.dialogBackground = drawable;
        this.dimDrawable = new ColorDrawable(resources.getColor(R.color.control_popup_dim));
        setBackgroundDrawable(drawable);
        setInputMethodMode(2);
        setModal(true);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        super.setOnDismissListener(anonymousClass1);
    }

    @Override // android.widget.ListPopupWindow
    public final void setDropDownGravity(int i) {
        super.setDropDownGravity(i);
        this.dropDownGravity = i;
    }

    @Override // android.widget.ListPopupWindow
    public final void setOnDismissListener(PopupWindow.OnDismissListener onDismissListener) {
        this.dismissListener = onDismissListener;
    }

    @Override // android.widget.ListPopupWindow
    public final void show() {
        super.show();
        int i = this.resources.getDisplayMetrics().widthPixels - (this.horizontalMargin * 2);
        int i2 = this.maxWidth;
        if (i2 <= i) {
            i = i2;
        }
        int width = getWidth();
        if (width == -2) {
            ListView listView = getListView();
            listView.getClass();
            int count = listView.getAdapter().getCount();
            int iMax = 0;
            for (int i3 = 0; i3 < count; i3++) {
                View view = listView.getAdapter().getView(i3, null, getListView());
                view.measure(View.MeasureSpec.makeMeasureSpec(i, ConstraintSet.Layout.UNSET_GONE_MARGIN), 0);
                iMax = Math.max(iMax, view.getMeasuredWidth());
            }
            if (iMax <= i) {
                i = iMax;
            }
            setWidth(i);
        } else if (width == -1) {
            setWidth(i);
        }
        View anchorView = getAnchorView();
        if (anchorView != null) {
            int i4 = this.dropDownGravity;
            if (i4 == 0) {
                setHorizontalOffset((anchorView.getWidth() + (-getWidth())) / 2);
                if (anchorView.getLayoutDirection() == 1) {
                    setHorizontalOffset(-getHorizontalOffset());
                }
            } else if (i4 == 8388611 || i4 == 8388613) {
                setHorizontalOffset(0);
            }
            setVerticalOffset((-anchorView.getHeight()) / 2);
            anchorView.getRootView().setForeground(this.dimDrawable);
        }
        ListView listView2 = getListView();
        listView2.getClass();
        listView2.setClipToOutline(true);
        listView2.setBackground(this.dialogBackground);
        listView2.setDividerHeight(this.listDividerHeight);
        super.show();
    }
}
