package com.android.systemui.statusbar.notification.headsup;

import android.app.Notification;
import android.os.Handler;
import android.service.notification.StatusBarNotification;
import androidx.compose.foundation.text.input.TextUndoManager$$ExternalSyntheticOutline0;
import androidx.media3.common.TrackGroup$$ExternalSyntheticOutline0;
import com.android.internal.logging.UiEventLogger;
import com.android.keyguard.logging.BiometricMessageDeferralLogger$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.BiometricUnlockLogger$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.notification.NotificationUtils;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManagerImpl;
import java.io.IOException;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AvalancheController implements Dumpable {
    public final Handler bgHandler;
    public HeadsUpManagerImpl.HeadsUpEntry headsUpEntryShowing;
    public final HeadsUpManagerLogger headsUpManagerLogger;
    public final UiEventLogger uiEventLogger;
    public Function0 baseEntryMapStr = new AvalancheController$$ExternalSyntheticLambda0();
    public boolean enableAtRuntime = true;
    public String previousHunKey = "";
    public List headsUpEntryShowingRunnableList = new ArrayList();
    public final List nextList = new ArrayList();
    public final Map nextMap = new HashMap();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ThrottleEvent implements UiEventLogger.UiEventEnum {
        public static final /* synthetic */ ThrottleEvent[] $VALUES;
        public static final ThrottleEvent AVALANCHE_THROTTLING_HUN_DROPPED;
        public static final ThrottleEvent AVALANCHE_THROTTLING_HUN_REMOVED;
        public static final ThrottleEvent AVALANCHE_THROTTLING_HUN_SHOWN;
        private final int id;

        static {
            ThrottleEvent throttleEvent = new ThrottleEvent("AVALANCHE_THROTTLING_HUN_SHOWN", 0, 1821);
            AVALANCHE_THROTTLING_HUN_SHOWN = throttleEvent;
            ThrottleEvent throttleEvent2 = new ThrottleEvent("AVALANCHE_THROTTLING_HUN_DROPPED", 1, 1822);
            AVALANCHE_THROTTLING_HUN_DROPPED = throttleEvent2;
            ThrottleEvent throttleEvent3 = new ThrottleEvent("AVALANCHE_THROTTLING_HUN_REMOVED", 2, 1823);
            AVALANCHE_THROTTLING_HUN_REMOVED = throttleEvent3;
            ThrottleEvent[] throttleEventArr = {throttleEvent, throttleEvent2, throttleEvent3};
            $VALUES = throttleEventArr;
            EnumEntriesKt.enumEntries(throttleEventArr);
        }

        public ThrottleEvent(String str, int i, int i2) {
            this.id = i2;
        }

        public static ThrottleEvent valueOf(String str) {
            return (ThrottleEvent) Enum.valueOf(ThrottleEvent.class, str);
        }

        public static ThrottleEvent[] values() {
            return (ThrottleEvent[]) $VALUES.clone();
        }

        public final int getId() {
            return this.id;
        }
    }

    public AvalancheController(DumpManager dumpManager, UiEventLogger uiEventLogger, HeadsUpManagerLogger headsUpManagerLogger, Handler handler) {
        this.uiEventLogger = uiEventLogger;
        this.headsUpManagerLogger = headsUpManagerLogger;
        this.bgHandler = handler;
        new HashMap();
        dumpManager.registerNormalDumpable("AvalancheController", this);
    }

    public static String getKey(HeadsUpManagerImpl.HeadsUpEntry headsUpEntry) {
        if (headsUpEntry == null) {
            return "HeadsUpEntry null";
        }
        NotificationEntry notificationEntry = headsUpEntry.mEntry;
        return notificationEntry == null ? "HeadsUpEntry.mEntry null" : notificationEntry.key;
    }

    public final void addToNext(HeadsUpManagerImpl.HeadsUpEntry headsUpEntry, Runnable runnable) {
        this.nextMap.put(headsUpEntry, CollectionsKt__CollectionsKt.arrayListOf(runnable));
        this.nextList.add(headsUpEntry);
        NotificationEntry notificationEntry = headsUpEntry.mEntry;
        LogBuffer logBuffer = this.headsUpManagerLogger.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("HeadsUpManager", LogLevel.INFO, new HeadsUpManagerLogger$$ExternalSyntheticLambda0(0), null);
        ((LogMessageImpl) logMessageObtain).str1 = notificationEntry != null ? NotificationUtils.logKey(notificationEntry) : null;
        logBuffer.commit(logMessageObtain);
    }

    public final String checkReplaceCurrentHun(HeadsUpManagerImpl.HeadsUpEntry headsUpEntry) {
        boolean z;
        HeadsUpManagerImpl.HeadsUpEntry headsUpEntry2;
        StatusBarNotification statusBarNotification;
        Notification notification;
        NotificationEntry notificationEntry = headsUpEntry.mEntry;
        String strM = null;
        boolean z2 = true;
        if (((notificationEntry == null || (statusBarNotification = notificationEntry.mSbn) == null || (notification = statusBarNotification.getNotification()) == null) ? null : notification.fullScreenIntent) != null) {
            strM = "next has FSI";
            z = true;
        } else {
            z = false;
        }
        NotificationEntry notificationEntry2 = headsUpEntry.mEntry;
        if (notificationEntry2 != null) {
            Notification notification2 = notificationEntry2.mSbn.getNotification();
            if ((notification2.isStyle(Notification.CallStyle.class) && notification2.extras.getInt("android.callType") == 1) || (notificationEntry2.mSbn.isOngoing() && "call".equals(notification2.category))) {
                strM = TextUndoManager$$ExternalSyntheticOutline0.m(strM, " next is critical call");
                z = true;
            }
        }
        if (headsUpEntry.mRequestedPinnedStatus == PinnedStatus.PinnedByUser) {
            strM = TextUndoManager$$ExternalSyntheticOutline0.m(strM, " next is PinnedByUser");
        } else {
            z2 = z;
        }
        if (strM != null && (headsUpEntry2 = this.headsUpEntryShowing) != null) {
            headsUpEntry2.updateEntry(false, false, z2, strM);
        }
        return strM;
    }

    public final void delete(HeadsUpManagerImpl.HeadsUpEntry headsUpEntry, Runnable runnable, String str) {
        String strConcat;
        boolean zIsEnabled = isEnabled();
        String key = getKey(headsUpEntry);
        int i = 0;
        HeadsUpManagerLogger headsUpManagerLogger = this.headsUpManagerLogger;
        if (!zIsEnabled) {
            runnable.run();
            headsUpManagerLogger.logAvalancheDelete(str, key, "NOT ENABLED, run runnable. ".concat(getStateStr()), false);
            return;
        }
        if (headsUpEntry == null) {
            runnable.run();
            headsUpManagerLogger.logAvalancheDelete(str, key, "Entry NULL, run runnable. ".concat(getStateStr()), true);
            return;
        }
        if (this.nextMap.containsKey(headsUpEntry)) {
            if (this.nextMap.containsKey(headsUpEntry)) {
                this.nextMap.remove(headsUpEntry);
            }
            if (this.nextList.contains(headsUpEntry)) {
                this.nextList.remove(headsUpEntry);
            }
            this.uiEventLogger.log(ThrottleEvent.AVALANCHE_THROTTLING_HUN_REMOVED);
            strConcat = "remove from next. ".concat(getStateStr());
        } else if (isShowing(headsUpEntry)) {
            this.previousHunKey = getKey(this.headsUpEntryShowing);
            headsUpManagerLogger.logAvalancheStage("show next", "");
            this.headsUpEntryShowing = null;
            if (this.nextList.isEmpty()) {
                headsUpManagerLogger.logAvalancheStage("no more", "");
                this.previousHunKey = "";
            } else {
                ArrayList arrayList = (ArrayList) this.nextList;
                if (arrayList.size() > 1) {
                    Collections.sort(arrayList);
                }
                HeadsUpManagerImpl.HeadsUpEntry headsUpEntry2 = (HeadsUpManagerImpl.HeadsUpEntry) ((ArrayList) this.nextList).get(0);
                this.headsUpEntryShowing = headsUpEntry2;
                Object obj = this.nextMap.get(headsUpEntry2);
                obj.getClass();
                this.headsUpEntryShowingRunnableList = (List) obj;
                List list = this.nextList;
                List listSubList = list.subList(1, ((ArrayList) list).size());
                int size = listSubList.size();
                AvalancheController$logDroppedHunsInBackground$1 avalancheController$logDroppedHunsInBackground$1 = new AvalancheController$logDroppedHunsInBackground$1();
                avalancheController$logDroppedHunsInBackground$1.$numDropped = size;
                avalancheController$logDroppedHunsInBackground$1.this$0 = this;
                VarHandle.storeStoreFence();
                this.bgHandler.post(avalancheController$logDroppedHunsInBackground$1);
                AvalancheController$$ExternalSyntheticLambda1 avalancheController$$ExternalSyntheticLambda1 = new AvalancheController$$ExternalSyntheticLambda1(i);
                avalancheController$$ExternalSyntheticLambda1.f$0 = this;
                VarHandle.storeStoreFence();
                String strJoinToString$default = CollectionsKt.joinToString$default(listSubList, "\n ", null, null, avalancheController$$ExternalSyntheticLambda1, 30);
                LogBuffer logBuffer = headsUpManagerLogger.buffer;
                LogMessage logMessageObtain = logBuffer.obtain("HeadsUpManager", LogLevel.VERBOSE, new HeadsUpManagerLogger$$ExternalSyntheticLambda0(14), null);
                ((LogMessageImpl) logMessageObtain).str1 = strJoinToString$default;
                logBuffer.commit(logMessageObtain);
                this.nextList.clear();
                this.nextMap.clear();
                HeadsUpManagerImpl.HeadsUpEntry headsUpEntry3 = this.headsUpEntryShowing;
                headsUpEntry3.getClass();
                showNow(headsUpEntry3, this.headsUpEntryShowingRunnableList);
            }
            runnable.run();
            strConcat = "remove showing. ".concat(getStateStr());
        } else {
            runnable.run();
            strConcat = "run runnable for untracked HUN (was dropped or shown when AC was disabled). ".concat(getStateStr());
        }
        headsUpManagerLogger.logAvalancheDelete(str, getKey(headsUpEntry), strConcat, isEnabled());
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("AvalancheController: ".concat(getStateStr()));
    }

    public final String getStateStr() throws IOException {
        String string;
        String key = getKey(this.headsUpEntryShowing);
        String str = this.previousHunKey;
        List list = this.nextList;
        AvalancheController$$ExternalSyntheticLambda1 avalancheController$$ExternalSyntheticLambda1 = new AvalancheController$$ExternalSyntheticLambda1(1);
        avalancheController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        String strJoinToString$default = CollectionsKt.joinToString$default(list, "\n ", null, null, avalancheController$$ExternalSyntheticLambda1, 30);
        if (Intrinsics.areEqual(CollectionsKt.toSet(this.nextList), CollectionsKt.toSet(this.nextMap.keySet()))) {
            string = BiometricMessageDeferralLogger$$ExternalSyntheticOutline0.m(((ArrayList) this.nextList).size(), "next (", "):\n ", strJoinToString$default);
        } else {
            Set setKeySet = this.nextMap.keySet();
            AvalancheController$$ExternalSyntheticLambda1 avalancheController$$ExternalSyntheticLambda12 = new AvalancheController$$ExternalSyntheticLambda1(2);
            avalancheController$$ExternalSyntheticLambda12.f$0 = this;
            VarHandle.storeStoreFence();
            String strJoinToString$default2 = CollectionsKt.joinToString$default(setKeySet, "\n ", null, null, avalancheController$$ExternalSyntheticLambda12, 30);
            int size = ((ArrayList) this.nextList).size();
            int size2 = this.nextMap.size();
            StringBuilder sbM = BiometricUnlockLogger$$ExternalSyntheticOutline0.m(size, "next list (", "):\n ", strJoinToString$default, "\nnext map (");
            sbM.append(size2);
            sbM.append("):\n ");
            sbM.append(strJoinToString$default2);
            string = sbM.toString();
        }
        Object objInvoke = this.baseEntryMapStr.invoke();
        StringBuilder sbM2 = TrackGroup$$ExternalSyntheticOutline0.m("\n[AC state]\nshow: ", key, "\nprevious: ", str, "\n");
        sbM2.append(string);
        sbM2.append("\n[HeadsUpManagerImpl.mHeadsUpEntryMap] ");
        sbM2.append(objInvoke);
        sbM2.append("\n");
        return sbM2.toString();
    }

    public final HeadsUpManagerImpl.HeadsUpEntry getWaitingEntry(String str) {
        if (isEnabled()) {
            for (HeadsUpManagerImpl.HeadsUpEntry headsUpEntry : this.nextMap.keySet()) {
                NotificationEntry notificationEntry = headsUpEntry.mEntry;
                if (StringsKt__StringsJVMKt.equals(notificationEntry != null ? notificationEntry.key : null, str, false)) {
                    return headsUpEntry;
                }
            }
        }
        return null;
    }

    public final List getWaitingKeys() {
        if (!isEnabled()) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = this.nextMap.keySet().iterator();
        while (it.hasNext()) {
            NotificationEntry notificationEntry = ((HeadsUpManagerImpl.HeadsUpEntry) it.next()).mEntry;
            if (notificationEntry != null) {
                notificationEntry.getClass();
                arrayList.add(notificationEntry.key);
            }
        }
        return arrayList;
    }

    public final boolean isEnabled() {
        return this.enableAtRuntime;
    }

    public final boolean isShowing(HeadsUpManagerImpl.HeadsUpEntry headsUpEntry) {
        NotificationEntry notificationEntry;
        HeadsUpManagerImpl.HeadsUpEntry headsUpEntry2 = this.headsUpEntryShowing;
        if (headsUpEntry2 == null) {
            return false;
        }
        NotificationEntry notificationEntry2 = headsUpEntry.mEntry;
        String str = null;
        String str2 = notificationEntry2 != null ? notificationEntry2.key : null;
        if (headsUpEntry2 != null && (notificationEntry = headsUpEntry2.mEntry) != null) {
            str = notificationEntry.key;
        }
        return Intrinsics.areEqual(str2, str);
    }

    public final boolean isWaiting(String str) {
        if (isEnabled()) {
            Iterator it = this.nextMap.keySet().iterator();
            while (it.hasNext()) {
                NotificationEntry notificationEntry = ((HeadsUpManagerImpl.HeadsUpEntry) it.next()).mEntry;
                if (StringsKt__StringsJVMKt.equals(notificationEntry != null ? notificationEntry.key : null, str, false)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void showNow(HeadsUpManagerImpl.HeadsUpEntry headsUpEntry, List list) {
        this.headsUpManagerLogger.logAvalancheStage("show", getKey(headsUpEntry));
        this.uiEventLogger.log(ThrottleEvent.AVALANCHE_THROTTLING_HUN_SHOWN);
        this.headsUpEntryShowing = headsUpEntry;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }

    public final void update(HeadsUpManagerImpl.HeadsUpEntry headsUpEntry, Runnable runnable, String str) {
        String strConcat;
        boolean zIsEnabled = isEnabled();
        String key = getKey(headsUpEntry);
        HeadsUpManagerLogger headsUpManagerLogger = this.headsUpManagerLogger;
        if (!zIsEnabled) {
            headsUpManagerLogger.logAvalancheUpdate(str, key, "NOT ENABLED, run runnable. ".concat(getStateStr()), zIsEnabled);
            runnable.run();
            return;
        }
        if (headsUpEntry == null) {
            headsUpManagerLogger.logAvalancheUpdate(str, key, "Entry NULL, stop. ".concat(getStateStr()), zIsEnabled);
            return;
        }
        if (isShowing(headsUpEntry)) {
            runnable.run();
            strConcat = "update showing";
        } else if (this.nextMap.containsKey(headsUpEntry)) {
            List list = (List) this.nextMap.get(headsUpEntry);
            if (list != null) {
                list.add(runnable);
            }
            String strCheckReplaceCurrentHun = checkReplaceCurrentHun(headsUpEntry);
            strConcat = strCheckReplaceCurrentHun != null ? "update next & ".concat(strCheckReplaceCurrentHun) : "update next";
        } else if (this.headsUpEntryShowing == null) {
            showNow(headsUpEntry, CollectionsKt__CollectionsKt.arrayListOf(runnable));
            strConcat = "show now";
        } else {
            if (this.nextMap.containsKey(headsUpEntry)) {
                this.nextMap.remove(headsUpEntry);
            }
            if (this.nextList.contains(headsUpEntry)) {
                this.nextList.remove(headsUpEntry);
            }
            addToNext(headsUpEntry, runnable);
            String strCheckReplaceCurrentHun2 = checkReplaceCurrentHun(headsUpEntry);
            if (strCheckReplaceCurrentHun2 != null) {
                strConcat = "add next & ".concat(strCheckReplaceCurrentHun2);
            } else {
                if (this.nextList.indexOf(headsUpEntry) == 0 && ((ArrayList) this.nextList).size() == 1) {
                    HeadsUpManagerImpl.HeadsUpEntry headsUpEntry2 = this.headsUpEntryShowing;
                    headsUpEntry2.getClass();
                    headsUpEntry2.updateEntry(false, false, false, "shorten duration of previously-last HUN");
                }
                strConcat = "add next";
            }
        }
        headsUpManagerLogger.logAvalancheUpdate(str, key, ((Object) strConcat) + getStateStr(), zIsEnabled);
    }

    public static /* synthetic */ void getHeadsUpEntryShowing$annotations() {
    }

    public static /* synthetic */ void getNextMap$annotations() {
    }
}
