package androidx.compose.foundation.lazy;

import androidx.compose.foundation.lazy.layout.MutableIntervalList;
import androidx.compose.runtime.MutableState;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LazyListItemProviderKt$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ MutableState f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Function1 function1 = (Function1) this.f$0.getValue();
        LazyListIntervalContent lazyListIntervalContent = new LazyListIntervalContent();
        lazyListIntervalContent.intervals = new MutableIntervalList();
        function1.invoke(lazyListIntervalContent);
        VarHandle.storeStoreFence();
        return lazyListIntervalContent;
    }
}
