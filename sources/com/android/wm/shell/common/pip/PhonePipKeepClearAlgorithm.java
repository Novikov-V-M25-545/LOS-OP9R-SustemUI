package com.android.wm.shell.common.pip;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.ArraySet;
import com.android.wm.shell.R;
import com.android.wm.shell.common.pip.PipDisplayLayoutState;
import java.util.Collection;
import java.util.Set;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PhonePipKeepClearAlgorithm implements PipDisplayLayoutState.DisplayIdListener {
    public int mImeOffset;
    public boolean mKeepClearAreaGravityEnabled;
    public int mKeepClearAreasPadding;

    public static boolean tryOffset(Rect rect, Rect rect2, Rect rect3, int i, int i2) {
        Rect rect4 = new Rect(rect);
        rect4.offset(i, i2);
        if (Rect.intersects(rect2, rect4) || !rect3.contains(rect4)) {
            return false;
        }
        rect.offsetTo(rect4.left, rect4.top);
        return true;
    }

    public final Rect adjust(PipBoundsState pipBoundsState, PipBoundsAlgorithm pipBoundsAlgorithm) {
        Rect entryDestinationBoundsIgnoringKeepClearAreas = pipBoundsState.getBounds().isEmpty() ? pipBoundsAlgorithm.getEntryDestinationBoundsIgnoringKeepClearAreas() : pipBoundsState.getBounds();
        if (!pipBoundsState.mIsImeShowing && !pipBoundsState.mRestoreBounds.isEmpty()) {
            entryDestinationBoundsIgnoringKeepClearAreas.set(pipBoundsState.mRestoreBounds);
            pipBoundsState.mRestoreBounds.setEmpty();
        }
        Rect rect = new Rect();
        pipBoundsAlgorithm.getInsetBounds(rect);
        if (pipBoundsState.mIsImeShowing) {
            rect.bottom -= pipBoundsState.mImeHeight + this.mImeOffset;
        }
        if (pipBoundsState.isStashed()) {
            int i = entryDestinationBoundsIgnoringKeepClearAreas.bottom;
            int i2 = rect.bottom;
            if (i <= i2 && entryDestinationBoundsIgnoringKeepClearAreas.top >= rect.top) {
                return entryDestinationBoundsIgnoringKeepClearAreas;
            }
            entryDestinationBoundsIgnoringKeepClearAreas.offset(0, i2 - i);
            return entryDestinationBoundsIgnoringKeepClearAreas;
        }
        Rect rect2 = new Rect(entryDestinationBoundsIgnoringKeepClearAreas);
        boolean z = (pipBoundsState.mHasUserMovedPip || pipBoundsState.mHasUserResizedPip) ? !rect.contains(rect2) : true;
        if (this.mKeepClearAreaGravityEnabled || z) {
            float snapFraction = pipBoundsAlgorithm.getSnapFraction(entryDestinationBoundsIgnoringKeepClearAreas);
            char c = (snapFraction < 0.5f || snapFraction >= 2.5f) ? (char) 3 : (char) 5;
            rect2.offsetTo(rect2.left, rect.bottom - rect2.height());
            if (c == 5) {
                rect2.offsetTo(rect.right - rect2.width(), rect2.top);
            } else {
                rect2.offsetTo(rect.left, rect2.top);
            }
        }
        return findUnoccludedPosition(rect2, pipBoundsState.mRestrictedKeepClearAreas, pipBoundsState.getUnrestrictedKeepClearAreas(), rect);
    }

    public final Rect findUnoccludedPosition(Rect rect, Set set, Set set2, Rect rect2) {
        ArraySet arraySet = (ArraySet) set;
        if (arraySet.isEmpty() && ((ArraySet) set2).isEmpty()) {
            return rect;
        }
        ArraySet<Rect> arraySet2 = new ArraySet();
        if (!arraySet.isEmpty()) {
            arraySet2.addAll((Collection) arraySet);
        }
        ArraySet arraySet3 = (ArraySet) set2;
        if (!arraySet3.isEmpty()) {
            arraySet2.addAll((Collection) arraySet3);
        }
        Rect rect3 = new Rect(rect);
        for (Rect rect4 : arraySet2) {
            Rect rect5 = new Rect(rect4);
            int i = -this.mKeepClearAreasPadding;
            rect5.inset(i, i);
            if (Rect.intersects(rect4, rect3) && !tryOffset(rect3, rect5, rect2, 0, rect5.top - rect3.bottom) && !tryOffset(rect3, rect5, rect2, rect5.left - rect3.right, 0) && !tryOffset(rect3, rect5, rect2, 0, rect5.bottom - rect3.top)) {
                tryOffset(rect3, rect5, rect2, rect5.right - rect3.left, 0);
            }
        }
        return rect3;
    }

    @Override // com.android.wm.shell.common.pip.PipDisplayLayoutState.DisplayIdListener
    public final void onDisplayIdChanged(Context context) {
        Resources resources = context.getResources();
        this.mKeepClearAreasPadding = resources.getDimensionPixelSize(R.dimen.pip_keep_clear_areas_padding);
        this.mImeOffset = resources.getDimensionPixelSize(R.dimen.pip_ime_offset);
    }
}
