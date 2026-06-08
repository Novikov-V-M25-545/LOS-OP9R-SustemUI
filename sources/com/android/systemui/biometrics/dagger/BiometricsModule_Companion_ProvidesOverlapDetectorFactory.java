package com.android.systemui.biometrics.dagger;

import android.R;
import android.content.res.Resources;
import com.android.systemui.biometrics.EllipseOverlapDetectorParams;
import com.android.systemui.biometrics.udfps.BoundingBoxOverlapDetector;
import com.android.systemui.biometrics.udfps.EllipseOverlapDetector;
import com.android.systemui.biometrics.udfps.OverlapDetector;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class BiometricsModule_Companion_ProvidesOverlapDetectorFactory implements Provider {
    public static OverlapDetector providesOverlapDetector() {
        List listSplit$default = StringsKt.split$default(Resources.getSystem().getStringArray(R.array.device_state_notification_active_contents)[Resources.getSystem().getInteger(R.integer.config_toastDefaultGravity)], new String[]{","}, 6);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default, 10));
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            arrayList.add(Float.valueOf(Float.parseFloat((String) it.next())));
        }
        if (((Number) arrayList.get(0)).floatValue() != 1.0f) {
            float fFloatValue = ((Number) arrayList.get(2)).floatValue();
            BoundingBoxOverlapDetector boundingBoxOverlapDetector = new BoundingBoxOverlapDetector();
            boundingBoxOverlapDetector.targetSize = fFloatValue;
            VarHandle.storeStoreFence();
            return boundingBoxOverlapDetector;
        }
        float fFloatValue2 = ((Number) arrayList.get(3)).floatValue();
        float fFloatValue3 = ((Number) arrayList.get(2)).floatValue();
        int iFloatValue = (int) ((Number) arrayList.get(4)).floatValue();
        EllipseOverlapDetectorParams ellipseOverlapDetectorParams = new EllipseOverlapDetectorParams();
        ellipseOverlapDetectorParams.minOverlap = fFloatValue2;
        ellipseOverlapDetectorParams.targetSize = fFloatValue3;
        ellipseOverlapDetectorParams.stepSize = iFloatValue;
        VarHandle.storeStoreFence();
        EllipseOverlapDetector ellipseOverlapDetector = new EllipseOverlapDetector();
        ellipseOverlapDetector.params = ellipseOverlapDetectorParams;
        VarHandle.storeStoreFence();
        return ellipseOverlapDetector;
    }
}
