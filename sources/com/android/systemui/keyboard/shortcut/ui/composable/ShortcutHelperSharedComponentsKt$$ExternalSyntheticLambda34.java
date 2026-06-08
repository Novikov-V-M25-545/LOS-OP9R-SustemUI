package com.android.systemui.keyboard.shortcut.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import kotlin.Function;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda34 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function f$0;
    public /* synthetic */ int f$1;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                Function0 function0 = (Function0) this.f$0;
                int i = this.f$1;
                ((Integer) obj2).intValue();
                ShortcutHelperSharedComponentsKt.KeyboardSettings(function0, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
                break;
            case 1:
                Function0 function02 = (Function0) this.f$0;
                int i2 = this.f$1;
                ((Integer) obj2).intValue();
                ShortcutHelperSharedComponentsKt.CustomizeButton(function02, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
                break;
            case 2:
                Function0 function03 = (Function0) this.f$0;
                int i3 = this.f$1;
                ((Integer) obj2).intValue();
                ShortcutHelperSharedComponentsKt.DoneButton(function03, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i3 | 1));
                break;
            case 3:
                Function0 function04 = (Function0) this.f$0;
                int i4 = this.f$1;
                ((Integer) obj2).intValue();
                ShortcutHelperSharedComponentsKt.ResetButton(function04, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i4 | 1));
                break;
            default:
                Function1 function1 = (Function1) this.f$0;
                int i5 = this.f$1;
                ((Integer) obj2).intValue();
                ShortcutHelperSharedComponentsKt.ShortcutsSearchBar(function1, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i5 | 1));
                break;
        }
        return Unit.INSTANCE;
    }
}
