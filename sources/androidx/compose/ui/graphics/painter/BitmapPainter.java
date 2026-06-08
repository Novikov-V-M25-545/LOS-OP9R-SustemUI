package androidx.compose.ui.graphics.painter;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.AndroidImageBitmap;
import androidx.compose.ui.graphics.BlendModeColorFilter;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BitmapPainter extends Painter {
    public float alpha;
    public BlendModeColorFilter colorFilter;
    public int filterQuality;
    public final AndroidImageBitmap image;
    public final long size;
    public final long srcSize;

    public BitmapPainter(AndroidImageBitmap androidImageBitmap) {
        this(androidImageBitmap, (((long) androidImageBitmap.bitmap.getHeight()) & 4294967295L) | (((long) androidImageBitmap.bitmap.getWidth()) << 32));
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    public final boolean applyAlpha(float f) {
        this.alpha = f;
        return true;
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    public final boolean applyColorFilter(BlendModeColorFilter blendModeColorFilter) {
        this.colorFilter = blendModeColorFilter;
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BitmapPainter)) {
            return false;
        }
        BitmapPainter bitmapPainter = (BitmapPainter) obj;
        return Intrinsics.areEqual(this.image, bitmapPainter.image) && IntOffset.m750equalsimpl0(0L, 0L) && IntSize.m762equalsimpl0(this.srcSize, bitmapPainter.srcSize) && this.filterQuality == bitmapPainter.filterQuality;
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    /* JADX INFO: renamed from: getIntrinsicSize-NH-jbRc, reason: not valid java name */
    public final long mo510getIntrinsicSizeNHjbRc() {
        return IntSizeKt.m764toSizeozmzZPI(this.size);
    }

    public final int hashCode() {
        return Integer.hashCode(this.filterQuality) + Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(this.image.hashCode() * 31, 31, 0L), 31, this.srcSize);
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    public final void onDraw(DrawScope drawScope) {
        int iRound = Math.round(Float.intBitsToFloat((int) (drawScope.mo504getSizeNHjbRc() >> 32)));
        int iRound2 = Math.round(Float.intBitsToFloat((int) (drawScope.mo504getSizeNHjbRc() & 4294967295L)));
        float f = this.alpha;
        BlendModeColorFilter blendModeColorFilter = this.colorFilter;
        int i = this.filterQuality;
        AndroidImageBitmap androidImageBitmap = this.image;
        long j = this.srcSize;
        drawScope.mo476drawImageAZ2fEMs(androidImageBitmap, 0L, j, (328 & 16) != 0 ? j : (((long) iRound) << 32) | (((long) iRound2) & 4294967295L), (328 & 32) != 0 ? 1.0f : f, blendModeColorFilter, (328 & 512) != 0 ? 1 : i);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BitmapPainter(image=");
        sb.append(this.image);
        sb.append(", srcOffset=");
        sb.append((Object) IntOffset.m753toStringimpl(0L));
        sb.append(", srcSize=");
        sb.append((Object) IntSize.m763toStringimpl(this.srcSize));
        sb.append(", filterQuality=");
        int i = this.filterQuality;
        sb.append((Object) (i == 0 ? "None" : i == 1 ? "Low" : i == 2 ? "Medium" : i == 3 ? "High" : "Unknown"));
        sb.append(')');
        return sb.toString();
    }

    public BitmapPainter(AndroidImageBitmap androidImageBitmap, long j) {
        int i;
        int i2;
        this.image = androidImageBitmap;
        this.srcSize = j;
        this.filterQuality = 1;
        if (((int) 0) >= 0 && ((int) 0) >= 0 && (i = (int) (j >> 32)) >= 0 && (i2 = (int) (4294967295L & j)) >= 0 && i <= androidImageBitmap.bitmap.getWidth() && i2 <= androidImageBitmap.bitmap.getHeight()) {
            this.size = j;
            this.alpha = 1.0f;
            return;
        }
        throw new IllegalArgumentException("Failed requirement.");
    }
}
