package androidx.compose.foundation.text;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.text.input.TransformedText;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class VerticalScrollLayoutModifier$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ VerticalScrollLayoutModifier f$0;
    public /* synthetic */ Placeable f$1;
    public /* synthetic */ int f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        VerticalScrollLayoutModifier verticalScrollLayoutModifier = this.f$0;
        Placeable placeable = this.f$1;
        int i = this.f$2;
        Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
        int i2 = verticalScrollLayoutModifier.cursorOffset;
        TextFieldScrollerPosition textFieldScrollerPosition = verticalScrollLayoutModifier.scrollerPosition;
        TransformedText transformedText = verticalScrollLayoutModifier.transformedText;
        TextLayoutResultProxy textLayoutResultProxy = (TextLayoutResultProxy) verticalScrollLayoutModifier.textLayoutResultProvider.invoke();
        textFieldScrollerPosition.update(Orientation.Vertical, TextFieldScrollKt.access$getCursorRectInScroller(placementScope, i2, transformedText, textLayoutResultProxy != null ? textLayoutResultProxy.value : null, false, placeable.width), i, placeable.height);
        Placeable.PlacementScope.placeRelative$default(placementScope, placeable, 0, Math.round(-textFieldScrollerPosition.offset$delegate.getFloatValue()), 0.0f, 4, null);
        return Unit.INSTANCE;
    }
}
