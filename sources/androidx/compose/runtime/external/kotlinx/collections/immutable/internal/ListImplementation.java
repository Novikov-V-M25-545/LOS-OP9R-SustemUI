package androidx.compose.runtime.external.kotlinx.collections.immutable.internal;

import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ListImplementation {
    public static final void checkElementIndex$runtime(int i, int i2) {
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException(TextFieldBuffer$$ExternalSyntheticOutline0.m("index: ", i, i2, ", size: "));
        }
    }

    public static final void checkPositionIndex$runtime(int i, int i2) {
        if (i < 0 || i > i2) {
            throw new IndexOutOfBoundsException(TextFieldBuffer$$ExternalSyntheticOutline0.m("index: ", i, i2, ", size: "));
        }
    }

    public static final void checkRangeIndexes$runtime(int i, int i2, int i3) {
        if (i < 0 || i2 > i3) {
            StringBuilder sbM = MutableObjectList$$ExternalSyntheticOutline0.m(i, i2, "fromIndex: ", ", toIndex: ", ", size: ");
            sbM.append(i3);
            throw new IndexOutOfBoundsException(sbM.toString());
        }
        if (i > i2) {
            throw new IllegalArgumentException(TextFieldBuffer$$ExternalSyntheticOutline0.m("fromIndex: ", i, i2, " > toIndex: "));
        }
    }
}
