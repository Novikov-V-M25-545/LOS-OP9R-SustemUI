package com.android.systemui.statusbar.layout;

import android.view.InsetsFlags;
import android.view.ViewDebug;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LetterboxAppearance {
    public final int appearance;
    public final List appearanceRegions;

    public LetterboxAppearance(int i, List list) {
        this.appearance = i;
        this.appearanceRegions = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LetterboxAppearance)) {
            return false;
        }
        LetterboxAppearance letterboxAppearance = (LetterboxAppearance) obj;
        return this.appearance == letterboxAppearance.appearance && Intrinsics.areEqual(this.appearanceRegions, letterboxAppearance.appearanceRegions);
    }

    public final int hashCode() {
        return this.appearanceRegions.hashCode() + (Integer.hashCode(this.appearance) * 31);
    }

    public final String toString() {
        return "LetterboxAppearance{" + ViewDebug.flagsToString(InsetsFlags.class, "appearance", this.appearance) + ", " + this.appearanceRegions + "}";
    }
}
