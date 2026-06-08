package androidx.compose.foundation.gestures;

import androidx.compose.ui.geometry.Offset;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ScrollingLogic$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ ScrollingLogic f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ScrollingLogic scrollingLogic = this.f$0;
        return Offset.m379boximpl(scrollingLogic.m85performScroll3eAAhYA(scrollingLogic.outerStateScope, ((Offset) obj).packedValue, scrollingLogic.latestScrollSource));
    }
}
