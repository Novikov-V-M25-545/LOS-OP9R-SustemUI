package com.android.settingslib.media;

import android.media.MediaRoute2Info;
import java.util.List;
import java.util.function.Predicate;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RouterInfoMediaManager$$ExternalSyntheticLambda0 implements Predicate {
    public /* synthetic */ List f$0;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        List list = this.f$0;
        boolean z = RouterInfoMediaManager.DEBUG;
        return !list.contains(((MediaRoute2Info) obj).getId());
    }
}
