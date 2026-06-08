package androidx.compose.foundation.pager;

import androidx.compose.foundation.lazy.layout.MutableIntervalList;
import androidx.compose.runtime.MutableState;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LazyLayoutPagerKt$$ExternalSyntheticLambda3 implements Function0 {
    public /* synthetic */ MutableState f$0;
    public /* synthetic */ MutableState f$1;
    public /* synthetic */ Function0 f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        MutableState mutableState = this.f$0;
        MutableState mutableState2 = this.f$1;
        Function0 function0 = this.f$2;
        Function4 function4 = (Function4) mutableState.getValue();
        Function1 function1 = (Function1) mutableState2.getValue();
        int iIntValue = ((Number) function0.invoke()).intValue();
        PagerLayoutIntervalContent pagerLayoutIntervalContent = new PagerLayoutIntervalContent();
        MutableIntervalList mutableIntervalList = new MutableIntervalList();
        PagerIntervalContent pagerIntervalContent = new PagerIntervalContent();
        pagerIntervalContent.key = function1;
        pagerIntervalContent.item = function4;
        VarHandle.storeStoreFence();
        mutableIntervalList.addInterval(iIntValue, pagerIntervalContent);
        pagerLayoutIntervalContent.intervals = mutableIntervalList;
        VarHandle.storeStoreFence();
        return pagerLayoutIntervalContent;
    }
}
