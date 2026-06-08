package androidx.room;

import android.content.Intent;
import java.lang.invoke.VarHandle;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Pair;
import kotlin.collections.MapsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.flow.SharedFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.internal.ContextScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class InvalidationTracker {
    public final RoomDatabase database;
    public final TriggerBasedInvalidationTracker implementation;
    public MultiInstanceInvalidationClient multiInstanceInvalidationClient;
    public Intent multiInstanceInvalidationIntent;
    public final Map observerMap;
    public final ReentrantLock observerMapLock;
    public final InvalidationTracker$$ExternalSyntheticLambda0 onRefreshCompleted;
    public final InvalidationTracker$$ExternalSyntheticLambda0 onRefreshScheduled;
    public final String[] tableNames;
    public final Object trackerLock;

    public InvalidationTracker(RoomDatabase roomDatabase, Map map, Map map2, String... strArr) {
        this.database = roomDatabase;
        this.tableNames = strArr;
        boolean z = roomDatabase.useTempTrackingTable;
        InvalidationTracker$implementation$1 invalidationTracker$implementation$1 = new InvalidationTracker$implementation$1(1, this, InvalidationTracker.class, "notifyInvalidatedObservers", "notifyInvalidatedObservers(Ljava/util/Set;)V", 0);
        TriggerBasedInvalidationTracker triggerBasedInvalidationTracker = new TriggerBasedInvalidationTracker();
        triggerBasedInvalidationTracker.database = roomDatabase;
        triggerBasedInvalidationTracker.shadowTablesMap = map;
        triggerBasedInvalidationTracker.viewTables = map2;
        triggerBasedInvalidationTracker.useTempTable = z;
        triggerBasedInvalidationTracker.onInvalidatedTablesIds = invalidationTracker$implementation$1;
        int i = 0;
        triggerBasedInvalidationTracker.pendingRefresh = new AtomicBoolean(false);
        triggerBasedInvalidationTracker.onAllowRefresh = new TriggerBasedInvalidationTracker$$ExternalSyntheticLambda2();
        triggerBasedInvalidationTracker.tableIdLookup = new LinkedHashMap();
        int length = strArr.length;
        String[] strArr2 = new String[length];
        for (int i2 = 0; i2 < length; i2++) {
            String str = strArr[i2];
            Locale locale = Locale.ROOT;
            String lowerCase = str.toLowerCase(locale);
            triggerBasedInvalidationTracker.tableIdLookup.put(lowerCase, Integer.valueOf(i2));
            String str2 = (String) triggerBasedInvalidationTracker.shadowTablesMap.get(strArr[i2]);
            String lowerCase2 = str2 != null ? str2.toLowerCase(locale) : null;
            if (lowerCase2 != null) {
                lowerCase = lowerCase2;
            }
            strArr2[i2] = lowerCase;
        }
        triggerBasedInvalidationTracker.tablesNames = strArr2;
        for (Map.Entry entry : ((HashMap) triggerBasedInvalidationTracker.shadowTablesMap).entrySet()) {
            String str3 = (String) entry.getValue();
            Locale locale2 = Locale.ROOT;
            String lowerCase3 = str3.toLowerCase(locale2);
            if (triggerBasedInvalidationTracker.tableIdLookup.containsKey(lowerCase3)) {
                String lowerCase4 = ((String) entry.getKey()).toLowerCase(locale2);
                Map map3 = triggerBasedInvalidationTracker.tableIdLookup;
                map3.put(lowerCase4, MapsKt.getValue(map3, lowerCase3));
            }
        }
        int length2 = strArr2.length;
        ObservedTableStates observedTableStates = new ObservedTableStates();
        observedTableStates.lock = new ReentrantLock();
        observedTableStates.tableObserversCount = new long[length2];
        observedTableStates.tableObservedState = new boolean[length2];
        VarHandle.storeStoreFence();
        triggerBasedInvalidationTracker.observedTableStates = observedTableStates;
        int length3 = strArr2.length;
        ObservedTableVersions observedTableVersions = new ObservedTableVersions();
        observedTableVersions.versions = StateFlowKt.MutableStateFlow(new int[length3]);
        VarHandle.storeStoreFence();
        triggerBasedInvalidationTracker.observedTableVersions = observedTableVersions;
        VarHandle.storeStoreFence();
        this.implementation = triggerBasedInvalidationTracker;
        this.observerMap = new LinkedHashMap();
        this.observerMapLock = new ReentrantLock();
        InvalidationTracker$$ExternalSyntheticLambda0 invalidationTracker$$ExternalSyntheticLambda0 = new InvalidationTracker$$ExternalSyntheticLambda0(i);
        invalidationTracker$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.onRefreshScheduled = invalidationTracker$$ExternalSyntheticLambda0;
        InvalidationTracker$$ExternalSyntheticLambda0 invalidationTracker$$ExternalSyntheticLambda02 = new InvalidationTracker$$ExternalSyntheticLambda0(1);
        invalidationTracker$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.onRefreshCompleted = invalidationTracker$$ExternalSyntheticLambda02;
        Collections.newSetFromMap(new IdentityHashMap());
        this.trackerLock = new Object();
        InvalidationTracker$$ExternalSyntheticLambda0 invalidationTracker$$ExternalSyntheticLambda03 = new InvalidationTracker$$ExternalSyntheticLambda0(2);
        invalidationTracker$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        triggerBasedInvalidationTracker.onAllowRefresh = invalidationTracker$$ExternalSyntheticLambda03;
    }

    public final Flow createFlow(String[] strArr) {
        MultiInstanceInvalidationClient$createFlow$$inlined$mapNotNull$1 multiInstanceInvalidationClient$createFlow$$inlined$mapNotNull$1;
        TriggerBasedInvalidationTracker triggerBasedInvalidationTracker = this.implementation;
        Pair pairValidateTableNames$room_runtime = triggerBasedInvalidationTracker.validateTableNames$room_runtime(strArr);
        String[] strArr2 = (String[]) pairValidateTableNames$room_runtime.component1();
        SafeFlow safeFlowFlow = FlowKt.flow(new TriggerBasedInvalidationTracker$createFlow$1(triggerBasedInvalidationTracker, (int[]) pairValidateTableNames$room_runtime.component2(), true, strArr2, null));
        MultiInstanceInvalidationClient multiInstanceInvalidationClient = this.multiInstanceInvalidationClient;
        if (multiInstanceInvalidationClient != null) {
            SharedFlowImpl sharedFlowImpl = multiInstanceInvalidationClient.invalidatedTables;
            multiInstanceInvalidationClient$createFlow$$inlined$mapNotNull$1 = new MultiInstanceInvalidationClient$createFlow$$inlined$mapNotNull$1();
            multiInstanceInvalidationClient$createFlow$$inlined$mapNotNull$1.$this_unsafeTransform$inlined = sharedFlowImpl;
            multiInstanceInvalidationClient$createFlow$$inlined$mapNotNull$1.$resolvedTableNames$inlined = strArr2;
            VarHandle.storeStoreFence();
        } else {
            multiInstanceInvalidationClient$createFlow$$inlined$mapNotNull$1 = null;
        }
        return multiInstanceInvalidationClient$createFlow$$inlined$mapNotNull$1 != null ? FlowKt.merge(safeFlowFlow, multiInstanceInvalidationClient$createFlow$$inlined$mapNotNull$1) : safeFlowFlow;
    }

    public final void refreshAsync() {
        TriggerBasedInvalidationTracker triggerBasedInvalidationTracker = this.implementation;
        if (triggerBasedInvalidationTracker.pendingRefresh.compareAndSet(false, true)) {
            this.onRefreshScheduled.getClass();
            ContextScope contextScope = triggerBasedInvalidationTracker.database.coroutineScope;
            if (contextScope == null) {
                contextScope = null;
            }
            BuildersKt.launch$default(contextScope, new CoroutineName("Room Invalidation Tracker Refresh"), null, new TriggerBasedInvalidationTracker$refreshInvalidationAsync$3(triggerBasedInvalidationTracker, this.onRefreshCompleted, null), 2);
        }
    }
}
