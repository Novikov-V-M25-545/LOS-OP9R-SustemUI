package androidx.compose.foundation;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.SaverKt;
import androidx.compose.ui.Modifier;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ScrollKt {
    public static final ScrollState rememberScrollState(Composer composer) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("androidx.compose.foundation.rememberScrollState (Scroll.kt:68)");
        }
        Object[] objArr = new Object[0];
        SaverKt.AnonymousClass1 anonymousClass1 = ScrollState.Saver;
        boolean zChanged = composer.changed(0);
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = new ScrollKt$$ExternalSyntheticLambda0();
            VarHandle.storeStoreFence();
            composer.updateRememberedValue(objRememberedValue);
        }
        ScrollState scrollState = (ScrollState) RememberSaveableKt.rememberSaveable(objArr, anonymousClass1, (Function0) objRememberedValue, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return scrollState;
    }

    public static Modifier verticalScroll$default(Modifier modifier, ScrollState scrollState, boolean z, int i) {
        Modifier modifierScrollingContainer = ScrollingContainerKt.scrollingContainer(modifier, scrollState, Orientation.Vertical, (i & 2) != 0 ? true : z, null, scrollState.internalInteractionSource, true, null, null);
        ScrollingLayoutElement scrollingLayoutElement = new ScrollingLayoutElement();
        scrollingLayoutElement.scrollState = scrollState;
        scrollingLayoutElement.isVertical = true;
        VarHandle.storeStoreFence();
        return modifierScrollingContainer.then(scrollingLayoutElement);
    }
}
