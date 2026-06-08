package androidx.compose.foundation.text;

import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.input.TransformedText;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class TextFieldScrollKt {
    public static final Rect access$getCursorRectInScroller(Placeable.PlacementScope placementScope, int i, TransformedText transformedText, TextLayoutResult textLayoutResult, boolean z, int i2) {
        Rect cursorRect = textLayoutResult != null ? textLayoutResult.getCursorRect(transformedText.offsetMapping.originalToTransformed(i)) : Rect.Zero;
        float f = cursorRect.left;
        int iMo52roundToPx0680j_4 = placementScope.mo52roundToPx0680j_4(TextFieldCursor_androidKt.DefaultCursorThickness);
        return new Rect(z ? (i2 - f) - iMo52roundToPx0680j_4 : f, cursorRect.top, z ? i2 - f : iMo52roundToPx0680j_4 + f, cursorRect.bottom);
    }
}
