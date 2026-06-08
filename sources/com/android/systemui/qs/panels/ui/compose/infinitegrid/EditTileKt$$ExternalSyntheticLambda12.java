package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.runtime.MutableState;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class EditTileKt$$ExternalSyntheticLambda12 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ EditTileKt$$ExternalSyntheticLambda12(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                ((MutableState) obj2).setValue(Offset.m379boximpl(((LayoutCoordinates) obj).mo554localToRootMKHz9U(0L)));
                break;
            default:
                String str = (String) obj2;
                SemanticsConfiguration semanticsConfiguration = (SemanticsConfiguration) obj;
                if (str != null) {
                    SemanticsPropertiesKt.setStateDescription(semanticsConfiguration, str);
                } else {
                    SemanticsPropertiesKt.m647setRolekuIjeqM(semanticsConfiguration, 0);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
