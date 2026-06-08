package com.android.wm.shell.common.split;

import android.graphics.Rect;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SplitSpec {
    public static final List DISMISS_TARGETS;
    public static final List FIVE_TARGETS;
    public static final List ONE_TARGET = List.of(1);
    public static final List ONE_TARGET_MINIMIZED = List.of(13);
    public static final List THREE_TARGETS_ONSCREEN = List.of(0, 1, 2);
    public Rect mDisplayBounds;
    public float mHalfDiv;
    public boolean mIsLeftRightSplit;
    public Map mLayouts;
    public RectF mUsableArea;

    static {
        List.of(4, 1, 3);
        FIVE_TARGETS = List.of(4, 0, 1, 2, 3);
        DISMISS_TARGETS = List.of(11, 12);
    }

    public static List getSnapTargetLayout(int i, boolean z, boolean z2) {
        if (i == 0 || i == 1) {
            return z2 ? THREE_TARGETS_ONSCREEN : ONE_TARGET;
        }
        if (i == 2) {
            return ONE_TARGET;
        }
        if (i == 3) {
            return ONE_TARGET_MINIMIZED;
        }
        if (i == 5) {
            return z ? FIVE_TARGETS : THREE_TARGETS_ONSCREEN;
        }
        throw new IllegalStateException("unrecognized snap mode");
    }

    public final void createAppLayout(float f, int i) {
        float f2 = this.mHalfDiv;
        ArrayList arrayList = new ArrayList();
        RectF rectF = new RectF(this.mUsableArea);
        RectF rectF2 = new RectF(this.mUsableArea);
        if (this.mIsLeftRightSplit) {
            rectF.right = f - f2;
            rectF2.left = f + f2;
        } else {
            rectF.top = f - f2;
            rectF2.bottom = f + f2;
        }
        arrayList.add(rectF);
        arrayList.add(rectF2);
        this.mLayouts.put(Integer.valueOf(i), arrayList);
    }

    public final void createAppLayout(int i, float f, float f2) {
        float f3 = this.mHalfDiv;
        ArrayList arrayList = new ArrayList();
        RectF rectF = new RectF(this.mUsableArea);
        RectF rectF2 = new RectF(this.mUsableArea);
        RectF rectF3 = new RectF(this.mUsableArea);
        if (this.mIsLeftRightSplit) {
            rectF.right = f - f3;
            rectF2.left = f + f3;
            rectF2.right = f2 - f3;
            rectF3.left = f2 + f3;
        } else {
            rectF.right = f - f3;
            rectF2.left = f + f3;
            rectF3.right = f2 - f3;
            rectF3.left = f2 + f3;
        }
        arrayList.add(rectF);
        arrayList.add(rectF2);
        arrayList.add(rectF3);
        this.mLayouts.put(Integer.valueOf(i), arrayList);
    }
}
