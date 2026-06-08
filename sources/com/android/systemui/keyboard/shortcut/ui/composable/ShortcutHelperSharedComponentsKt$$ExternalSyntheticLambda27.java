package com.android.systemui.keyboard.shortcut.ui.composable;

import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutKey;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda27 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BoxScope f$0;
    public /* synthetic */ ShortcutKey f$1;
    public /* synthetic */ int f$2;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                BoxScope boxScope = this.f$0;
                ShortcutKey.Text text = (ShortcutKey.Text) this.f$1;
                int i = this.f$2;
                ((Integer) obj2).intValue();
                ShortcutHelperSharedComponentsKt.ShortcutTextKey(boxScope, text, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
                break;
            default:
                BoxScope boxScope2 = this.f$0;
                ShortcutKey.Icon icon = (ShortcutKey.Icon) this.f$1;
                int i2 = this.f$2;
                ((Integer) obj2).intValue();
                ShortcutHelperSharedComponentsKt.ShortcutIconKey(boxScope2, icon, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
                break;
        }
        return Unit.INSTANCE;
    }
}
