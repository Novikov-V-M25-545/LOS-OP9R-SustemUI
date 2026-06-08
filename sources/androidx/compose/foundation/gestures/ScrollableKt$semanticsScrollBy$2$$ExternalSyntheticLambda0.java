package androidx.compose.foundation.gestures;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$FloatRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ScrollableKt$semanticsScrollBy$2$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ Ref$FloatRef f$0;
    public /* synthetic */ ScrollingLogic f$1;
    public /* synthetic */ ScrollingLogic$nestedScrollScope$1 f$2;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Ref$FloatRef ref$FloatRef = this.f$0;
        ScrollingLogic scrollingLogic = this.f$1;
        ScrollingLogic$nestedScrollScope$1 scrollingLogic$nestedScrollScope$1 = this.f$2;
        float fFloatValue = ((Float) obj).floatValue();
        ((Float) obj2).getClass();
        long jM88toOffsettuRUvjQ = scrollingLogic.m88toOffsettuRUvjQ(scrollingLogic.reverseIfNeeded(fFloatValue - ref$FloatRef.element));
        ScrollingLogic scrollingLogic2 = scrollingLogic$nestedScrollScope$1.this$0;
        ref$FloatRef.element += scrollingLogic.reverseIfNeeded(scrollingLogic.m87toFloatk4lQ0M(scrollingLogic2.m85performScroll3eAAhYA(scrollingLogic2.outerStateScope, jM88toOffsettuRUvjQ, 1)));
        return Unit.INSTANCE;
    }
}
