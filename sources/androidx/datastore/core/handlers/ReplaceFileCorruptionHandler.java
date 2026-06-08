package androidx.datastore.core.handlers;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ReplaceFileCorruptionHandler {
    public final Function1 produceNewData;

    public ReplaceFileCorruptionHandler(Function1 function1) {
        this.produceNewData = function1;
    }
}
