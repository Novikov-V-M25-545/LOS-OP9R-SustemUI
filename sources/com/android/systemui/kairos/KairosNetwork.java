package com.android.systemui.kairos;

import com.android.systemui.kairos.util.NameTag;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public interface KairosNetwork {
    Object activateSpec(NameTag nameTag, Function1 function1, Continuation continuation);

    Object transact(Continuation continuation, Function1 function1);
}
