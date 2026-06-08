package com.android.systemui.statusbar.policy.ui.dialog.composable;

import androidx.compose.runtime.MutableState;
import com.android.systemui.statusbar.policy.ui.dialog.viewmodel.ModeTileViewModel;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ModeTileGridKt$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ MutableState f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        MutableState mutableState = this.f$0;
        return ((ModeTileViewModel) ((List) mutableState.getValue()).get(((Integer) obj).intValue())).id;
    }
}
