package com.android.wm.shell.desktopmode;

import android.app.ActivityManager;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt___ComparisonsJvmKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopTasksController$moveToNextDisplay$$inlined$sortedBy$1 implements Comparator {
    public /* synthetic */ ActivityManager.RunningTaskInfo $task$inlined;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int iIntValue = ((((Number) obj).intValue() - this.$task$inlined.displayId) - 1) % Integer.MAX_VALUE;
        int iIntValue2 = ((((Number) obj2).intValue() - this.$task$inlined.displayId) - 1) % Integer.MAX_VALUE;
        return ComparisonsKt___ComparisonsJvmKt.compareValues(Integer.valueOf(iIntValue + ((((iIntValue ^ Integer.MAX_VALUE) & ((-iIntValue) | iIntValue)) >> 31) & Integer.MAX_VALUE)), Integer.valueOf(iIntValue2 + ((((iIntValue2 ^ Integer.MAX_VALUE) & ((-iIntValue2) | iIntValue2)) >> 31) & Integer.MAX_VALUE)));
    }
}
