package com.android.systemui.bouncer.ui.viewmodel;

import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PatternDotViewModel {
    public final int x;
    public final int y;

    public PatternDotViewModel(int i, int i2) {
        this.x = i;
        this.y = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PatternDotViewModel)) {
            return false;
        }
        PatternDotViewModel patternDotViewModel = (PatternDotViewModel) obj;
        return this.x == patternDotViewModel.x && this.y == patternDotViewModel.y;
    }

    public final int hashCode() {
        return Integer.hashCode(this.y) + (Integer.hashCode(this.x) * 31);
    }

    public final String toString() {
        return MutableVectorKt$$ExternalSyntheticOutline0.m(this.x, this.y, "PatternDotViewModel(x=", ", y=", ")");
    }
}
