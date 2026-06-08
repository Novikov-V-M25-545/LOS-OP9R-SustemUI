package com.android.systemui.demomode;

import android.content.Context;
import android.os.Bundle;
import androidx.compose.foundation.gestures.ContentInViewNode$Request$$ExternalSyntheticOutline0;
import androidx.constraintlayout.motion.widget.MotionLayout$$ExternalSyntheticOutline0;
import com.android.keyguard.ActiveUnlockConfig$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.statusbar.policy.CallbackController;
import com.android.systemui.util.Assert;
import com.android.systemui.util.settings.GlobalSettings;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.io.IOException;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DemoModeController implements CallbackController, Dumpable {
    public BroadcastDispatcher broadcastDispatcher;
    public Context context;
    public DumpManager dumpManager;
    public GlobalSettings globalSettings;
    public boolean initialized;
    public boolean isInDemoMode;
    public Map receiverMap;
    public List receivers;
    public DemoModeController$tracker$1 tracker;

    /* JADX INFO: renamed from: com.android.systemui.demomode.DemoModeController$demoFlowForCommand$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $command;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, Continuation continuation) {
            super(2, continuation);
            this.$command = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = DemoModeController.this.new AnonymousClass1(this.$command, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ProducerScope producerScope = (ProducerScope) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String str = this.$command;
                DemoModeController$demoFlowForCommand$1$callback$1 demoModeController$demoFlowForCommand$1$callback$1 = new DemoModeController$demoFlowForCommand$1$callback$1();
                demoModeController$demoFlowForCommand$1$callback$1.$command = str;
                demoModeController$demoFlowForCommand$1$callback$1.$$this$conflatedCallbackFlow = producerScope;
                VarHandle.storeStoreFence();
                DemoModeController.this.addCallback((DemoMode) demoModeController$demoFlowForCommand$1$callback$1);
                DemoModeController demoModeController = DemoModeController.this;
                DemoModeController$demoFlowForCommand$1$$ExternalSyntheticLambda0 demoModeController$demoFlowForCommand$1$$ExternalSyntheticLambda0 = new DemoModeController$demoFlowForCommand$1$$ExternalSyntheticLambda0();
                demoModeController$demoFlowForCommand$1$$ExternalSyntheticLambda0.f$0 = demoModeController;
                demoModeController$demoFlowForCommand$1$$ExternalSyntheticLambda0.f$1 = demoModeController$demoFlowForCommand$1$callback$1;
                VarHandle.storeStoreFence();
                this.L$0 = null;
                this.L$1 = null;
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, demoModeController$demoFlowForCommand$1$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public final Flow demoFlowForCommand() {
        return FlowConflatedKt.conflatedCallbackFlow(new AnonymousClass1("network", null));
    }

    public final void dispatchDemoCommand(Bundle bundle, String str) {
        Assert.isMainThread();
        if (this.tracker.isDemoModeAvailable) {
            if (Intrinsics.areEqual(str, "enter")) {
                enterDemoMode();
            } else if (Intrinsics.areEqual(str, "exit")) {
                exitDemoMode$1();
            } else if (!this.isInDemoMode) {
                enterDemoMode();
            }
            Object obj = this.receiverMap.get(str);
            obj.getClass();
            Iterator it = ((Iterable) obj).iterator();
            while (it.hasNext()) {
                ((DemoMode) it.next()).dispatchDemoCommand(bundle, str);
            }
        }
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) throws IOException {
        List list;
        printWriter.println("DemoModeController state -");
        ActiveUnlockConfig$$ExternalSyntheticOutline0.m(printWriter, "  isInDemoMode=", this.isInDemoMode);
        ActiveUnlockConfig$$ExternalSyntheticOutline0.m(printWriter, "  isDemoModeAllowed=", this.tracker.isDemoModeAvailable);
        synchronized (this) {
            list = CollectionsKt.toList(this.receivers);
        }
        final int i = 0;
        printWriter.println("  receivers=[" + CollectionsKt.joinToString$default(list, ", ", null, null, new Function1() { // from class: com.android.systemui.demomode.DemoModeController$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                DemoMode demoMode = (DemoMode) obj;
                switch (i) {
                    case 0:
                        if (!demoMode.getClass().isAnonymousClass()) {
                        }
                        break;
                    default:
                        if (!demoMode.getClass().isAnonymousClass()) {
                        }
                        break;
                }
                return demoMode.getClass().getSimpleName();
            }
        }, 30) + "]");
        printWriter.println("  receiverMap= [");
        for (Map.Entry entry : this.receiverMap.entrySet()) {
            String str = (String) entry.getKey();
            List list2 = (List) entry.getValue();
            final int i2 = 1;
            printWriter.println(MotionLayout$$ExternalSyntheticOutline0.m("    ", str, " : [", CollectionsKt.joinToString$default(list2, ", ", null, null, new Function1() { // from class: com.android.systemui.demomode.DemoModeController$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    DemoMode demoMode = (DemoMode) obj;
                    switch (i2) {
                        case 0:
                            if (!demoMode.getClass().isAnonymousClass()) {
                            }
                            break;
                        default:
                            if (!demoMode.getClass().isAnonymousClass()) {
                            }
                            break;
                    }
                    return demoMode.getClass().getSimpleName();
                }
            }, 30), "]"));
        }
        printWriter.println(" ]");
    }

    public final void enterDemoMode() {
        List list;
        this.isInDemoMode = true;
        Assert.isMainThread();
        synchronized (this) {
            list = CollectionsKt.toList(this.receivers);
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((DemoModeCommandReceiver) it.next()).onDemoModeStarted();
        }
    }

    public final void exitDemoMode$1() {
        List list;
        this.isInDemoMode = false;
        Assert.isMainThread();
        synchronized (this) {
            list = CollectionsKt.toList(this.receivers);
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((DemoModeCommandReceiver) it.next()).onDemoModeFinished();
        }
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void addCallback(DemoMode demoMode) {
        List<String> listDemoCommands = demoMode.demoCommands();
        listDemoCommands.getClass();
        for (String str : listDemoCommands) {
            if (!this.receiverMap.containsKey(str)) {
                throw new IllegalStateException(ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Command (", str, ") not recognized. See DemoMode.java for valid commands"));
            }
            Object obj = this.receiverMap.get(str);
            obj.getClass();
            ((List) obj).add(demoMode);
        }
        synchronized (this) {
            this.receivers.add(demoMode);
        }
        if (this.isInDemoMode) {
            demoMode.onDemoModeStarted();
        }
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void removeCallback(DemoMode demoMode) {
        synchronized (this) {
            try {
                Iterator it = demoMode.demoCommands().iterator();
                while (it.hasNext()) {
                    Object obj = this.receiverMap.get((String) it.next());
                    obj.getClass();
                    ((List) obj).remove(demoMode);
                }
                this.receivers.remove(demoMode);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
