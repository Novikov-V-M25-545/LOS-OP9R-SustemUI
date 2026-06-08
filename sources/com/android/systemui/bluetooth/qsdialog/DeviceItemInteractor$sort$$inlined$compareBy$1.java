package com.android.systemui.bluetooth.qsdialog;

import java.util.Comparator;
import java.util.List;
import kotlin.comparisons.ComparisonsKt___ComparisonsJvmKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DeviceItemInteractor$sort$$inlined$compareBy$1 implements Comparator {
    public /* synthetic */ List $displayPriority$inlined;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return ComparisonsKt___ComparisonsJvmKt.compareValues(Integer.valueOf(this.$displayPriority$inlined.indexOf(((DeviceItem) obj).type)), Integer.valueOf(this.$displayPriority$inlined.indexOf(((DeviceItem) obj2).type)));
    }
}
