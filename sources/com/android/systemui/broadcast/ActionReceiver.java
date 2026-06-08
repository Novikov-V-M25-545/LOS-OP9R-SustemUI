package com.android.systemui.broadcast;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.ArraySet;
import android.util.IndentingPrintWriter;
import androidx.constraintlayout.motion.widget.MotionLayout$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.broadcast.logging.BroadcastDispatcherLogger;
import com.android.systemui.broadcast.logging.BroadcastDispatcherLogger$$ExternalSyntheticLambda0;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ActionReceiver extends BroadcastReceiver implements Dumpable {
    public static final AtomicInteger index = new AtomicInteger(0);
    public String action;
    public ArraySet activeCategories;
    public BroadcastDispatcherLogger logger;
    public ArraySet receiverDatas;
    public UserBroadcastDispatcher$$ExternalSyntheticLambda0 registerAction;
    public boolean registered;
    public Function2 testPendingRemovalAction;
    public UserBroadcastDispatcher$$ExternalSyntheticLambda1 unregisterAction;
    public int userId;
    public Executor workerExecutor;

    /* JADX INFO: renamed from: com.android.systemui.broadcast.ActionReceiver$onReceive$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ Context $context;
        public /* synthetic */ int $id;
        public /* synthetic */ Intent $intent;
        public /* synthetic */ ActionReceiver this$0;

        @Override // java.lang.Runnable
        public final void run() {
            ActionReceiver actionReceiver = this.this$0;
            ArraySet<ReceiverData> arraySet = actionReceiver.receiverDatas;
            Intent intent = this.$intent;
            Context context = this.$context;
            int i = this.$id;
            for (ReceiverData receiverData : arraySet) {
                if (receiverData.filter.matchCategories(intent.getCategories()) == null && !((Boolean) actionReceiver.testPendingRemovalAction.invoke(receiverData.receiver, Integer.valueOf(actionReceiver.userId))).booleanValue()) {
                    Executor executor = receiverData.executor;
                    ActionReceiver$onReceive$1$1$1 actionReceiver$onReceive$1$1$1 = new ActionReceiver$onReceive$1$1$1();
                    actionReceiver$onReceive$1$1$1.$it = receiverData;
                    actionReceiver$onReceive$1$1$1.this$0 = actionReceiver;
                    actionReceiver$onReceive$1$1$1.$context = context;
                    actionReceiver$onReceive$1$1$1.$intent = intent;
                    actionReceiver$onReceive$1$1$1.$id = i;
                    VarHandle.storeStoreFence();
                    executor.execute(actionReceiver$onReceive$1$1$1);
                }
            }
        }
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        if (printWriter instanceof IndentingPrintWriter) {
            ((IndentingPrintWriter) printWriter).increaseIndent();
        }
        printWriter.println("Registered: " + this.registered);
        printWriter.println("Receivers:");
        boolean z = printWriter instanceof IndentingPrintWriter;
        if (z) {
            ((IndentingPrintWriter) printWriter).increaseIndent();
        }
        Iterator it = this.receiverDatas.iterator();
        while (it.hasNext()) {
            printWriter.println(((ReceiverData) it.next()).receiver);
        }
        if (z) {
            ((IndentingPrintWriter) printWriter).decreaseIndent();
        }
        printWriter.println("Categories: ".concat(CollectionsKt.joinToString$default(this.activeCategories, ", ", null, null, null, 62)));
        if (z) {
            ((IndentingPrintWriter) printWriter).decreaseIndent();
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (!Intrinsics.areEqual(intent.getAction(), this.action)) {
            throw new IllegalStateException(MotionLayout$$ExternalSyntheticOutline0.m("Received intent for ", intent.getAction(), " in receiver for ", this.action, "}"));
        }
        int andIncrement = index.getAndIncrement();
        BroadcastDispatcherLogger broadcastDispatcherLogger = this.logger;
        int i = this.userId;
        broadcastDispatcherLogger.getClass();
        String string = intent.toString();
        LogLevel logLevel = LogLevel.INFO;
        BroadcastDispatcherLogger$$ExternalSyntheticLambda0 broadcastDispatcherLogger$$ExternalSyntheticLambda0 = new BroadcastDispatcherLogger$$ExternalSyntheticLambda0(7);
        LogBuffer logBuffer = broadcastDispatcherLogger.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("BroadcastDispatcherLog", logLevel, broadcastDispatcherLogger$$ExternalSyntheticLambda0, null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.int1 = andIncrement;
        logMessageImpl.int2 = i;
        logMessageImpl.str1 = string;
        logBuffer.commit(logMessageObtain);
        Executor executor = this.workerExecutor;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$intent = intent;
        anonymousClass1.$context = context;
        anonymousClass1.$id = andIncrement;
        VarHandle.storeStoreFence();
        executor.execute(anonymousClass1);
    }
}
