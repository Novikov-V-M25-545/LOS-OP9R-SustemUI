package com.android.systemui.privacy;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.LaunchableView;
import com.android.systemui.animation.TransitionAnimator;
import com.android.systemui.animation.ViewDialogTransitionAnimatorController;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.privacy.PrivacyDialogV2;
import com.android.systemui.privacy.logging.PrivacyLogger;
import com.android.systemui.privacy.logging.PrivacyLogger$$ExternalSyntheticLambda0;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.util.DialogKt;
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
import kotlin.Triple;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PrivacyDialogControllerV2$showDialog$1 implements Runnable {
    public /* synthetic */ Context $context;
    public /* synthetic */ OngoingPrivacyChip $privacyChip;
    public /* synthetic */ PrivacyDialogControllerV2 this$0;

    /* JADX INFO: renamed from: com.android.systemui.privacy.PrivacyDialogControllerV2$showDialog$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ Context $context;
        public /* synthetic */ List $items;
        public /* synthetic */ OngoingPrivacyChip $privacyChip;
        public /* synthetic */ PrivacyDialogControllerV2 this$0;

        @Override // java.lang.Runnable
        public final void run() {
            ViewDialogTransitionAnimatorController viewDialogTransitionAnimatorController;
            PrivacyDialogControllerV2$getPrivacyDialogController$1 privacyDialogControllerV2$getPrivacyDialogController$1;
            Iterable iterableSingletonList;
            PrivacyDialogControllerV2 privacyDialogControllerV2 = this.this$0;
            List list = this.$items;
            privacyDialogControllerV2.getClass();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : list) {
                PrivacyType privacyType = ((PrivacyDialogV2.PrivacyElement) obj).type;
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
                    if (((PrivacyDialogV2.PrivacyElement) obj2).isActive) {
                        arrayList3.add(obj2);
                    }
                }
                if (arrayList3.isEmpty()) {
                    Iterator it2 = list2.iterator();
                    if (it2.hasNext()) {
                        next = it2.next();
                        if (it2.hasNext()) {
                            long j = ((PrivacyDialogV2.PrivacyElement) next).lastActiveTimestamp;
                            do {
                                Object next2 = it2.next();
                                long j2 = ((PrivacyDialogV2.PrivacyElement) next2).lastActiveTimestamp;
                                if (j < j2) {
                                    next = next2;
                                    j = j2;
                                }
                            } while (it2.hasNext());
                        }
                    }
                    PrivacyDialogV2.PrivacyElement privacyElement = (PrivacyDialogV2.PrivacyElement) next;
                    if (privacyElement == null || (iterableSingletonList = Collections.singletonList(privacyElement)) == null) {
                        iterableSingletonList = EmptyList.INSTANCE;
                    }
                } else {
                    iterableSingletonList = CollectionsKt.sortedWith(arrayList3, new PrivacyDialogControllerV2$filterAndSelect$lambda$5$$inlined$sortedByDescending$1());
                }
                CollectionsKt__MutableCollectionsKt.addAll(iterableSingletonList, arrayList2);
            }
            if (arrayList2.isEmpty()) {
                PrivacyLogger privacyLogger = this.this$0.privacyLogger;
                LogLevel logLevel = LogLevel.WARNING;
                PrivacyLogger$$ExternalSyntheticLambda0 privacyLogger$$ExternalSyntheticLambda0 = new PrivacyLogger$$ExternalSyntheticLambda0(8);
                LogBuffer logBuffer = privacyLogger.buffer;
                logBuffer.commit(logBuffer.obtain("PrivacyLog", logLevel, privacyLogger$$ExternalSyntheticLambda0, null));
                return;
            }
            this.this$0.getClass();
            Context context = this.$context;
            PrivacyDialogControllerV2$showDialog$1$1$d$1 privacyDialogControllerV2$showDialog$1$1$d$1 = new PrivacyDialogControllerV2$showDialog$1$1$d$1(3, this.this$0, PrivacyDialogControllerV2.class, "manageApp", "manageApp(Ljava/lang/String;ILandroid/content/Intent;)V", 0);
            PrivacyDialogControllerV2$showDialog$1$1$d$2 privacyDialogControllerV2$showDialog$1$1$d$2 = new PrivacyDialogControllerV2$showDialog$1$1$d$2(2, this.this$0, PrivacyDialogControllerV2.class, "closeApp", "closeApp(Ljava/lang/String;I)V", 0);
            PrivacyDialogControllerV2$showDialog$1$1$d$3 privacyDialogControllerV2$showDialog$1$1$d$3 = new PrivacyDialogControllerV2$showDialog$1$1$d$3(0, this.this$0, PrivacyDialogControllerV2.class, "openPrivacyDashboard", "openPrivacyDashboard()V", 0);
            PrivacyDialogV2 privacyDialogV2 = new PrivacyDialogV2(R.style.Theme_PrivacyDialog, context, true);
            privacyDialogV2.list = arrayList2;
            privacyDialogV2.manageApp = privacyDialogControllerV2$showDialog$1$1$d$1;
            privacyDialogV2.closeApp = privacyDialogControllerV2$showDialog$1$1$d$2;
            privacyDialogV2.openPrivacyDashboard = privacyDialogControllerV2$showDialog$1$1$d$3;
            ArrayList arrayList4 = new ArrayList();
            privacyDialogV2.dismissListeners = arrayList4;
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            privacyDialogV2.dismissed = atomicBoolean;
            Triple tripleMaybeForceFullscreen = DialogKt.maybeForceFullscreen(privacyDialogV2);
            privacyDialogV2.decorViewLayoutListener = tripleMaybeForceFullscreen != null ? (View.OnLayoutChangeListener) tripleMaybeForceFullscreen.component3() : null;
            VarHandle.storeStoreFence();
            SystemUIDialog.setShowForAllUsers(privacyDialogV2);
            PrivacyDialogControllerV2$onDialogDismissed$1 privacyDialogControllerV2$onDialogDismissed$1 = this.this$0.onDialogDismissed;
            if (atomicBoolean.get()) {
                PrivacyDialogControllerV2 privacyDialogControllerV22 = privacyDialogControllerV2$onDialogDismissed$1.this$0;
                PrivacyLogger privacyLogger2 = privacyDialogControllerV22.privacyLogger;
                LogLevel logLevel2 = LogLevel.INFO;
                PrivacyLogger$$ExternalSyntheticLambda0 privacyLogger$$ExternalSyntheticLambda02 = new PrivacyLogger$$ExternalSyntheticLambda0(10);
                LogBuffer logBuffer2 = privacyLogger2.buffer;
                logBuffer2.commit(logBuffer2.obtain("PrivacyLog", logLevel2, privacyLogger$$ExternalSyntheticLambda02, null));
                privacyDialogControllerV22.uiEventLogger.log(PrivacyDialogEvent.PRIVACY_DIALOG_DISMISSED);
                privacyDialogControllerV22.dialog = null;
            } else {
                arrayList4.add(new WeakReference(privacyDialogControllerV2$onDialogDismissed$1));
            }
            OngoingPrivacyChip ongoingPrivacyChip = this.$privacyChip;
            if (ongoingPrivacyChip != null) {
                this.this$0.getClass();
                LinearLayout linearLayout = ongoingPrivacyChip.iconsContainer;
                if (!(linearLayout instanceof LaunchableView)) {
                    throw new IllegalArgumentException("A DialogTransitionAnimator.Controller was created from a View that does not implement LaunchableView. This can lead to subtle bugs where the visibility of the View we are launching from is not what we expected.");
                }
                if (linearLayout.getParent() instanceof ViewGroup) {
                    viewDialogTransitionAnimatorController = new ViewDialogTransitionAnimatorController();
                    viewDialogTransitionAnimatorController.source = linearLayout;
                    viewDialogTransitionAnimatorController.cuj = null;
                    viewDialogTransitionAnimatorController.sourceIdentity = linearLayout;
                    VarHandle.storeStoreFence();
                } else {
                    Log.e("DialogTransitionAnimator", "Skipping animation as view " + linearLayout + " is not attached to a ViewGroup", new Exception());
                    viewDialogTransitionAnimatorController = null;
                }
                if (viewDialogTransitionAnimatorController == null) {
                    privacyDialogControllerV2$getPrivacyDialogController$1 = null;
                } else {
                    privacyDialogControllerV2$getPrivacyDialogController$1 = new PrivacyDialogControllerV2$getPrivacyDialogController$1();
                    privacyDialogControllerV2$getPrivacyDialogController$1.$source = ongoingPrivacyChip;
                    privacyDialogControllerV2$getPrivacyDialogController$1.$$delegate_0 = viewDialogTransitionAnimatorController;
                    VarHandle.storeStoreFence();
                }
                if (privacyDialogControllerV2$getPrivacyDialogController$1 == null) {
                    privacyDialogV2.show();
                } else {
                    DialogTransitionAnimator dialogTransitionAnimator = this.this$0.dialogTransitionAnimator;
                    TransitionAnimator.Timings timings = DialogTransitionAnimator.TIMINGS;
                    dialogTransitionAnimator.show(privacyDialogV2, privacyDialogControllerV2$getPrivacyDialogController$1, false);
                }
            } else {
                privacyDialogV2.show();
            }
            PrivacyLogger privacyLogger3 = this.this$0.privacyLogger;
            LogLevel logLevel3 = LogLevel.INFO;
            PrivacyLogger$$ExternalSyntheticLambda0 privacyLogger$$ExternalSyntheticLambda03 = new PrivacyLogger$$ExternalSyntheticLambda0(11);
            LogBuffer logBuffer3 = privacyLogger3.buffer;
            LogMessage logMessageObtain = logBuffer3.obtain("PrivacyLog", logLevel3, privacyLogger$$ExternalSyntheticLambda03, null);
            ((LogMessageImpl) logMessageObtain).str1 = arrayList2.toString();
            logBuffer3.commit(logMessageObtain);
            this.this$0.dialog = privacyDialogV2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02a2  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() {
        /*
            Method dump skipped, instruction units count: 823
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.privacy.PrivacyDialogControllerV2$showDialog$1.run():void");
    }
}
