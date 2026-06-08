package androidx.compose.foundation.text.contextmenu.internal;

import android.app.RemoteAction;
import android.view.textclassifier.TextClassification;
import androidx.compose.animation.AnimatedVisibilityScope$animateEnterExit$2$$ExternalSyntheticOutline0;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TextContextMenuHelperApi28$textClassificationItem$1 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object $textClassification;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                Composer composer = (Composer) obj;
                if (AnimatedVisibilityScope$animateEnterExit$2$$ExternalSyntheticOutline0.m((Number) obj2, composer, 950061013)) {
                    ComposerKt.traceEventStart("androidx.compose.foundation.text.contextmenu.internal.TextContextMenuHelperApi28.textClassificationItem.<anonymous> (DefaultTextContextMenuDropdownProvider.android.kt:246)");
                }
                String strValueOf = String.valueOf(((TextClassification) this.$textClassification).getLabel());
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceGroup();
                return strValueOf;
            default:
                Composer composer2 = (Composer) obj;
                if (AnimatedVisibilityScope$animateEnterExit$2$$ExternalSyntheticOutline0.m((Number) obj2, composer2, -1376593684)) {
                    ComposerKt.traceEventStart("androidx.compose.foundation.text.contextmenu.internal.TextContextMenuHelperApi28.textClassificationItem.<anonymous> (DefaultTextContextMenuDropdownProvider.android.kt:254)");
                }
                String string = ((RemoteAction) this.$textClassification).getTitle().toString();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer2.endReplaceGroup();
                return string;
        }
    }
}
