package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.internal.InlineClassHelperKt;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class GridCells$Fixed {
    public final int count;

    public GridCells$Fixed(int i) {
        this.count = i;
        if (i > 0) {
            return;
        }
        InlineClassHelperKt.throwIllegalArgumentException("Provided count should be larger than zero");
    }

    public final List calculateCrossAxisCellSizes(int i, int i2) {
        int i3 = this.count;
        int i4 = i - ((i3 - 1) * i2);
        int i5 = i4 / i3;
        int i6 = i4 % i3;
        ArrayList arrayList = new ArrayList(i3);
        int i7 = 0;
        while (i7 < i3) {
            arrayList.add(Integer.valueOf((i7 < i6 ? 1 : 0) + i5));
            i7++;
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof GridCells$Fixed) {
            return this.count == ((GridCells$Fixed) obj).count;
        }
        return false;
    }

    public final int hashCode() {
        return -this.count;
    }
}
