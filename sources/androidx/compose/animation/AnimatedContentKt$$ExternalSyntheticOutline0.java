package androidx.compose.animation;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ComposeUiNode;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AnimatedContentKt$$ExternalSyntheticOutline0 {
    public static void m(int i, Composer composer, int i2, Function2 function2) {
        composer.updateRememberedValue(Integer.valueOf(i));
        composer.apply(Integer.valueOf(i2), function2);
    }

    public static void m(ComposeUiNode.Companion companion, Composer composer, Modifier modifier, Composer composer2, int i) {
        Updater.m327setimpl(composer, modifier, companion.getSetModifier());
        composer2.startReplaceGroup(i);
    }

    public static boolean m(Composer composer) {
        composer.endReplaceGroup();
        composer.endNode();
        return ComposerKt.isTraceInProgress();
    }
}
