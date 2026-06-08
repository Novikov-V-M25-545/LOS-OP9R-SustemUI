package androidx.compose.foundation.pager;

import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DefaultPagerState$$ExternalSyntheticLambda1 implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        List list = (List) obj;
        int iIntValue = ((Integer) list.get(0)).intValue();
        float fFloatValue = ((Float) list.get(1)).floatValue();
        DefaultPagerState$$ExternalSyntheticLambda2 defaultPagerState$$ExternalSyntheticLambda2 = new DefaultPagerState$$ExternalSyntheticLambda2();
        defaultPagerState$$ExternalSyntheticLambda2.f$0 = list;
        VarHandle.storeStoreFence();
        return new DefaultPagerState(iIntValue, fFloatValue, defaultPagerState$$ExternalSyntheticLambda2);
    }
}
