package com.android.systemui.keyboard.shortcut.ui.model;

import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.graphics.vector.ImageVector;
import com.android.compose.ui.graphics.painter.DrawablePainter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class IconSource {
    public final ImageVector imageVector;
    public final Painter painter;

    public IconSource(ImageVector imageVector, DrawablePainter drawablePainter, int i) {
        imageVector = (i & 1) != 0 ? null : imageVector;
        drawablePainter = (i & 2) != 0 ? null : drawablePainter;
        this.imageVector = imageVector;
        this.painter = drawablePainter;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IconSource)) {
            return false;
        }
        IconSource iconSource = (IconSource) obj;
        return Intrinsics.areEqual(this.imageVector, iconSource.imageVector) && Intrinsics.areEqual(this.painter, iconSource.painter);
    }

    public final int hashCode() {
        ImageVector imageVector = this.imageVector;
        int iHashCode = (imageVector == null ? 0 : imageVector.hashCode()) * 31;
        Painter painter = this.painter;
        return iHashCode + (painter != null ? painter.hashCode() : 0);
    }

    public final String toString() {
        return "IconSource(imageVector=" + this.imageVector + ", painter=" + this.painter + ")";
    }
}
