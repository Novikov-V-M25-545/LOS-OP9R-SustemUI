package androidx.compose.foundation.contextmenu;

import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ContextMenuScope$item$1 implements Function3 {
    public /* synthetic */ Function2 $label;
    public /* synthetic */ Function3 $leadingIcon;
    public /* synthetic */ Modifier $modifier;
    public /* synthetic */ Function0 $onClick;
    public /* synthetic */ ContextMenuScope this$0;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ContextMenuColors contextMenuColors = (ContextMenuColors) obj;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Number) obj3).intValue();
        if ((iIntValue & 6) == 0) {
            iIntValue |= composer.changed(contextMenuColors) ? 4 : 2;
        }
        if (composer.shouldExecute((iIntValue & 19) != 18, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.foundation.contextmenu.ContextMenuScope.item.<anonymous> (ContextMenuUi.kt:297)");
            }
            String str = (String) this.$label.invoke(composer, 0);
            if (StringsKt.isBlank(str)) {
                InlineClassHelperKt.throwIllegalStateException("Label must not be blank");
            }
            this.this$0.itemUi.invoke(this.$modifier, str, Boolean.TRUE, contextMenuColors, this.$leadingIcon, this.$onClick, composer, Integer.valueOf((iIntValue << 9) & 7168));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
