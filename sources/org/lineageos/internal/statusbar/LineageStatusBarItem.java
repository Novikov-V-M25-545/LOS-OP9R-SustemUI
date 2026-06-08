package org.lineageos.internal.statusbar;

import android.view.View;
import com.android.systemui.statusbar.LineageStatusBarItemHolder;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class LineageStatusBarItem {
    public static LineageStatusBarItemHolder findManager(View view) {
        Object parent = view.getParent();
        if (parent == null) {
            return null;
        }
        if (parent instanceof LineageStatusBarItemHolder) {
            return (LineageStatusBarItemHolder) parent;
        }
        if (parent instanceof View) {
            return findManager((View) parent);
        }
        return null;
    }
}
