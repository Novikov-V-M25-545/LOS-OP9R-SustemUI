package com.android.systemui.shade.domain.interactor;

import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import androidx.compose.runtime.ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ShadeDisplaysInteractorImpl$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return SubMenuBuilder$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "Trying to move shade window to display with id ");
            case 1:
                return ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "Trying to move the shade to a display (", ") it was already in.");
            case 2:
                return TextFieldBuffer$$ExternalSyntheticOutline0.m("Unable to move the shade window from display ", logMessage.getInt1(), logMessage.getInt2(), " to ");
            default:
                return TextFieldBuffer$$ExternalSyntheticOutline0.m("Shade window successfully moved from display ", logMessage.getInt1(), logMessage.getInt2(), " to ");
        }
    }
}
