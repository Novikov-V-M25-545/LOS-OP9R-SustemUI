package androidx.compose.foundation.gestures;

import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.gestures.DragEvent;
import androidx.compose.ui.geometry.Offset;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ScrollableNode$drag$2$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ ScrollingLogic$nestedScrollScope$1 f$0;
    public /* synthetic */ ScrollingLogic f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ScrollingLogic$nestedScrollScope$1 scrollingLogic$nestedScrollScope$1 = this.f$0;
        ScrollingLogic scrollingLogic = this.f$1;
        long j = ((DragEvent.DragDelta) obj).delta;
        long jM380copydBAh8RU$default = scrollingLogic.orientation == Orientation.Horizontal ? Offset.m380copydBAh8RU$default(j, 0.0f, 1) : Offset.m380copydBAh8RU$default(j, 0.0f, 2);
        ScrollingLogic scrollingLogic2 = scrollingLogic$nestedScrollScope$1.this$0;
        scrollingLogic2.latestScrollSource = 1;
        OverscrollEffect overscrollEffect = scrollingLogic2.overscrollEffect;
        if (overscrollEffect == null || !(scrollingLogic2.scrollableState.getCanScrollForward() || scrollingLogic2.scrollableState.getCanScrollBackward())) {
            scrollingLogic2.m85performScroll3eAAhYA(scrollingLogic2.outerStateScope, jM380copydBAh8RU$default, 1);
        } else {
            overscrollEffect.mo25applyToScrollRhakbz0(jM380copydBAh8RU$default, scrollingLogic2.latestScrollSource, scrollingLogic2.performScrollForOverscroll);
        }
        return Unit.INSTANCE;
    }
}
