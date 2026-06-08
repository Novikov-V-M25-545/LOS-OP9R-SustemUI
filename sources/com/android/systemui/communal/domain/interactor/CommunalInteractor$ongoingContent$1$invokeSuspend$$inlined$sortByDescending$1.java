package com.android.systemui.communal.domain.interactor;

import com.android.systemui.communal.domain.model.CommunalContentModel;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt___ComparisonsJvmKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CommunalInteractor$ongoingContent$1$invokeSuspend$$inlined$sortByDescending$1 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return ComparisonsKt___ComparisonsJvmKt.compareValues(Long.valueOf(((CommunalContentModel.Ongoing) obj2).getCreatedTimestampMillis()), Long.valueOf(((CommunalContentModel.Ongoing) obj).getCreatedTimestampMillis()));
    }
}
