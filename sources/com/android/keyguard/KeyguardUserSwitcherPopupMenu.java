package com.android.keyguard;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.widget.ListPopupWindow;
import android.widget.ListView;
import com.android.systemui.plugins.FalsingManager;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardUserSwitcherPopupMenu extends ListPopupWindow {
    public Context mContext;
    public FalsingManager mFalsingManager;

    @Override // android.widget.ListPopupWindow
    public final void show() {
        super.show();
        ListView listView = getListView();
        listView.setVerticalScrollBarEnabled(false);
        listView.setHorizontalScrollBarEnabled(false);
        ShapeDrawable shapeDrawable = new ShapeDrawable();
        shapeDrawable.setAlpha(0);
        listView.setDivider(shapeDrawable);
        listView.setDividerHeight(this.mContext.getResources().getDimensionPixelSize(R.dimen.bouncer_user_switcher_popup_divider_height));
        if (listView.getTag(R.id.header_footer_views_added_tag_key) == null) {
            final int dimensionPixelSize = this.mContext.getResources().getDimensionPixelSize(R.dimen.bouncer_user_switcher_popup_header_height);
            listView.addHeaderView(new View(this.mContext) { // from class: com.android.keyguard.KeyguardUserSwitcherPopupMenu.1
                @Override // android.view.View
                public final void onMeasure(int i, int i2) {
                    setMeasuredDimension(1, dimensionPixelSize);
                }

                @Override // android.view.View
                public final void draw(Canvas canvas) {
                }
            }, null, false);
            listView.addFooterView(new View(this.mContext) { // from class: com.android.keyguard.KeyguardUserSwitcherPopupMenu.1
                @Override // android.view.View
                public final void onMeasure(int i, int i2) {
                    setMeasuredDimension(1, dimensionPixelSize);
                }

                @Override // android.view.View
                public final void draw(Canvas canvas) {
                }
            }, null, false);
            listView.setTag(R.id.header_footer_views_added_tag_key, new Object());
        }
        KeyguardUserSwitcherPopupMenu$$ExternalSyntheticLambda0 keyguardUserSwitcherPopupMenu$$ExternalSyntheticLambda0 = new KeyguardUserSwitcherPopupMenu$$ExternalSyntheticLambda0();
        keyguardUserSwitcherPopupMenu$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        listView.setOnTouchListener(keyguardUserSwitcherPopupMenu$$ExternalSyntheticLambda0);
        super.show();
    }
}
