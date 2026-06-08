package androidx.compose.foundation.gestures;

import androidx.compose.foundation.OverscrollEffect;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ScrollingLogic$doFlingAnimation$2$reverseScope$1 implements ScrollScope {
    public /* synthetic */ ScrollingLogic$nestedScrollScope$1 $nestedScrollScope;
    public /* synthetic */ ScrollingLogic this$0;

    @Override // androidx.compose.foundation.gestures.ScrollScope
    public final float scrollBy(float f) {
        ScrollingLogic scrollingLogic = this.this$0;
        boolean zBooleanValue = ((Boolean) scrollingLogic.isScrollableNodeAttached.invoke()).booleanValue();
        if (Math.abs(f) != 0.0f && !zBooleanValue) {
            throw new FlingCancellationException();
        }
        ScrollingLogic$nestedScrollScope$1 scrollingLogic$nestedScrollScope$1 = this.$nestedScrollScope;
        long jM86reverseIfNeededMKHz9U = scrollingLogic.m86reverseIfNeededMKHz9U(scrollingLogic.m88toOffsettuRUvjQ(f));
        ScrollingLogic scrollingLogic2 = scrollingLogic$nestedScrollScope$1.this$0;
        scrollingLogic2.latestScrollSource = 2;
        OverscrollEffect overscrollEffect = scrollingLogic2.overscrollEffect;
        return scrollingLogic.reverseIfNeeded(scrollingLogic.m87toFloatk4lQ0M((overscrollEffect == null || !(scrollingLogic2.scrollableState.getCanScrollForward() || scrollingLogic2.scrollableState.getCanScrollBackward())) ? scrollingLogic2.m85performScroll3eAAhYA(scrollingLogic2.outerStateScope, jM86reverseIfNeededMKHz9U, 2) : overscrollEffect.mo25applyToScrollRhakbz0(jM86reverseIfNeededMKHz9U, scrollingLogic2.latestScrollSource, scrollingLogic2.performScrollForOverscroll)));
    }
}
