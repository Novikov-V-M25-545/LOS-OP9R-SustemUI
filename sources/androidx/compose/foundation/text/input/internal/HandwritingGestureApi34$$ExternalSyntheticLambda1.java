package androidx.compose.foundation.text.input.internal;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.text.MatcherMatchResult;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class HandwritingGestureApi34$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ Ref$IntRef f$0;
    public /* synthetic */ Ref$IntRef f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Ref$IntRef ref$IntRef = this.f$0;
        Ref$IntRef ref$IntRef2 = this.f$1;
        MatcherMatchResult matcherMatchResult = (MatcherMatchResult) obj;
        if (ref$IntRef.element == -1) {
            ref$IntRef.element = matcherMatchResult.getRange().first;
        }
        ref$IntRef2.element = matcherMatchResult.getRange().last + 1;
        return "";
    }
}
