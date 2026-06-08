package androidx.compose.ui.platform;

import android.graphics.Rect;
import androidx.collection.MutableObjectIntMap;
import androidx.collection.MutableScatterMap;
import androidx.collection.MutableScatterSet;
import androidx.collection.ObjectIntMapKt;
import androidx.collection.ScatterMapKt;
import androidx.collection.ScatterSetKt;
import androidx.compose.ui.platform.FocusFinderCompat;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FocusFinderCompat$Companion$FocusFinderThreadLocal$1 extends ThreadLocal {
    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        FocusFinderCompat focusFinderCompat = new FocusFinderCompat();
        focusFinderCompat.cachedFocusedRect = new Rect();
        focusFinderCompat.bestCandidateRect = new Rect();
        focusFinderCompat.otherRect = new Rect();
        FocusFinderCompat$$ExternalSyntheticLambda0 focusFinderCompat$$ExternalSyntheticLambda0 = new FocusFinderCompat$$ExternalSyntheticLambda0();
        focusFinderCompat$$ExternalSyntheticLambda0.f$0 = focusFinderCompat;
        VarHandle.storeStoreFence();
        FocusFinderCompat.UserSpecifiedFocusComparator userSpecifiedFocusComparator = new FocusFinderCompat.UserSpecifiedFocusComparator();
        userSpecifiedFocusComparator.mNextFocusGetter = focusFinderCompat$$ExternalSyntheticLambda0;
        long[] jArr = ScatterMapKt.EmptyGroup;
        userSpecifiedFocusComparator.nextFoci = new MutableScatterMap();
        MutableScatterSet mutableScatterSet = ScatterSetKt.EmptyScatterSet;
        userSpecifiedFocusComparator.isConnectedTo = new MutableScatterSet();
        userSpecifiedFocusComparator.headsOfChains = new MutableScatterMap();
        MutableObjectIntMap mutableObjectIntMap = ObjectIntMapKt.EmptyObjectIntMap;
        userSpecifiedFocusComparator.originalOrdinal = new MutableObjectIntMap();
        VarHandle.storeStoreFence();
        focusFinderCompat.userSpecifiedFocusComparator = userSpecifiedFocusComparator;
        focusFinderCompat.tmpList = new ArrayList();
        VarHandle.storeStoreFence();
        return focusFinderCompat;
    }
}
