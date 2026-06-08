package androidx.compose.foundation.pager;

import androidx.compose.foundation.gestures.ScrollScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class PagerWrapperFlingBehavior$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ PagerWrapperFlingBehavior f$0;
    public /* synthetic */ ScrollScope f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        PagerWrapperFlingBehavior pagerWrapperFlingBehavior = this.f$0;
        float fFloatValue = ((Float) obj).floatValue();
        PagerState pagerState = pagerWrapperFlingBehavior.pagerState;
        pagerState.programmaticScrollTargetPage$delegate.setIntValue(pagerState.coerceInPageRange(pagerState.getCurrentPage() + MathKt.roundToInt(pagerState.getPageSizeWithSpacing$foundation() != 0 ? fFloatValue / pagerState.getPageSizeWithSpacing$foundation() : 0.0f)));
        return Unit.INSTANCE;
    }
}
