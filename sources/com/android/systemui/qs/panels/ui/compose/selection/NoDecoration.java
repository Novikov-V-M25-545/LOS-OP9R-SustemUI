package com.android.systemui.qs.panels.ui.compose.selection;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NoDecoration implements Decoration {
    public static final NoDecoration INSTANCE = new NoDecoration();

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof NoDecoration);
    }

    @Override // com.android.systemui.qs.panels.ui.compose.selection.Decoration
    public final float getAlpha() {
        return 0.0f;
    }

    @Override // com.android.systemui.qs.panels.ui.compose.selection.Decoration
    public final float getBorderAlpha() {
        return 0.0f;
    }

    @Override // com.android.systemui.qs.panels.ui.compose.selection.Decoration
    public final float getIconAlpha() {
        return 0.0f;
    }

    @Override // com.android.systemui.qs.panels.ui.compose.selection.Decoration
    /* JADX INFO: renamed from: getOffset-F1C5BW0 */
    public final long mo2530getOffsetF1C5BW0() {
        return 0L;
    }

    @Override // com.android.systemui.qs.panels.ui.compose.selection.Decoration
    /* JADX INFO: renamed from: getSize-NH-jbRc */
    public final long mo2531getSizeNHjbRc() {
        return 0L;
    }

    public final int hashCode() {
        return 1763511063;
    }

    public final String toString() {
        return "NoDecoration";
    }
}
