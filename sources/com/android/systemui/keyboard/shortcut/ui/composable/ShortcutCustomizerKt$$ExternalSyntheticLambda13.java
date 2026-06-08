package com.android.systemui.keyboard.shortcut.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import java.util.List;
import kotlin.Function;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ShortcutCustomizerKt$$ExternalSyntheticLambda13 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ boolean f$0;
    public /* synthetic */ Function f$1;
    public /* synthetic */ Object f$2;
    public /* synthetic */ String f$3;
    public /* synthetic */ Function f$4;
    public /* synthetic */ Object f$5;
    public /* synthetic */ int f$6;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                boolean z = this.f$0;
                Function1 function1 = (Function1) this.f$1;
                List list = (List) this.f$2;
                String str = this.f$3;
                Function0 function0 = (Function0) this.f$4;
                Function0 function02 = (Function0) this.f$5;
                int i = this.f$6;
                ((Integer) obj2).getClass();
                ShortcutCustomizerKt.SelectedKeyCombinationContainer(z, function1, list, str, function0, function02, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
                break;
            default:
                Function2 function2 = (Function2) this.f$1;
                Function2 function22 = (Function2) this.f$2;
                Function2 function23 = (Function2) this.f$4;
                boolean z2 = this.f$0;
                Modifier modifier = (Modifier) this.f$5;
                String str2 = this.f$3;
                int i2 = this.f$6;
                ((Integer) obj2).getClass();
                ShortcutCustomizerKt.OutlinedInputField(function2, function22, function23, z2, modifier, str2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
                break;
        }
        return Unit.INSTANCE;
    }
}
