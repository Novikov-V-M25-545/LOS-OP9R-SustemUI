package com.android.settingslib.collapsingtoolbar.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import java.util.ArrayList;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ScrollableToolbarItemLayout extends HorizontalScrollView {
    public ScrollableToolbarItemLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        new ArrayList();
        EmptyList emptyList = EmptyList.INSTANCE;
        setHorizontalScrollBarEnabled(false);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        addView(linearLayout);
    }
}
