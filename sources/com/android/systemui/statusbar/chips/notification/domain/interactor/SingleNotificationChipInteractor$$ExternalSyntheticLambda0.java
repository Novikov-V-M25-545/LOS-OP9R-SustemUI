package com.android.systemui.statusbar.chips.notification.domain.interactor;

import androidx.compose.foundation.text.input.TextUndoManager$$ExternalSyntheticOutline0;
import androidx.concurrent.futures.AbstractResolvableFuture$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SingleNotificationChipInteractor$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return TextUndoManager$$ExternalSyntheticOutline0.m(logMessage.getStr1(), ": Starting model has promotedContent=null, which shouldn't happen");
            case 1:
                return TextUndoManager$$ExternalSyntheticOutline0.m(logMessage.getStr1(), ": Can't show chip because promotedContent=null, which shouldn't happen");
            case 2:
                return TextUndoManager$$ExternalSyntheticOutline0.m(logMessage.getStr1(), ": Can't show chip because status bar chip icon view is null");
            case 3:
                return AbstractResolvableFuture$$ExternalSyntheticOutline0.m(logMessage.getStr1(), ": received model for different key ", logMessage.getStr2());
            case 4:
                return TextUndoManager$$ExternalSyntheticOutline0.m(logMessage.getStr1(), ": received model with promotedContent=null, which shouldn't happen");
            default:
                return logMessage.getStr1() + ": received model with different uid, which shouldn't happen. Original UID: " + logMessage.getInt1() + ", New UID: " + logMessage.getInt2() + ". Proceeding as usual, but app visibility changes will be for *old* UID.";
        }
    }
}
