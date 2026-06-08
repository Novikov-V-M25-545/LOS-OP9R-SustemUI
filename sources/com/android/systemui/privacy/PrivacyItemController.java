package com.android.systemui.privacy;

import com.android.systemui.Dumpable;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.privacy.PrivacyConfig;
import com.android.systemui.privacy.logging.PrivacyLogger;
import com.android.systemui.util.DumpUtilsKt;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.android.systemui.util.time.SystemClock;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.function.Predicate;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PrivacyItemController implements Dumpable {
    public final DelayableExecutor bgExecutor;
    public ExecutorImpl.ExecutionToken holdingRunnableCanceler;
    public final MyExecutor internalUiExecutor;
    public boolean listening;
    public final PrivacyLogger logger;
    public final PrivacyItemController$update$1 notifyChanges;
    public final PrivacyItemController$optionsCallback$1 optionsCallback;
    public final PrivacyConfig privacyConfig;
    public final PrivacyItemController$privacyItemMonitorCallback$1 privacyItemMonitorCallback;
    public final Set privacyItemMonitors;
    public final SystemClock systemClock;
    public final PrivacyItemController$updateListAndNotifyChanges$1 updateListAndNotifyChanges;
    public List privacyList = EmptyList.INSTANCE;
    public final List callbacks = new ArrayList();

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface Callback extends PrivacyConfig.Callback {
        void onPrivacyItemsChanged$1(List list);
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ void getTIME_TO_HOLD_INDICATORS$annotations() {
        }

        public static /* synthetic */ void getTIME_TO_HOLD_INDICATORS_FOR_LOCATION$annotations() {
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class MyExecutor implements Executor {
        public DelayableExecutor delegate;
        public ExecutorImpl.ExecutionToken listeningCanceller;
        public /* synthetic */ PrivacyItemController this$0;

        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            ((ExecutorImpl) this.delegate).execute(runnable);
        }

        public final void updateListeningState() {
            ExecutorImpl.ExecutionToken executionToken = this.listeningCanceller;
            if (executionToken != null) {
                executionToken.run();
            }
            DelayableExecutor delayableExecutor = this.delegate;
            PrivacyItemController privacyItemController = this.this$0;
            PrivacyItemController$update$1 privacyItemController$update$1 = new PrivacyItemController$update$1(1);
            privacyItemController$update$1.this$0 = privacyItemController;
            VarHandle.storeStoreFence();
            this.listeningCanceller = delayableExecutor.executeDelayed(privacyItemController$update$1, 0L);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class NotifyChangesToCallback implements Runnable {
        public Callback callback;
        public List list;

        @Override // java.lang.Runnable
        public final void run() {
            Callback callback = this.callback;
            if (callback != null) {
                callback.onPrivacyItemsChanged$1(this.list);
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.privacy.PrivacyItemController$removeCallback$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Predicate {
        public /* synthetic */ WeakReference $callback;

        @Override // java.util.function.Predicate
        public final boolean test(Object obj) {
            Callback callback = (Callback) ((WeakReference) obj).get();
            if (callback != null) {
                return callback.equals(this.$callback.get());
            }
            return true;
        }
    }

    static {
        new Companion(0);
    }

    public PrivacyItemController(DelayableExecutor delayableExecutor, DelayableExecutor delayableExecutor2, PrivacyConfig privacyConfig, Set set, PrivacyLogger privacyLogger, SystemClock systemClock, DumpManager dumpManager) {
        this.bgExecutor = delayableExecutor2;
        this.privacyConfig = privacyConfig;
        this.privacyItemMonitors = set;
        this.logger = privacyLogger;
        this.systemClock = systemClock;
        MyExecutor myExecutor = new MyExecutor();
        myExecutor.this$0 = this;
        myExecutor.delegate = delayableExecutor;
        VarHandle.storeStoreFence();
        this.internalUiExecutor = myExecutor;
        PrivacyItemController$update$1 privacyItemController$update$1 = new PrivacyItemController$update$1(2);
        privacyItemController$update$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.notifyChanges = privacyItemController$update$1;
        PrivacyItemController$updateListAndNotifyChanges$1 privacyItemController$updateListAndNotifyChanges$1 = new PrivacyItemController$updateListAndNotifyChanges$1();
        privacyItemController$updateListAndNotifyChanges$1.this$0 = this;
        privacyItemController$updateListAndNotifyChanges$1.$uiExecutor = delayableExecutor;
        VarHandle.storeStoreFence();
        this.updateListAndNotifyChanges = privacyItemController$updateListAndNotifyChanges$1;
        PrivacyItemController$optionsCallback$1 privacyItemController$optionsCallback$1 = new PrivacyItemController$optionsCallback$1();
        privacyItemController$optionsCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.optionsCallback = privacyItemController$optionsCallback$1;
        PrivacyItemController$privacyItemMonitorCallback$1 privacyItemController$privacyItemMonitorCallback$1 = new PrivacyItemController$privacyItemMonitorCallback$1();
        privacyItemController$privacyItemMonitorCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.privacyItemMonitorCallback = privacyItemController$privacyItemMonitorCallback$1;
        dumpManager.registerNormalDumpable("PrivacyItemController", this);
        privacyConfig.addCallback(privacyItemController$optionsCallback$1);
    }

    public final void addCallback(Callback callback) {
        WeakReference weakReference = new WeakReference(callback);
        this.callbacks.add(weakReference);
        boolean zIsEmpty = this.callbacks.isEmpty();
        MyExecutor myExecutor = this.internalUiExecutor;
        if (!zIsEmpty && !this.listening) {
            myExecutor.updateListeningState();
            return;
        }
        if (this.listening) {
            Callback callback2 = (Callback) weakReference.get();
            List privacyList$frameworks__base__packages__SystemUI__android_common__SystemUI_core = getPrivacyList$frameworks__base__packages__SystemUI__android_common__SystemUI_core();
            NotifyChangesToCallback notifyChangesToCallback = new NotifyChangesToCallback();
            notifyChangesToCallback.callback = callback2;
            notifyChangesToCallback.list = privacyList$frameworks__base__packages__SystemUI__android_common__SystemUI_core;
            VarHandle.storeStoreFence();
            myExecutor.execute(notifyChangesToCallback);
        }
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        PrintWriter printWriterAsIndenting = DumpUtilsKt.asIndenting(printWriter);
        printWriterAsIndenting.println("PrivacyItemController state:");
        printWriterAsIndenting.increaseIndent();
        try {
            printWriterAsIndenting.println("Listening: " + this.listening);
            printWriterAsIndenting.println("Privacy Items:");
            printWriterAsIndenting.increaseIndent();
            try {
                Iterator it = getPrivacyList$frameworks__base__packages__SystemUI__android_common__SystemUI_core().iterator();
                while (it.hasNext()) {
                    printWriterAsIndenting.println(((PrivacyItem) it.next()).toString());
                }
                printWriterAsIndenting.decreaseIndent();
                printWriterAsIndenting.println("Callbacks:");
                printWriterAsIndenting.increaseIndent();
                try {
                    Iterator it2 = this.callbacks.iterator();
                    while (it2.hasNext()) {
                        Callback callback = (Callback) ((WeakReference) it2.next()).get();
                        if (callback != null) {
                            printWriterAsIndenting.println(callback.toString());
                        }
                    }
                    printWriterAsIndenting.decreaseIndent();
                    printWriterAsIndenting.println("PrivacyItemMonitors:");
                    printWriterAsIndenting.increaseIndent();
                    try {
                        Iterator it3 = this.privacyItemMonitors.iterator();
                        while (it3.hasNext()) {
                            ((AppOpsPrivacyItemMonitor) it3.next()).dump(printWriterAsIndenting, strArr);
                        }
                        printWriterAsIndenting.decreaseIndent();
                        printWriterAsIndenting.flush();
                    } finally {
                    }
                } finally {
                }
            } finally {
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final boolean getLocationAvailable() {
        this.privacyConfig.getClass();
        return false;
    }

    public final synchronized List getPrivacyList$frameworks__base__packages__SystemUI__android_common__SystemUI_core() {
        return CollectionsKt.toList(this.privacyList);
    }

    public final void removeCallback(Callback callback) {
        WeakReference weakReference = new WeakReference(callback);
        List list = this.callbacks;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$callback = weakReference;
        VarHandle.storeStoreFence();
        ((ArrayList) list).removeIf(anonymousClass1);
        if (this.callbacks.isEmpty()) {
            this.internalUiExecutor.updateListeningState();
        }
    }

    public final void update$4$1() {
        PrivacyItemController$update$1 privacyItemController$update$1 = new PrivacyItemController$update$1(0);
        privacyItemController$update$1.this$0 = this;
        VarHandle.storeStoreFence();
        ((ExecutorImpl) this.bgExecutor).execute(privacyItemController$update$1);
    }

    public static /* synthetic */ void getPrivacyList$frameworks__base__packages__SystemUI__android_common__SystemUI_core$annotations() {
    }
}
