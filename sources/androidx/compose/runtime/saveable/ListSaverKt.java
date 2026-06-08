package androidx.compose.runtime.saveable;

import androidx.compose.runtime.saveable.SaverKt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ListSaverKt {
    public static final SaverKt.AnonymousClass1 listSaver(Function2 function2, Function1 function1) {
        ListSaverKt$$ExternalSyntheticLambda0 listSaverKt$$ExternalSyntheticLambda0 = new ListSaverKt$$ExternalSyntheticLambda0();
        listSaverKt$$ExternalSyntheticLambda0.f$0 = function2;
        VarHandle.storeStoreFence();
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(1, function1);
        return SaverKt.Saver(listSaverKt$$ExternalSyntheticLambda0, function1);
    }
}
