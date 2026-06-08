package androidx.compose.foundation;

import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.ScrollableState;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.pager.PagerBringIntoViewSpec;
import androidx.compose.ui.Modifier;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ScrollingContainerKt {
    public static final Modifier scrollingContainer(Modifier modifier, ScrollableState scrollableState, Orientation orientation, boolean z, FlingBehavior flingBehavior, MutableInteractionSource mutableInteractionSource, boolean z2, OverscrollEffect overscrollEffect, PagerBringIntoViewSpec pagerBringIntoViewSpec) {
        Modifier modifierClipScrollableContainer = ClipScrollableContainerKt.clipScrollableContainer(modifier, orientation);
        ScrollingContainerElement scrollingContainerElement = new ScrollingContainerElement();
        scrollingContainerElement.state = scrollableState;
        scrollingContainerElement.orientation = orientation;
        scrollingContainerElement.enabled = z;
        scrollingContainerElement.flingBehavior = flingBehavior;
        scrollingContainerElement.interactionSource = mutableInteractionSource;
        scrollingContainerElement.bringIntoViewSpec = pagerBringIntoViewSpec;
        scrollingContainerElement.useLocalOverscrollFactory = z2;
        scrollingContainerElement.overscrollEffect = overscrollEffect;
        VarHandle.storeStoreFence();
        return modifierClipScrollableContainer.then(scrollingContainerElement);
    }
}
