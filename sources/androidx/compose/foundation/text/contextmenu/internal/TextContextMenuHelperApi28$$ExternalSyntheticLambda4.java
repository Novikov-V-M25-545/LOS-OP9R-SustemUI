package androidx.compose.foundation.text.contextmenu.internal;

import android.graphics.drawable.Drawable;
import androidx.compose.ui.graphics.AndroidCanvas;
import androidx.compose.ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TextContextMenuHelperApi28$$ExternalSyntheticLambda4 implements Function1 {
    public /* synthetic */ Drawable f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Drawable drawable = this.f$0;
        DrawScope drawScope = (DrawScope) obj;
        Canvas canvas = drawScope.getDrawContext().getCanvas();
        drawable.setBounds(0, 0, (int) Float.intBitsToFloat((int) (drawScope.mo504getSizeNHjbRc() >> 32)), (int) Float.intBitsToFloat((int) (drawScope.mo504getSizeNHjbRc() & 4294967295L)));
        android.graphics.Canvas canvas2 = AndroidCanvas_androidKt.EmptyCanvas;
        drawable.draw(((AndroidCanvas) canvas).internalCanvas);
        return Unit.INSTANCE;
    }
}
