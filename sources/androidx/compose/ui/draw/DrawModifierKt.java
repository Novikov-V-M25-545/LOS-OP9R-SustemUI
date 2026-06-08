package androidx.compose.ui.draw;

import androidx.compose.ui.Modifier;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class DrawModifierKt {
    public static final Modifier drawBehind(Modifier modifier, Function1 function1) {
        DrawBehindElement drawBehindElement = new DrawBehindElement();
        drawBehindElement.onDraw = function1;
        VarHandle.storeStoreFence();
        return modifier.then(drawBehindElement);
    }

    public static final Modifier drawWithCache(Modifier modifier, Function1 function1) {
        DrawWithCacheElement drawWithCacheElement = new DrawWithCacheElement();
        drawWithCacheElement.onBuildDrawCache = function1;
        VarHandle.storeStoreFence();
        return modifier.then(drawWithCacheElement);
    }

    public static final Modifier drawWithContent(Modifier modifier, Function1 function1) {
        DrawWithContentElement drawWithContentElement = new DrawWithContentElement();
        drawWithContentElement.onDraw = function1;
        VarHandle.storeStoreFence();
        return modifier.then(drawWithContentElement);
    }
}
