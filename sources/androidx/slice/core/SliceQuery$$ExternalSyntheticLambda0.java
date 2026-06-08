package androidx.slice.core;

import androidx.slice.SliceItem;
import androidx.slice.core.SliceQuery;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SliceQuery$$ExternalSyntheticLambda0 implements SliceQuery.Filter {
    public /* synthetic */ String[] f$1;

    @Override // androidx.slice.core.SliceQuery.Filter
    public final boolean filter(SliceItem sliceItem) {
        return SliceQuery.checkFormat(sliceItem, "slice") && SliceQuery.hasHints(sliceItem, this.f$1);
    }
}
