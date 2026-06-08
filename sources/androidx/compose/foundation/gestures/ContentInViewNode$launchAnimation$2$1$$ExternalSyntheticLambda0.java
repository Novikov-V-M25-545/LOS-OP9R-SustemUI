package androidx.compose.foundation.gestures;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.ExceptionsKt;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ContentInViewNode$launchAnimation$2$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ ContentInViewNode f$0;
    public /* synthetic */ Job f$2;
    public /* synthetic */ ScrollingLogic$nestedScrollScope$1 f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ContentInViewNode contentInViewNode = this.f$0;
        Job job = this.f$2;
        ScrollingLogic$nestedScrollScope$1 scrollingLogic$nestedScrollScope$1 = this.f$3;
        float fFloatValue = ((Float) obj).floatValue();
        float f = contentInViewNode.reverseDirection ? 1.0f : -1.0f;
        ScrollingLogic scrollingLogic = contentInViewNode.scrollingLogic;
        long jM86reverseIfNeededMKHz9U = scrollingLogic.m86reverseIfNeededMKHz9U(scrollingLogic.m88toOffsettuRUvjQ(f * fFloatValue));
        ScrollingLogic scrollingLogic2 = scrollingLogic$nestedScrollScope$1.this$0;
        float fM87toFloatk4lQ0M = scrollingLogic.m87toFloatk4lQ0M(scrollingLogic.m86reverseIfNeededMKHz9U(scrollingLogic2.m85performScroll3eAAhYA(scrollingLogic2.outerStateScope, jM86reverseIfNeededMKHz9U, 1))) * f;
        if (Math.abs(fM87toFloatk4lQ0M) < Math.abs(fFloatValue)) {
            job.cancel(ExceptionsKt.CancellationException("Scroll animation cancelled because scroll was not consumed (" + fM87toFloatk4lQ0M + " < " + fFloatValue + ')', null));
        }
        return Unit.INSTANCE;
    }
}
