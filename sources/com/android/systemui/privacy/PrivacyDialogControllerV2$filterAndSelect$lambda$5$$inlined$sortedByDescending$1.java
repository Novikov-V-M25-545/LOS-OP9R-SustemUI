package com.android.systemui.privacy;

import com.android.systemui.privacy.PrivacyDialogV2;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt___ComparisonsJvmKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PrivacyDialogControllerV2$filterAndSelect$lambda$5$$inlined$sortedByDescending$1 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return ComparisonsKt___ComparisonsJvmKt.compareValues(Long.valueOf(((PrivacyDialogV2.PrivacyElement) obj2).lastActiveTimestamp), Long.valueOf(((PrivacyDialogV2.PrivacyElement) obj).lastActiveTimestamp));
    }
}
