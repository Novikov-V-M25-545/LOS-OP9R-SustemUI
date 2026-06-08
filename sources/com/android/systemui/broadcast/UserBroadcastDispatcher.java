package com.android.systemui.broadcast;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.ArrayMap;
import android.util.ArraySet;
import android.util.IndentingPrintWriter;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.foundation.content.MediaType$$ExternalSyntheticOutline0;
import androidx.compose.foundation.gestures.ContentInViewNode$Request$$ExternalSyntheticOutline0;
import androidx.constraintlayout.motion.widget.MotionLayout$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0;
import com.android.internal.util.Preconditions;
import com.android.systemui.Dumpable;
import com.android.systemui.broadcast.logging.BroadcastDispatcherLogger;
import com.android.systemui.broadcast.logging.BroadcastDispatcherLogger$$ExternalSyntheticLambda0;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class UserBroadcastDispatcher implements Dumpable {
    public ArrayMap actionsToActionsReceivers;
    public Context context;
    public BroadcastDispatcherLogger logger;
    public ArrayMap receiverToActions;
    public PendingRemovalStore removalPendingStore;
    public int userId;
    public Executor workerExecutor;
    public Handler workerHandler;
    public Looper workerLooper;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ReceiverProperties {
        public String action;
        public int flags;
        public String permission;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ReceiverProperties)) {
                return false;
            }
            ReceiverProperties receiverProperties = (ReceiverProperties) obj;
            return Intrinsics.areEqual(this.action, receiverProperties.action) && this.flags == receiverProperties.flags && Intrinsics.areEqual(this.permission, receiverProperties.permission);
        }

        public final int hashCode() {
            int iM = KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.flags, this.action.hashCode() * 31, 31);
            String str = this.permission;
            return iM + (str == null ? 0 : str.hashCode());
        }

        public final String toString() {
            String str = this.action;
            int i = this.flags;
            return MediaType$$ExternalSyntheticOutline0.m(ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0.m791m(i, "ReceiverProperties(action=", str, ", flags=", ", permission="), this.permission, ")");
        }
    }

    static {
        new AtomicInteger(0);
    }

    public ActionReceiver createActionReceiver$frameworks__base__packages__SystemUI__android_common__SystemUI_core(String str, String str2, int i) {
        int i2 = this.userId;
        UserBroadcastDispatcher$$ExternalSyntheticLambda0 userBroadcastDispatcher$$ExternalSyntheticLambda0 = new UserBroadcastDispatcher$$ExternalSyntheticLambda0();
        userBroadcastDispatcher$$ExternalSyntheticLambda0.f$0 = str;
        userBroadcastDispatcher$$ExternalSyntheticLambda0.f$1 = this;
        userBroadcastDispatcher$$ExternalSyntheticLambda0.f$2 = str2;
        userBroadcastDispatcher$$ExternalSyntheticLambda0.f$3 = i;
        VarHandle.storeStoreFence();
        UserBroadcastDispatcher$$ExternalSyntheticLambda1 userBroadcastDispatcher$$ExternalSyntheticLambda1 = new UserBroadcastDispatcher$$ExternalSyntheticLambda1();
        userBroadcastDispatcher$$ExternalSyntheticLambda1.f$0 = str;
        userBroadcastDispatcher$$ExternalSyntheticLambda1.f$1 = this;
        VarHandle.storeStoreFence();
        Executor executor = this.workerExecutor;
        BroadcastDispatcherLogger broadcastDispatcherLogger = this.logger;
        UserBroadcastDispatcher$createActionReceiver$3 userBroadcastDispatcher$createActionReceiver$3 = new UserBroadcastDispatcher$createActionReceiver$3(2, this.removalPendingStore, PendingRemovalStore.class, "isPendingRemoval", "isPendingRemoval(Landroid/content/BroadcastReceiver;I)Z", 0);
        ActionReceiver actionReceiver = new ActionReceiver();
        actionReceiver.action = str;
        actionReceiver.userId = i2;
        actionReceiver.registerAction = userBroadcastDispatcher$$ExternalSyntheticLambda0;
        actionReceiver.unregisterAction = userBroadcastDispatcher$$ExternalSyntheticLambda1;
        actionReceiver.workerExecutor = executor;
        actionReceiver.logger = broadcastDispatcherLogger;
        actionReceiver.testPendingRemovalAction = userBroadcastDispatcher$createActionReceiver$3;
        actionReceiver.receiverDatas = new ArraySet();
        actionReceiver.activeCategories = new ArraySet();
        VarHandle.storeStoreFence();
        return actionReceiver;
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        boolean z = printWriter instanceof IndentingPrintWriter;
        if (z) {
            ((IndentingPrintWriter) printWriter).increaseIndent();
        }
        for (Map.Entry entry : this.actionsToActionsReceivers.entrySet()) {
            ReceiverProperties receiverProperties = (ReceiverProperties) entry.getKey();
            ActionReceiver actionReceiver = (ActionReceiver) entry.getValue();
            String str = receiverProperties.action;
            int i = receiverProperties.flags;
            StringBuilder sb = new StringBuilder("");
            if ((i & 1) != 0) {
                sb.append("instant_apps,");
            }
            if ((i & 4) != 0) {
                sb.append("not_exported,");
            }
            if ((i & 2) != 0) {
                sb.append("exported");
            }
            if (sb.length() == 0) {
                sb.append(i);
            }
            String string = sb.toString();
            String str2 = receiverProperties.permission;
            String strM = "):";
            if (str2 != null) {
                strM = ContentInViewNode$Request$$ExternalSyntheticOutline0.m(":", str2, "):");
            }
            printWriter.println(MotionLayout$$ExternalSyntheticOutline0.m("(", str, ": ", string, strM));
            actionReceiver.dump(printWriter, strArr);
        }
        if (z) {
            ((IndentingPrintWriter) printWriter).decreaseIndent();
        }
    }

    public final boolean isReceiverReferenceHeld$frameworks__base__packages__SystemUI__android_common__SystemUI_core(BroadcastReceiver broadcastReceiver) {
        Collection collectionValues = this.actionsToActionsReceivers.values();
        if (!collectionValues.isEmpty()) {
            Iterator it = collectionValues.iterator();
            while (it.hasNext()) {
                ArraySet arraySet = ((ActionReceiver) it.next()).receiverDatas;
                if (arraySet == null || !arraySet.isEmpty()) {
                    Iterator it2 = arraySet.iterator();
                    while (it2.hasNext()) {
                        if (Intrinsics.areEqual(((ReceiverData) it2.next()).receiver, broadcastReceiver)) {
                            return true;
                        }
                    }
                }
            }
        }
        return this.receiverToActions.containsKey(broadcastReceiver);
    }

    public final void unregisterReceiver(BroadcastReceiver broadcastReceiver) {
        Preconditions.checkState(this.workerLooper.isCurrentThread(), "This method should only be called from the worker thread (which is expected to be the BroadcastRunning thread)");
        for (String str : (Iterable) this.receiverToActions.getOrDefault(broadcastReceiver, new LinkedHashSet())) {
            for (Map.Entry entry : this.actionsToActionsReceivers.entrySet()) {
                ReceiverProperties receiverProperties = (ReceiverProperties) entry.getKey();
                ActionReceiver actionReceiver = (ActionReceiver) entry.getValue();
                if (receiverProperties.action.equals(str)) {
                    Iterator it = actionReceiver.receiverDatas.iterator();
                    boolean z = false;
                    while (it.hasNext()) {
                        if (Intrinsics.areEqual(((ReceiverData) it.next()).receiver, broadcastReceiver)) {
                            it.remove();
                            z = true;
                        }
                    }
                    if (z && actionReceiver.receiverDatas.isEmpty() && actionReceiver.registered) {
                        actionReceiver.unregisterAction.invoke(actionReceiver);
                        actionReceiver.registered = false;
                        actionReceiver.activeCategories.clear();
                    }
                }
            }
        }
        this.receiverToActions.remove(broadcastReceiver);
        BroadcastDispatcherLogger broadcastDispatcherLogger = this.logger;
        int i = this.userId;
        String string = broadcastReceiver.toString();
        LogLevel logLevel = LogLevel.INFO;
        BroadcastDispatcherLogger$$ExternalSyntheticLambda0 broadcastDispatcherLogger$$ExternalSyntheticLambda0 = new BroadcastDispatcherLogger$$ExternalSyntheticLambda0(3);
        LogBuffer logBuffer = broadcastDispatcherLogger.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("BroadcastDispatcherLog", logLevel, broadcastDispatcherLogger$$ExternalSyntheticLambda0, null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.int1 = i;
        logMessageImpl.str1 = string;
        logBuffer.commit(logMessageObtain);
    }

    public static /* synthetic */ void getActionsToActionsReceivers$frameworks__base__packages__SystemUI__android_common__SystemUI_core$annotations() {
    }
}
