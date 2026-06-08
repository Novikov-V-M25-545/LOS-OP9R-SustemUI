package com.android.systemui.media.controls.ui.controller;

import androidx.compose.foundation.gestures.ContentInViewNode$Request$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaCarouselControllerLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                int int1 = logMessage.getInt1();
                boolean bool1 = logMessage.getBool1();
                boolean bool2 = logMessage.getBool2();
                StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("media host visibility changed location=", int1, ", visible:", bool1, ", was:");
                sbM.append(bool2);
                return sbM.toString();
            case 1:
                return "hiding carousel";
            case 2:
                String str1 = logMessage.getStr1();
                int int12 = logMessage.getInt1();
                int int2 = logMessage.getInt2();
                long long1 = logMessage.getLong1();
                StringBuilder sbM791m = ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0.m791m(int12, "media frame(", str1, "), width: ", " height: ");
                sbM791m.append(int2);
                sbM791m.append(", location:");
                sbM791m.append(long1);
                return sbM791m.toString();
            case 3:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("removing player ", logMessage.getStr1(), ", by user ", logMessage.getBool1());
            case 4:
                return "showing carousel";
            case 5:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("add player ", logMessage.getStr1(), ", active: ", logMessage.getBool1());
            case 6:
                return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Potential memory leak: Removing control panel for ", logMessage.getStr1(), " from map without calling #onDestroy");
            case 7:
                String str12 = logMessage.getStr1();
                int int13 = logMessage.getInt1();
                int int22 = logMessage.getInt2();
                long long12 = logMessage.getLong1();
                StringBuilder sbM791m2 = ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0.m791m(int13, "media carousel(", str12, "), width: ", " height: ");
                sbM791m2.append(int22);
                sbM791m2.append(", location:");
                sbM791m2.append(long12);
                return sbM791m2.toString();
            default:
                return "card visibility changed, isVisible: " + logMessage.getBool1() + ", index: " + logMessage.getInt1();
        }
    }
}
