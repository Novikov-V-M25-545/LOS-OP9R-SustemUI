package androidx.compose.ui.draw;

import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.BlendModeColorFilter;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class PainterModifierKt {
    public static Modifier paint$default(Modifier modifier, Painter painter, Alignment alignment, ContentScale contentScale, float f, BlendModeColorFilter blendModeColorFilter, int i) {
        if ((i & 4) != 0) {
            Alignment.Companion.getClass();
            alignment = Alignment.Companion.Center;
        }
        if ((i & 16) != 0) {
            f = 1.0f;
        }
        PainterElement painterElement = new PainterElement();
        painterElement.painter = painter;
        painterElement.sizeToIntrinsics = true;
        painterElement.alignment = alignment;
        painterElement.contentScale = contentScale;
        painterElement.alpha = f;
        painterElement.colorFilter = blendModeColorFilter;
        VarHandle.storeStoreFence();
        return modifier.then(painterElement);
    }
}
