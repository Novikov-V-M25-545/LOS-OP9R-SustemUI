package com.android.systemui.privacy;

import android.content.Intent;
import android.os.UserHandle;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.privacy.logging.PrivacyLogger;
import com.android.systemui.privacy.logging.PrivacyLogger$$ExternalSyntheticLambda0;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final /* synthetic */ class PrivacyDialogController$showDialog$1$1$d$1 extends FunctionReferenceImpl implements Function4 {
    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        PrivacyDialog privacyDialog;
        String str = (String) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intent intent = (Intent) obj4;
        PrivacyDialogController privacyDialogController = (PrivacyDialogController) this.receiver;
        if (intent == null) {
            privacyDialogController.getClass();
            intent = new Intent("android.intent.action.MANAGE_APP_PERMISSIONS");
            intent.putExtra("android.intent.extra.PACKAGE_NAME", str);
            intent.putExtra("android.intent.extra.USER", UserHandle.of(iIntValue));
        }
        privacyDialogController.uiEventLogger.log(PrivacyDialogEvent.PRIVACY_DIALOG_ITEM_CLICKED_TO_APP_SETTINGS, iIntValue, str);
        PrivacyLogger privacyLogger = privacyDialogController.privacyLogger;
        privacyLogger.getClass();
        LogLevel logLevel = LogLevel.INFO;
        PrivacyLogger$$ExternalSyntheticLambda0 privacyLogger$$ExternalSyntheticLambda0 = new PrivacyLogger$$ExternalSyntheticLambda0(5);
        LogBuffer logBuffer = privacyLogger.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("PrivacyLog", logLevel, privacyLogger$$ExternalSyntheticLambda0, null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = str;
        logMessageImpl.int1 = iIntValue;
        logBuffer.commit(logMessageObtain);
        if (!privacyDialogController.keyguardStateController.isUnlocked() && (privacyDialog = privacyDialogController.dialog) != null) {
            privacyDialog.hide();
        }
        ActivityStarter activityStarter = privacyDialogController.activityStarter;
        PrivacyDialogController$startActivity$1 privacyDialogController$startActivity$1 = new PrivacyDialogController$startActivity$1();
        privacyDialogController$startActivity$1.this$0 = privacyDialogController;
        VarHandle.storeStoreFence();
        activityStarter.startActivity(intent, true, (ActivityStarter.Callback) privacyDialogController$startActivity$1);
        return Unit.INSTANCE;
    }
}
