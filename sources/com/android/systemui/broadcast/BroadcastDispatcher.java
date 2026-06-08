package com.android.systemui.broadcast;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.HandlerExecutor;
import android.os.Looper;
import android.os.Message;
import android.os.UserHandle;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.ArraySet;
import android.util.IndentingPrintWriter;
import android.util.SparseArray;
import androidx.compose.runtime.ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0;
import com.android.internal.util.Preconditions;
import com.android.systemui.Dumpable;
import com.android.systemui.biometrics.data.repository.FacePropertyRepositoryImpl$cameraInfo$1$callback$1$$ExternalSyntheticOutline0;
import com.android.systemui.broadcast.UserBroadcastDispatcher;
import com.android.systemui.broadcast.logging.BroadcastDispatcherLogger;
import com.android.systemui.broadcast.logging.BroadcastDispatcherLogger$$ExternalSyntheticLambda0;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.Executor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.EmptySequence;
import kotlin.sequences.SequencesKt;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BroadcastDispatcher implements Dumpable {
    public final Executor broadcastExecutor;
    public final Looper broadcastLooper;
    public final Context context;
    public final DumpManager dumpManager;
    public final BroadcastDispatcher$handler$1 handler;
    public final BroadcastDispatcherLogger logger;
    public final Executor mainExecutor;
    public final SparseArray receiversByUser = new SparseArray(20);
    public final PendingRemovalStore removalPendingStore;
    public final UserTracker userTracker;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.android.systemui.broadcast.BroadcastDispatcher$broadcastFlow$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ IntentFilter $filter;
        final /* synthetic */ int $flags;
        final /* synthetic */ Function2 $map;
        final /* synthetic */ String $permission;
        final /* synthetic */ UserHandle $user;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(IntentFilter intentFilter, UserHandle userHandle, int i, String str, Function2 function2, Continuation continuation) {
            super(2, continuation);
            this.$filter = intentFilter;
            this.$user = userHandle;
            this.$flags = i;
            this.$permission = str;
            this.$map = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = BroadcastDispatcher.this.new AnonymousClass1(this.$filter, this.$user, this.$flags, this.$permission, this.$map, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v0, types: [android.content.BroadcastReceiver, com.android.systemui.broadcast.BroadcastDispatcher$broadcastFlow$1$receiver$1] */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            final ProducerScope producerScope = (ProducerScope) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final Function2 function2 = this.$map;
                ?? r5 = new BroadcastReceiver() { // from class: com.android.systemui.broadcast.BroadcastDispatcher$broadcastFlow$1$receiver$1
                    @Override // android.content.BroadcastReceiver
                    public final void onReceive(Context context, Intent intent) {
                        ProducerScope producerScope2 = producerScope;
                        Object objMo2676trySendJP2dKIU = ((ProducerCoroutine) producerScope2)._channel.mo2676trySendJP2dKIU(function2.invoke(intent, this));
                        if (objMo2676trySendJP2dKIU instanceof ChannelResult.Failed) {
                            FacePropertyRepositoryImpl$cameraInfo$1$callback$1$$ExternalSyntheticOutline0.m("Failed to send ", "updated state", " - downstream canceled or failed.", "BroadcastDispatcher", ChannelResult.m2678exceptionOrNullimpl(objMo2676trySendJP2dKIU));
                        }
                    }
                };
                BroadcastDispatcher broadcastDispatcher = BroadcastDispatcher.this;
                broadcastDispatcher.registerReceiver(r5, this.$filter, broadcastDispatcher.broadcastExecutor, this.$user, this.$flags, this.$permission);
                BroadcastDispatcher broadcastDispatcher2 = BroadcastDispatcher.this;
                BroadcastDispatcher$broadcastFlow$1$$ExternalSyntheticLambda0 broadcastDispatcher$broadcastFlow$1$$ExternalSyntheticLambda0 = new BroadcastDispatcher$broadcastFlow$1$$ExternalSyntheticLambda0();
                broadcastDispatcher$broadcastFlow$1$$ExternalSyntheticLambda0.f$0 = broadcastDispatcher2;
                broadcastDispatcher$broadcastFlow$1$$ExternalSyntheticLambda0.f$1 = r5;
                VarHandle.storeStoreFence();
                this.L$0 = null;
                this.L$1 = null;
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, broadcastDispatcher$broadcastFlow$1$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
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

    /* JADX WARN: Type inference failed for: r1v2, types: [com.android.systemui.broadcast.BroadcastDispatcher$handler$1] */
    public BroadcastDispatcher(Context context, Executor executor, final Looper looper, Executor executor2, DumpManager dumpManager, BroadcastDispatcherLogger broadcastDispatcherLogger, UserTracker userTracker, PendingRemovalStore pendingRemovalStore) {
        this.context = context;
        this.mainExecutor = executor;
        this.broadcastLooper = looper;
        this.broadcastExecutor = executor2;
        this.dumpManager = dumpManager;
        this.logger = broadcastDispatcherLogger;
        this.userTracker = userTracker;
        this.removalPendingStore = pendingRemovalStore;
        this.handler = new Handler(looper) { // from class: com.android.systemui.broadcast.BroadcastDispatcher$handler$1
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                BroadcastDispatcher broadcastDispatcher = this.this$0;
                PendingRemovalStore pendingRemovalStore2 = broadcastDispatcher.removalPendingStore;
                UserTracker userTracker2 = broadcastDispatcher.userTracker;
                int i = message.what;
                int i2 = 2;
                if (i != 0) {
                    if (i == 1) {
                        int size = broadcastDispatcher.receiversByUser.size();
                        for (int i3 = 0; i3 < size; i3++) {
                            ((UserBroadcastDispatcher) broadcastDispatcher.receiversByUser.valueAt(i3)).unregisterReceiver((BroadcastReceiver) message.obj);
                        }
                        pendingRemovalStore2.clearPendingRemoval((BroadcastReceiver) message.obj, -1);
                        return;
                    }
                    if (i != 2) {
                        super.handleMessage(message);
                        return;
                    }
                    int userId = message.arg1;
                    if (userId == -2) {
                        userId = ((UserTrackerImpl) userTracker2).getUserId();
                    }
                    UserBroadcastDispatcher userBroadcastDispatcher = (UserBroadcastDispatcher) broadcastDispatcher.receiversByUser.get(userId);
                    if (userBroadcastDispatcher != null) {
                        userBroadcastDispatcher.unregisterReceiver((BroadcastReceiver) message.obj);
                    }
                    pendingRemovalStore2.clearPendingRemoval((BroadcastReceiver) message.obj, userId);
                    return;
                }
                ReceiverData receiverData = (ReceiverData) message.obj;
                int i4 = message.arg1;
                int userId2 = receiverData.user.getIdentifier() == -2 ? ((UserTrackerImpl) userTracker2).getUserId() : receiverData.user.getIdentifier();
                if (userId2 < -1) {
                    throw new IllegalStateException(ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(userId2, "Attempting to register receiver for invalid user {", "}"));
                }
                UserBroadcastDispatcher userBroadcastDispatcher2 = (UserBroadcastDispatcher) broadcastDispatcher.receiversByUser.get(userId2, broadcastDispatcher.createUBRForUser(userId2));
                broadcastDispatcher.receiversByUser.put(userId2, userBroadcastDispatcher2);
                Preconditions.checkState(userBroadcastDispatcher2.workerLooper.isCurrentThread(), "This method should only be called from the worker thread (which is expected to be the BroadcastRunning thread)");
                ArrayMap arrayMap = userBroadcastDispatcher2.receiverToActions;
                BroadcastReceiver broadcastReceiver = receiverData.receiver;
                String str = receiverData.permission;
                Object arraySet = arrayMap.get(broadcastReceiver);
                if (arraySet == null) {
                    arraySet = new ArraySet();
                    arrayMap.put(broadcastReceiver, arraySet);
                }
                Collection collection = (Collection) arraySet;
                Iterator<String> itActionsIterator = receiverData.filter.actionsIterator();
                EmptySequence emptySequence = EmptySequence.INSTANCE;
                CollectionsKt__MutableCollectionsKt.addAll(collection, itActionsIterator != null ? SequencesKt.asSequence(itActionsIterator) : emptySequence);
                Iterator<String> itActionsIterator2 = receiverData.filter.actionsIterator();
                while (itActionsIterator2.hasNext()) {
                    String next = itActionsIterator2.next();
                    ArrayMap arrayMap2 = userBroadcastDispatcher2.actionsToActionsReceivers;
                    next.getClass();
                    UserBroadcastDispatcher.ReceiverProperties receiverProperties = new UserBroadcastDispatcher.ReceiverProperties();
                    receiverProperties.action = next;
                    receiverProperties.flags = i4;
                    receiverProperties.permission = str;
                    VarHandle.storeStoreFence();
                    Object objCreateActionReceiver$frameworks__base__packages__SystemUI__android_common__SystemUI_core = arrayMap2.get(receiverProperties);
                    if (objCreateActionReceiver$frameworks__base__packages__SystemUI__android_common__SystemUI_core == null) {
                        objCreateActionReceiver$frameworks__base__packages__SystemUI__android_common__SystemUI_core = userBroadcastDispatcher2.createActionReceiver$frameworks__base__packages__SystemUI__android_common__SystemUI_core(next, str, i4);
                        arrayMap2.put(receiverProperties, objCreateActionReceiver$frameworks__base__packages__SystemUI__android_common__SystemUI_core);
                    }
                    ActionReceiver actionReceiver = (ActionReceiver) objCreateActionReceiver$frameworks__base__packages__SystemUI__android_common__SystemUI_core;
                    actionReceiver.getClass();
                    if (!receiverData.filter.hasAction(actionReceiver.action)) {
                        throw new IllegalArgumentException("Trying to attach to " + actionReceiver.action + " without correct action,receiver: " + receiverData.receiver);
                    }
                    ArraySet arraySet2 = actionReceiver.activeCategories;
                    Iterator<String> itCategoriesIterator = receiverData.filter.categoriesIterator();
                    boolean zAddAll = CollectionsKt__MutableCollectionsKt.addAll(arraySet2, itCategoriesIterator != null ? SequencesKt.asSequence(itCategoriesIterator) : emptySequence);
                    if (actionReceiver.receiverDatas.add(receiverData) && actionReceiver.receiverDatas.size() == 1) {
                        UserBroadcastDispatcher$$ExternalSyntheticLambda0 userBroadcastDispatcher$$ExternalSyntheticLambda0 = actionReceiver.registerAction;
                        IntentFilter intentFilter = new IntentFilter(actionReceiver.action);
                        Iterator it = actionReceiver.activeCategories.iterator();
                        while (it.hasNext()) {
                            intentFilter.addCategory((String) it.next());
                        }
                        userBroadcastDispatcher$$ExternalSyntheticLambda0.invoke(actionReceiver, intentFilter);
                        actionReceiver.registered = true;
                    } else if (zAddAll) {
                        actionReceiver.unregisterAction.invoke(actionReceiver);
                        UserBroadcastDispatcher$$ExternalSyntheticLambda0 userBroadcastDispatcher$$ExternalSyntheticLambda02 = actionReceiver.registerAction;
                        IntentFilter intentFilter2 = new IntentFilter(actionReceiver.action);
                        Iterator it2 = actionReceiver.activeCategories.iterator();
                        while (it2.hasNext()) {
                            intentFilter2.addCategory((String) it2.next());
                        }
                        userBroadcastDispatcher$$ExternalSyntheticLambda02.invoke(actionReceiver, intentFilter2);
                    }
                }
                BroadcastDispatcherLogger broadcastDispatcherLogger2 = userBroadcastDispatcher2.logger;
                int i5 = userBroadcastDispatcher2.userId;
                String string = receiverData.receiver.toString();
                StringBuilder sb = new StringBuilder("");
                if ((i4 & 1) != 0) {
                    sb.append("instant_apps,");
                }
                if ((i4 & 4) != 0) {
                    sb.append("not_exported,");
                }
                if ((i4 & 2) != 0) {
                    sb.append("exported");
                }
                if (sb.length() == 0) {
                    sb.append(i4);
                }
                String string2 = sb.toString();
                LogLevel logLevel = LogLevel.INFO;
                BroadcastDispatcherLogger$$ExternalSyntheticLambda0 broadcastDispatcherLogger$$ExternalSyntheticLambda0 = new BroadcastDispatcherLogger$$ExternalSyntheticLambda0(i2);
                LogBuffer logBuffer = broadcastDispatcherLogger2.buffer;
                LogMessage logMessageObtain = logBuffer.obtain("BroadcastDispatcherLog", logLevel, broadcastDispatcherLogger$$ExternalSyntheticLambda0, null);
                LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
                logMessageImpl.int1 = i5;
                logMessageImpl.str1 = string;
                logMessageImpl.str2 = string2;
                logBuffer.commit(logMessageObtain);
            }
        };
    }

    public static Flow broadcastFlow$default(BroadcastDispatcher broadcastDispatcher, IntentFilter intentFilter, UserHandle userHandle, Function2 function2, int i) {
        if ((i & 2) != 0) {
            userHandle = null;
        }
        UserHandle userHandle2 = userHandle;
        int i2 = (i & 4) != 0 ? 2 : 4;
        broadcastDispatcher.getClass();
        return FlowConflatedKt.conflatedCallbackFlow(broadcastDispatcher.new AnonymousClass1(intentFilter, userHandle2, i2, null, function2, null));
    }

    public static /* synthetic */ void registerReceiver$default(BroadcastDispatcher broadcastDispatcher, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, Executor executor, UserHandle userHandle, int i, int i2) {
        if ((i2 & 4) != 0) {
            executor = null;
        }
        if ((i2 & 8) != 0) {
            userHandle = null;
        }
        if ((i2 & 16) != 0) {
            i = 2;
        }
        broadcastDispatcher.registerReceiver(broadcastReceiver, intentFilter, executor, userHandle, i, (i2 & 32) == 0 ? "android.permission.DUMP" : null);
    }

    public static void registerReceiverWithHandler$default(BroadcastDispatcher broadcastDispatcher, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, Handler handler, UserHandle userHandle, int i) {
        if ((i & 8) != 0) {
            userHandle = broadcastDispatcher.context.getUser();
        }
        broadcastDispatcher.registerReceiver(broadcastReceiver, intentFilter, new HandlerExecutor(handler), userHandle, 2, null);
    }

    public final Flow broadcastFlow(IntentFilter intentFilter, UserHandle userHandle, int i, String str) {
        return FlowConflatedKt.conflatedCallbackFlow(new AnonymousClass1(intentFilter, userHandle, i, str, new BroadcastDispatcher$$ExternalSyntheticLambda0(), null));
    }

    public UserBroadcastDispatcher createUBRForUser(int i) {
        Context context = this.context;
        Looper looper = this.broadcastLooper;
        Executor executor = this.broadcastExecutor;
        UserBroadcastDispatcher userBroadcastDispatcher = new UserBroadcastDispatcher();
        userBroadcastDispatcher.context = context;
        userBroadcastDispatcher.userId = i;
        userBroadcastDispatcher.workerLooper = looper;
        userBroadcastDispatcher.workerExecutor = executor;
        userBroadcastDispatcher.logger = this.logger;
        userBroadcastDispatcher.removalPendingStore = this.removalPendingStore;
        userBroadcastDispatcher.workerHandler = new Handler(looper);
        userBroadcastDispatcher.actionsToActionsReceivers = new ArrayMap();
        userBroadcastDispatcher.receiverToActions = new ArrayMap();
        VarHandle.storeStoreFence();
        return userBroadcastDispatcher;
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("Broadcast dispatcher:");
        PrintWriter indentingPrintWriter = new IndentingPrintWriter(printWriter, "  ");
        indentingPrintWriter.increaseIndent();
        int size = this.receiversByUser.size();
        for (int i = 0; i < size; i++) {
            indentingPrintWriter.println("User " + this.receiversByUser.keyAt(i));
            ((UserBroadcastDispatcher) this.receiversByUser.valueAt(i)).dump(indentingPrintWriter, strArr);
        }
        indentingPrintWriter.println("Pending removal:");
        this.removalPendingStore.dump(indentingPrintWriter, strArr);
        indentingPrintWriter.decreaseIndent();
    }

    public final void registerReceiver(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        registerReceiver$default(this, broadcastReceiver, intentFilter, null, null, 0, 60);
    }

    public final void registerReceiverWithHandler(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, Handler handler) {
        registerReceiverWithHandler$default(this, broadcastReceiver, intentFilter, handler, null, 56);
    }

    public final void unregisterReceiver(BroadcastReceiver broadcastReceiver) {
        PendingRemovalStore pendingRemovalStore = this.removalPendingStore;
        BroadcastDispatcherLogger broadcastDispatcherLogger = pendingRemovalStore.logger;
        broadcastDispatcherLogger.getClass();
        String string = broadcastReceiver.toString();
        LogLevel logLevel = LogLevel.DEBUG;
        BroadcastDispatcherLogger$$ExternalSyntheticLambda0 broadcastDispatcherLogger$$ExternalSyntheticLambda0 = new BroadcastDispatcherLogger$$ExternalSyntheticLambda0(0);
        LogBuffer logBuffer = broadcastDispatcherLogger.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("BroadcastDispatcherLog", logLevel, broadcastDispatcherLogger$$ExternalSyntheticLambda0, null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.int1 = -1;
        logMessageImpl.str1 = string;
        logBuffer.commit(logMessageObtain);
        synchronized (pendingRemovalStore.pendingRemoval) {
            pendingRemovalStore.pendingRemoval.add(-1, broadcastReceiver);
        }
        obtainMessage(1, broadcastReceiver).sendToTarget();
    }

    public final void registerReceiver(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, Executor executor, UserHandle userHandle) {
        registerReceiver$default(this, broadcastReceiver, intentFilter, executor, userHandle, 0, 48);
    }

    public static Flow broadcastFlow$default(BroadcastDispatcher broadcastDispatcher, IntentFilter intentFilter, UserHandle userHandle, int i) {
        UserHandle userHandle2 = (i & 2) != 0 ? null : userHandle;
        int i2 = (i & 4) != 0 ? 2 : 4;
        String str = (i & 8) == 0 ? "com.android.systemui.permission.SELF" : null;
        broadcastDispatcher.getClass();
        return FlowConflatedKt.conflatedCallbackFlow(broadcastDispatcher.new AnonymousClass1(intentFilter, userHandle2, i2, str, new BroadcastDispatcher$$ExternalSyntheticLambda0(), null));
    }

    public final void registerReceiver(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, Executor executor, UserHandle userHandle, int i, String str) {
        StringBuilder sb = new StringBuilder();
        if (intentFilter.countActions() == 0) {
            sb.append("Filter must contain at least one action. ");
        }
        if (intentFilter.countDataAuthorities() != 0) {
            sb.append("Filter cannot contain DataAuthorities. ");
        }
        if (intentFilter.countDataPaths() != 0) {
            sb.append("Filter cannot contain DataPaths. ");
        }
        if (intentFilter.countDataSchemes() != 0) {
            sb.append("Filter cannot contain DataSchemes. ");
        }
        if (intentFilter.countDataTypes() != 0) {
            sb.append("Filter cannot contain DataTypes. ");
        }
        if (intentFilter.getPriority() != 0) {
            sb.append("Filter cannot modify priority. ");
        }
        if (TextUtils.isEmpty(sb)) {
            if (executor == null) {
                executor = this.mainExecutor;
            }
            if (userHandle == null) {
                userHandle = this.context.getUser();
            }
            ReceiverData receiverData = new ReceiverData();
            receiverData.receiver = broadcastReceiver;
            receiverData.filter = intentFilter;
            receiverData.executor = executor;
            receiverData.user = userHandle;
            receiverData.permission = str;
            VarHandle.storeStoreFence();
            obtainMessage(0, i, 0, receiverData).sendToTarget();
            return;
        }
        throw new IllegalArgumentException(sb.toString());
    }
}
