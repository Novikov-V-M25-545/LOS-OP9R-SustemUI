package com.android.systemui.communal.data.repository;

import android.app.smartspace.SmartspaceTarget;
import android.widget.RemoteViews;
import com.android.systemui.communal.data.model.CommunalSmartspaceTimer;
import com.android.systemui.communal.smartspace.CommunalSmartspaceController;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;
import com.android.systemui.plugins.BcSmartspaceDataPlugin;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.impl.SystemClockImpl;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptyList;
import kotlin.collections.MapsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CommunalSmartspaceRepositoryImpl implements BcSmartspaceDataPlugin.SmartspaceTargetListener {
    public static final Companion Companion = new Companion();
    public final StateFlowImpl _timers;
    public final CommunalSmartspaceController communalSmartspaceController;
    public final Logger logger;
    public final SystemClock systemClock;
    public Map targetCreationTimes;
    public final StateFlowImpl timers;
    public final Executor uiExecutor;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Companion {
        public final String stableId(String str) {
            return CollectionsKt.joinToString$default(CollectionsKt.take(StringsKt.split$default(str, new String[]{"-"}, 6), 2), "-", null, null, null, 62);
        }
    }

    public CommunalSmartspaceRepositoryImpl(CommunalSmartspaceController communalSmartspaceController, Executor executor, SystemClock systemClock, LogBuffer logBuffer) {
        this.communalSmartspaceController = communalSmartspaceController;
        this.uiExecutor = executor;
        this.systemClock = systemClock;
        this.logger = new Logger(logBuffer, "CommunalSmartspaceRepository");
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(EmptyList.INSTANCE);
        this._timers = stateFlowImplMutableStateFlow;
        this.timers = stateFlowImplMutableStateFlow;
        this.targetCreationTimes = MapsKt.emptyMap();
    }

    @Override // com.android.systemui.plugins.BcSmartspaceDataPlugin.SmartspaceTargetListener
    public final void onSmartspaceTargetsUpdated(List list) {
        List arrayList;
        long jCurrentTimeMillis;
        if (list != null) {
            arrayList = new ArrayList();
            for (Object obj : list) {
                if (obj instanceof SmartspaceTarget) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = EmptyList.INSTANCE;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            SmartspaceTarget smartspaceTarget = (SmartspaceTarget) obj2;
            if (smartspaceTarget.getFeatureType() == 21 && smartspaceTarget.getRemoteViews() != null) {
                arrayList2.add(obj2);
            }
        }
        int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
        if (iMapCapacity < 16) {
            iMapCapacity = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj3 = arrayList2.get(i);
            i++;
            linkedHashMap.put(Companion.stableId(((SmartspaceTarget) obj3).getSmartspaceTargetId()), obj3);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key = entry.getKey();
            Long l = (Long) this.targetCreationTimes.get((String) entry.getKey());
            if (l != null) {
                jCurrentTimeMillis = l.longValue();
            } else {
                ((SystemClockImpl) this.systemClock).getClass();
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            linkedHashMap2.put(key, Long.valueOf(jCurrentTimeMillis));
        }
        this.targetCreationTimes = linkedHashMap2;
        ArrayList arrayList3 = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            String str = (String) entry2.getKey();
            SmartspaceTarget smartspaceTarget2 = (SmartspaceTarget) entry2.getValue();
            Object obj4 = this.targetCreationTimes.get(str);
            obj4.getClass();
            long jLongValue = ((Number) obj4).longValue();
            RemoteViews remoteViews = smartspaceTarget2.getRemoteViews();
            remoteViews.getClass();
            CommunalSmartspaceTimer communalSmartspaceTimer = new CommunalSmartspaceTimer();
            communalSmartspaceTimer.smartspaceTargetId = str;
            communalSmartspaceTimer.createdTimestampMillis = jLongValue;
            communalSmartspaceTimer.remoteViews = remoteViews;
            VarHandle.storeStoreFence();
            arrayList3.add(communalSmartspaceTimer);
        }
        StateFlowImpl stateFlowImpl = this._timers;
        if (!arrayList3.equals(stateFlowImpl.getValue())) {
            CommunalSmartspaceRepositoryImpl$$ExternalSyntheticLambda0 communalSmartspaceRepositoryImpl$$ExternalSyntheticLambda0 = new CommunalSmartspaceRepositoryImpl$$ExternalSyntheticLambda0();
            LogLevel logLevel = LogLevel.DEBUG;
            Logger logger = this.logger;
            LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), logLevel, communalSmartspaceRepositoryImpl$$ExternalSyntheticLambda0, null);
            logMessageObtain.setStr1(arrayList3.toString());
            logger.getBuffer().commit(logMessageObtain);
        }
        stateFlowImpl.getClass();
        stateFlowImpl.updateState(null, arrayList3);
    }
}
