package com.android.app.viewcapture;

import java.util.List;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Collectors;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ViewCapture$$ExternalSyntheticLambda6 implements Supplier {
    public /* synthetic */ ViewCapture f$0;
    public /* synthetic */ Predicate f$1;

    @Override // java.util.function.Supplier
    public final Object get() {
        ViewCapture viewCapture = this.f$0;
        return (List) viewCapture.mListeners.stream().filter(this.f$1).collect(Collectors.toList());
    }
}
