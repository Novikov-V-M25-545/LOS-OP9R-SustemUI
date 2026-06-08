package com.android.systemui.communal.widgets;

import android.view.View;
import android.view.ViewGroup;
import com.android.wm.shell.R;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class RoundedCornerEnforcement {
    public static void accumulateViewsWithId(View view, List list) {
        if (view.getId() == R.id.background) {
            list.add(view);
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                accumulateViewsWithId(viewGroup.getChildAt(i), list);
            }
        }
    }

    public static View findUndefinedBackground(View view) {
        View view2 = null;
        if (view.getVisibility() == 0) {
            if (view.getVisibility() != 0 || (view.willNotDraw() && view.getForeground() == null && view.getBackground() == null)) {
                if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    int childCount = viewGroup.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        View viewFindUndefinedBackground = findUndefinedBackground(viewGroup.getChildAt(i));
                        if (viewFindUndefinedBackground != null) {
                            if (view2 == null) {
                                view2 = viewFindUndefinedBackground;
                            }
                        }
                    }
                }
            }
            return view;
        }
        return view2;
    }
}
