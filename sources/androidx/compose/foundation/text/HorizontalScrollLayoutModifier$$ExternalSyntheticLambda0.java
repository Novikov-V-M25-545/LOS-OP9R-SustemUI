package androidx.compose.foundation.text;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.text.input.TransformedText;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class HorizontalScrollLayoutModifier$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ HorizontalScrollLayoutModifier f$0;
    public /* synthetic */ MeasureScope f$1;
    public /* synthetic */ Placeable f$2;
    public /* synthetic */ int f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        HorizontalScrollLayoutModifier horizontalScrollLayoutModifier = this.f$0;
        MeasureScope measureScope = this.f$1;
        Placeable placeable = this.f$2;
        int i = this.f$3;
        Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
        int i2 = horizontalScrollLayoutModifier.cursorOffset;
        TextFieldScrollerPosition textFieldScrollerPosition = horizontalScrollLayoutModifier.scrollerPosition;
        TransformedText transformedText = horizontalScrollLayoutModifier.transformedText;
        TextLayoutResultProxy textLayoutResultProxy = (TextLayoutResultProxy) horizontalScrollLayoutModifier.textLayoutResultProvider.invoke();
        textFieldScrollerPosition.update(Orientation.Horizontal, TextFieldScrollKt.access$getCursorRectInScroller(placementScope, i2, transformedText, textLayoutResultProxy != null ? textLayoutResultProxy.value : null, measureScope.getLayoutDirection() == LayoutDirection.Rtl, placeable.width), i, placeable.width);
        Placeable.PlacementScope.placeRelative$default(placementScope, placeable, Math.round(-textFieldScrollerPosition.offset$delegate.getFloatValue()), 0, 0.0f, 4, null);
        return Unit.INSTANCE;
    }
}
