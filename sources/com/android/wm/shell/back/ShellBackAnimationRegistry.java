package com.android.wm.shell.back;

import android.util.SparseArray;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ShellBackAnimationRegistry {
    public SparseArray mAnimationDefinition;
    public CrossTaskBackAnimation mCrossTaskAnimation;
    public CustomCrossActivityBackAnimation mCustomizeActivityAnimation;
    public DefaultCrossActivityBackAnimation mDefaultCrossActivityAnimation;
    public ArrayList mSupportedAnimators;
    public boolean mSupportedAnimatorsChanged;

    public final void updateSupportedAnimators() {
        this.mSupportedAnimators.clear();
        for (int size = this.mAnimationDefinition.size() - 1; size >= 0; size--) {
            this.mSupportedAnimators.add(Integer.valueOf(this.mAnimationDefinition.keyAt(size)));
        }
        this.mSupportedAnimatorsChanged = true;
    }
}
