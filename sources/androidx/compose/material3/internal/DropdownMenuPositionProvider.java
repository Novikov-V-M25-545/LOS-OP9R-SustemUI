package androidx.compose.material3.internal;

import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.material3.AndroidMenu_androidKt$$ExternalSyntheticLambda0;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DpOffset;
import androidx.compose.ui.unit.IntRect;
import androidx.compose.ui.unit.IntRectKt;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.window.PopupPositionProvider;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DropdownMenuPositionProvider implements PopupPositionProvider {
    public AnchorAlignmentOffsetPosition$Vertical bottomToAnchorTop;
    public WindowAlignmentMarginPosition$Vertical bottomToWindowBottom;
    public AnchorAlignmentOffsetPosition$Vertical centerToAnchorTop;
    public long contentOffset;
    public Density density;
    public AnchorAlignmentOffsetPosition$Horizontal endToAnchorEnd;
    public WindowAlignmentMarginPosition$Horizontal leftToWindowLeft;
    public AndroidMenu_androidKt$$ExternalSyntheticLambda0 onPositionCalculated;
    public WindowAlignmentMarginPosition$Horizontal rightToWindowRight;
    public AnchorAlignmentOffsetPosition$Horizontal startToAnchorStart;
    public AnchorAlignmentOffsetPosition$Vertical topToAnchorBottom;
    public WindowAlignmentMarginPosition$Vertical topToWindowTop;
    public int verticalMargin;

    @Override // androidx.compose.ui.window.PopupPositionProvider
    /* JADX INFO: renamed from: calculatePosition-llwVHH4 */
    public final long mo49calculatePositionllwVHH4(IntRect intRect, long j, LayoutDirection layoutDirection, long j2) {
        IntRect intRect2;
        long j3;
        int iMo314position95KtPRI;
        int i;
        int i2;
        int i3 = (int) (j >> 32);
        List listAsList = Arrays.asList(this.startToAnchorStart, this.endToAnchorEnd, ((int) (intRect.m757getCenternOccac() >> 32)) < i3 / 2 ? this.leftToWindowLeft : this.rightToWindowRight);
        int size = listAsList.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size) {
                intRect2 = intRect;
                j3 = j;
                iMo314position95KtPRI = 0;
                break;
            }
            int i5 = (int) (j2 >> 32);
            intRect2 = intRect;
            j3 = j;
            iMo314position95KtPRI = ((MenuPosition$Horizontal) listAsList.get(i4)).mo314position95KtPRI(intRect2, j3, i5, layoutDirection);
            if (i4 == listAsList.size() - 1 || (iMo314position95KtPRI >= 0 && i5 + iMo314position95KtPRI <= i3)) {
                break;
            }
            i4++;
        }
        int i6 = (int) (j3 & 4294967295L);
        List listAsList2 = Arrays.asList(this.topToAnchorBottom, this.bottomToAnchorTop, this.centerToAnchorTop, ((int) (intRect2.m757getCenternOccac() & 4294967295L)) < i6 / 2 ? this.topToWindowTop : this.bottomToWindowBottom);
        int size2 = listAsList2.size();
        for (int i7 = 0; i7 < size2; i7++) {
            int i8 = (int) (j2 & 4294967295L);
            int iMo315positionJVtK1S4 = ((MenuPosition$Vertical) listAsList2.get(i7)).mo315positionJVtK1S4(intRect2, j3, i8);
            if (i7 == listAsList2.size() - 1 || (iMo315positionJVtK1S4 >= (i2 = this.verticalMargin) && i8 + iMo315positionJVtK1S4 <= i6 - i2)) {
                i = iMo315positionJVtK1S4;
                break;
            }
        }
        i = 0;
        long j4 = (((long) iMo314position95KtPRI) << 32) | (((long) i) & 4294967295L);
        this.onPositionCalculated.invoke(intRect2, IntRectKt.m759IntRectVbeCjmY(j4, j2));
        return j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DropdownMenuPositionProvider)) {
            return false;
        }
        DropdownMenuPositionProvider dropdownMenuPositionProvider = (DropdownMenuPositionProvider) obj;
        return this.contentOffset == dropdownMenuPositionProvider.contentOffset && Intrinsics.areEqual(this.density, dropdownMenuPositionProvider.density) && this.verticalMargin == dropdownMenuPositionProvider.verticalMargin && this.onPositionCalculated.equals(dropdownMenuPositionProvider.onPositionCalculated);
    }

    public final int hashCode() {
        return this.onPositionCalculated.hashCode() + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.verticalMargin, (this.density.hashCode() + (Long.hashCode(this.contentOffset) * 31)) * 31, 31);
    }

    public final String toString() {
        return "DropdownMenuPositionProvider(contentOffset=" + ((Object) DpOffset.m743toStringimpl(this.contentOffset)) + ", density=" + this.density + ", verticalMargin=" + this.verticalMargin + ", onPositionCalculated=" + this.onPositionCalculated + ')';
    }
}
