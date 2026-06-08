package com.android.systemui.privacy;

import android.content.Context;
import android.util.Log;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0;
import com.android.settingslib.Utils;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.privacy.PrivacyDialog;
import com.android.systemui.privacy.PrivacyDialogController;
import com.android.systemui.privacy.logging.PrivacyLogger;
import com.android.systemui.privacy.logging.PrivacyLogger$$ExternalSyntheticLambda0;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PrivacyDialogController$showDialog$1 implements Runnable {
    public /* synthetic */ Context $context;
    public /* synthetic */ PrivacyDialogController this$0;

    /* JADX INFO: renamed from: com.android.systemui.privacy.PrivacyDialogController$showDialog$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ Context $context;
        public /* synthetic */ List $items;
        public /* synthetic */ PrivacyDialogController this$0;

        @Override // java.lang.Runnable
        public final void run() {
            Iterable iterableSingletonList;
            PrivacyDialogController privacyDialogController = this.this$0;
            List list = this.$items;
            privacyDialogController.getClass();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : list) {
                PrivacyType privacyType = ((PrivacyDialog.PrivacyElement) obj).type;
                Object arrayList = linkedHashMap.get(privacyType);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(privacyType, arrayList);
                }
                ((List) arrayList).add(obj);
            }
            TreeMap treeMap = new TreeMap(linkedHashMap);
            ArrayList arrayList2 = new ArrayList();
            Iterator it = treeMap.entrySet().iterator();
            while (true) {
                Object next = null;
                if (!it.hasNext()) {
                    break;
                }
                List list2 = (List) ((Map.Entry) it.next()).getValue();
                list2.getClass();
                ArrayList arrayList3 = new ArrayList();
                for (Object obj2 : list2) {
                    if (((PrivacyDialog.PrivacyElement) obj2).active) {
                        arrayList3.add(obj2);
                    }
                }
                if (arrayList3.isEmpty()) {
                    Iterator it2 = list2.iterator();
                    if (it2.hasNext()) {
                        next = it2.next();
                        if (it2.hasNext()) {
                            long j = ((PrivacyDialog.PrivacyElement) next).lastActiveTimestamp;
                            do {
                                Object next2 = it2.next();
                                long j2 = ((PrivacyDialog.PrivacyElement) next2).lastActiveTimestamp;
                                if (j < j2) {
                                    next = next2;
                                    j = j2;
                                }
                            } while (it2.hasNext());
                        }
                    }
                    PrivacyDialog.PrivacyElement privacyElement = (PrivacyDialog.PrivacyElement) next;
                    if (privacyElement == null || (iterableSingletonList = Collections.singletonList(privacyElement)) == null) {
                        iterableSingletonList = EmptyList.INSTANCE;
                    }
                } else {
                    iterableSingletonList = CollectionsKt.sortedWith(arrayList3, new PrivacyDialogController$filterAndSelect$lambda$6$$inlined$sortedByDescending$1());
                }
                CollectionsKt__MutableCollectionsKt.addAll(iterableSingletonList, arrayList2);
            }
            if (arrayList2.isEmpty()) {
                Log.w("PrivacyDialogController", "Trying to show empty dialog");
                return;
            }
            PrivacyDialogController.DialogProvider dialogProvider = this.this$0.dialogProvider;
            Context context = this.$context;
            PrivacyDialogController$showDialog$1$1$d$1 privacyDialogController$showDialog$1$1$d$1 = new PrivacyDialogController$showDialog$1$1$d$1(4, this.this$0, PrivacyDialogController.class, "startActivity", "startActivity(Ljava/lang/String;ILjava/lang/CharSequence;Landroid/content/Intent;)V", 0);
            ((PrivacyDialogControllerKt$defaultDialogProvider$1) dialogProvider).getClass();
            PrivacyDialog privacyDialog = new PrivacyDialog(R.style.PrivacyDialog, context, true);
            privacyDialog.list = arrayList2;
            ArrayList arrayList4 = new ArrayList();
            privacyDialog.dismissListeners = arrayList4;
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            privacyDialog.dismissed = atomicBoolean;
            privacyDialog.iconColorSolid = Utils.getColorAttrDefaultColor(android.R.attr.colorPrimary, 0, privacyDialog.getContext());
            privacyDialog.enterpriseText = AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m(" ", context.getString(R.string.ongoing_privacy_dialog_enterprise));
            privacyDialog.phonecall = context.getString(R.string.ongoing_privacy_dialog_phonecall);
            PrivacyDialog$clickListener$1 privacyDialog$clickListener$1 = new PrivacyDialog$clickListener$1();
            privacyDialog$clickListener$1.$activityStarter = privacyDialogController$showDialog$1$1$d$1;
            VarHandle.storeStoreFence();
            privacyDialog.clickListener = privacyDialog$clickListener$1;
            VarHandle.storeStoreFence();
            SystemUIDialog.setShowForAllUsers(privacyDialog);
            PrivacyDialogController$onDialogDismissed$1 privacyDialogController$onDialogDismissed$1 = this.this$0.onDialogDismissed;
            if (atomicBoolean.get()) {
                PrivacyDialogController privacyDialogController2 = privacyDialogController$onDialogDismissed$1.this$0;
                PrivacyLogger privacyLogger = privacyDialogController2.privacyLogger;
                privacyLogger.getClass();
                LogLevel logLevel = LogLevel.INFO;
                PrivacyLogger$$ExternalSyntheticLambda0 privacyLogger$$ExternalSyntheticLambda0 = new PrivacyLogger$$ExternalSyntheticLambda0(10);
                LogBuffer logBuffer = privacyLogger.buffer;
                logBuffer.commit(logBuffer.obtain("PrivacyLog", logLevel, privacyLogger$$ExternalSyntheticLambda0, null));
                privacyDialogController2.uiEventLogger.log(PrivacyDialogEvent.PRIVACY_DIALOG_DISMISSED);
                privacyDialogController2.dialog = null;
            } else {
                arrayList4.add(new WeakReference(privacyDialogController$onDialogDismissed$1));
            }
            privacyDialog.show();
            PrivacyLogger privacyLogger2 = this.this$0.privacyLogger;
            privacyLogger2.getClass();
            LogLevel logLevel2 = LogLevel.INFO;
            PrivacyLogger$$ExternalSyntheticLambda0 privacyLogger$$ExternalSyntheticLambda02 = new PrivacyLogger$$ExternalSyntheticLambda0(16);
            LogBuffer logBuffer2 = privacyLogger2.buffer;
            LogMessage logMessageObtain = logBuffer2.obtain("PrivacyLog", logLevel2, privacyLogger$$ExternalSyntheticLambda02, null);
            ((LogMessageImpl) logMessageObtain).str1 = arrayList2.toString();
            logBuffer2.commit(logMessageObtain);
            this.this$0.dialog = privacyDialog;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x02a0  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() {
        /*
            Method dump skipped, instruction units count: 775
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.privacy.PrivacyDialogController$showDialog$1.run():void");
    }
}
