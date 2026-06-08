package com.android.systemui.accessibility.floatingmenu;

import android.text.TextUtils;
import androidx.recyclerview.widget.DiffUtil;
import com.android.internal.accessibility.dialog.AccessibilityTarget;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class MenuTargetsCallback extends DiffUtil.Callback {
    public List mNewTargets;
    public List mOldTargets;

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final boolean areContentsTheSame(int i, int i2) {
        return TextUtils.equals(((AccessibilityTarget) ((ArrayList) this.mOldTargets).get(i)).getLabel(), ((AccessibilityTarget) ((ArrayList) this.mNewTargets).get(i2)).getLabel()) && TextUtils.equals(((AccessibilityTarget) ((ArrayList) this.mOldTargets).get(i)).getStateDescription(), ((AccessibilityTarget) ((ArrayList) this.mNewTargets).get(i2)).getStateDescription());
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final boolean areItemsTheSame(int i, int i2) {
        return ((AccessibilityTarget) ((ArrayList) this.mOldTargets).get(i)).getId().equals(((AccessibilityTarget) ((ArrayList) this.mNewTargets).get(i2)).getId());
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final int getNewListSize() {
        return ((ArrayList) this.mNewTargets).size();
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final int getOldListSize() {
        return ((ArrayList) this.mOldTargets).size();
    }
}
