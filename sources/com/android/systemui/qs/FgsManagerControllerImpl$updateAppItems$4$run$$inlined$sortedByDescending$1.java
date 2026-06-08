package com.android.systemui.qs;

import com.android.systemui.qs.FgsManagerControllerImpl;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt___ComparisonsJvmKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class FgsManagerControllerImpl$updateAppItems$4$run$$inlined$sortedByDescending$1 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return ComparisonsKt___ComparisonsJvmKt.compareValues(Long.valueOf(((FgsManagerControllerImpl.RunningApp) obj2).timeStarted), Long.valueOf(((FgsManagerControllerImpl.RunningApp) obj).timeStarted));
    }
}
