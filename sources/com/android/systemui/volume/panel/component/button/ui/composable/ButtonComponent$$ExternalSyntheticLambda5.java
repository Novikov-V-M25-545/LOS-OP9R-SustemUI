package com.android.systemui.volume.panel.component.button.ui.composable;

import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import com.android.systemui.animation.Expandable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ButtonComponent$$ExternalSyntheticLambda5 implements Function1 {
    public /* synthetic */ ButtonComponent f$0;
    public /* synthetic */ MutableIntState f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ButtonComponent buttonComponent = this.f$0;
        MutableIntState mutableIntState = this.f$1;
        buttonComponent.onClick.invoke((Expandable) obj, Integer.valueOf(((ParcelableSnapshotMutableIntState) mutableIntState).getIntValue()));
        return Unit.INSTANCE;
    }
}
