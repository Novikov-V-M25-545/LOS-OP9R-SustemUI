package com.android.systemui.biometrics;

import com.android.systemui.deviceentry.shared.model.HelpFaceAuthenticationStatus;
import java.util.Iterator;
import kotlin.collections.Grouping;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FaceHelpMessageDebouncer$getMostFrequentHelpMessageSurpassingThreshold$$inlined$groupingBy$1 implements Grouping {
    public /* synthetic */ Iterable $this_groupingBy;

    @Override // kotlin.collections.Grouping
    public final Object keyOf(Object obj) {
        return Integer.valueOf(((HelpFaceAuthenticationStatus) obj).msgId);
    }

    @Override // kotlin.collections.Grouping
    public final Iterator sourceIterator() {
        return this.$this_groupingBy.iterator();
    }
}
