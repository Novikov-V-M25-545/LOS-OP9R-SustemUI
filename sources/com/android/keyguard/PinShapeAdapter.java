package com.android.keyguard;

import android.content.Context;
import android.content.res.TypedArray;
import com.android.systemui.bouncer.shared.constants.PinBouncerConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.random.XorWowRandom;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PinShapeAdapter {
    public final List shapes = new ArrayList();

    public PinShapeAdapter(Context context) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        new XorWowRandom((int) jCurrentTimeMillis, (int) (jCurrentTimeMillis >> 32));
        TypedArray typedArrayObtainTypedArray = context.getResources().obtainTypedArray(PinBouncerConstants.pinShapes);
        int length = typedArrayObtainTypedArray.length();
        for (int i = 0; i < length; i++) {
            this.shapes.add(Integer.valueOf(typedArrayObtainTypedArray.getResourceId(i, 0)));
        }
        Collections.shuffle(this.shapes);
        typedArrayObtainTypedArray.recycle();
    }

    public final int getShape(int i) {
        List list = this.shapes;
        int size = ((ArrayList) list).size();
        int i2 = i % size;
        return ((Number) ((ArrayList) list).get(i2 + (size & (((i2 ^ size) & ((-i2) | i2)) >> 31)))).intValue();
    }
}
