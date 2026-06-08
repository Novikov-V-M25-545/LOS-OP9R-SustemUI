package androidx.compose.foundation.gestures;

import androidx.compose.ui.input.indirect.AndroidIndirectTouchEvent;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TouchInputEventSmoother {
    public final List rotatingArray = new ArrayList();

    /* JADX INFO: renamed from: primaryAxisPosition-dBAh8RU, reason: not valid java name */
    public static long m89primaryAxisPositiondBAh8RU(AndroidIndirectTouchEvent androidIndirectTouchEvent, Orientation orientation) {
        float fIntBitsToFloat;
        if (orientation == null) {
            return androidIndirectTouchEvent.position;
        }
        int i = androidIndirectTouchEvent.primaryAxis;
        long j = androidIndirectTouchEvent.position;
        if (i == 1) {
            fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        } else {
            if (i != 2) {
                return j;
            }
            fIntBitsToFloat = Float.intBitsToFloat((int) (j & 4294967295L));
        }
        if (orientation == Orientation.Horizontal) {
            return (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L);
        }
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32);
    }

    /* JADX INFO: renamed from: smoothEventPosition-dBAh8RU, reason: not valid java name */
    public final long m90smoothEventPositiondBAh8RU(AndroidIndirectTouchEvent androidIndirectTouchEvent, Orientation orientation) {
        long jM89primaryAxisPositiondBAh8RU = m89primaryAxisPositiondBAh8RU(androidIndirectTouchEvent, orientation);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jM89primaryAxisPositiondBAh8RU >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jM89primaryAxisPositiondBAh8RU & 4294967295L));
        int i = androidIndirectTouchEvent.type;
        if (i == 1) {
            this.rotatingArray.clear();
        }
        if (i == 3) {
            if (((ArrayList) this.rotatingArray).size() == 3) {
                this.rotatingArray.set(0, androidIndirectTouchEvent);
            } else {
                this.rotatingArray.add(androidIndirectTouchEvent);
            }
            ArrayList arrayList = (ArrayList) this.rotatingArray;
            ArrayList arrayList2 = new ArrayList(arrayList.size());
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                arrayList2.add(Float.valueOf(Float.intBitsToFloat((int) (m89primaryAxisPositiondBAh8RU((AndroidIndirectTouchEvent) arrayList.get(i2), orientation) >> 32))));
            }
            fIntBitsToFloat = (float) CollectionsKt.averageOfFloat(arrayList2);
            ArrayList arrayList3 = (ArrayList) this.rotatingArray;
            ArrayList arrayList4 = new ArrayList(arrayList3.size());
            int size2 = arrayList3.size();
            for (int i3 = 0; i3 < size2; i3++) {
                arrayList4.add(Float.valueOf(Float.intBitsToFloat((int) (m89primaryAxisPositiondBAh8RU((AndroidIndirectTouchEvent) arrayList3.get(i3), orientation) & 4294967295L))));
            }
            fIntBitsToFloat2 = (float) CollectionsKt.averageOfFloat(arrayList4);
        }
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L);
    }
}
