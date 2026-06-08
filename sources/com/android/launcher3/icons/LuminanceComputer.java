package com.android.launcher3.icons;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.util.Log;
import androidx.core.graphics.ColorUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LuminanceComputer {
    public ComputationType computationType;

    public final double computeLuminance(Bitmap bitmap) {
        double dDoubleValue;
        int height = bitmap.getHeight();
        int width = bitmap.getWidth();
        if (height == 0 || width == 0) {
            Log.e("LuminanceComputer", "Bitmap is null");
            return Double.NaN;
        }
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, 64, 64, true);
        bitmapCreateScaledBitmap.getClass();
        int width2 = bitmapCreateScaledBitmap.getWidth();
        int height2 = bitmapCreateScaledBitmap.getHeight();
        int i = width2 * height2;
        int[] iArr = new int[i];
        int i2 = 0;
        bitmapCreateScaledBitmap.getPixels(iArr, 0, width2, 0, 0, width2, height2);
        ArrayList arrayList = new ArrayList(i);
        int i3 = 0;
        while (true) {
            dDoubleValue = 0.0d;
            if (i3 >= i) {
                break;
            }
            int i4 = iArr[i3];
            LuminanceColorSpace luminanceColorSpace = LuminanceColorSpace.LAB;
            ThreadLocal threadLocal = ColorUtils.TEMP_ARRAY;
            double[] dArr = {dMax, (dPivotXyzComponent - dPivotXyzComponent) * 500.0d, (dPivotXyzComponent - dPivotXyzComponent) * 200.0d};
            ColorUtils.RGBToXYZ(Color.red(i4), Color.green(i4), Color.blue(i4), dArr);
            double d = dArr[0];
            double d2 = dArr[1];
            double d3 = dArr[2];
            double dPivotXyzComponent = ColorUtils.pivotXyzComponent(d / 95.047d);
            double dPivotXyzComponent2 = ColorUtils.pivotXyzComponent(d2 / 100.0d);
            double dPivotXyzComponent3 = ColorUtils.pivotXyzComponent(d3 / 108.883d);
            double dMax = Math.max(0.0d, (116.0d * dPivotXyzComponent2) - 16.0d);
            arrayList.add(Double.valueOf(dMax / ((double) 100)));
            i3++;
        }
        int iOrdinal = this.computationType.ordinal();
        if (iOrdinal == 0) {
            List listSorted = CollectionsKt.sorted(arrayList);
            if (!listSorted.isEmpty()) {
                int size = listSorted.size();
                if (size % 2 != 0) {
                    return ((Number) listSorted.get(size / 2)).doubleValue();
                }
                int i5 = size / 2;
                return (((Number) listSorted.get(i5)).doubleValue() + ((Number) listSorted.get(i5 - 1)).doubleValue()) / ((double) 2);
            }
        } else {
            if (iOrdinal != 1) {
                if (iOrdinal != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                Iterator it = arrayList.iterator();
                if (!it.hasNext()) {
                    throw new NoSuchElementException();
                }
                double dDoubleValue2 = ((Number) it.next()).doubleValue();
                while (it.hasNext()) {
                    dDoubleValue2 = Math.max(dDoubleValue2, ((Number) it.next()).doubleValue());
                }
                Iterator it2 = arrayList.iterator();
                if (!it2.hasNext()) {
                    throw new NoSuchElementException();
                }
                double dDoubleValue3 = ((Number) it2.next()).doubleValue();
                while (it2.hasNext()) {
                    dDoubleValue3 = Math.min(dDoubleValue3, ((Number) it2.next()).doubleValue());
                }
                return dDoubleValue2 - dDoubleValue3;
            }
            if (!arrayList.isEmpty()) {
                int size2 = arrayList.size();
                while (i2 < size2) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    dDoubleValue += ((Number) obj).doubleValue();
                }
                return dDoubleValue / ((double) arrayList.size());
            }
        }
        return Double.NaN;
    }
}
