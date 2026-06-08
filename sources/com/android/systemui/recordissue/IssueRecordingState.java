package com.android.systemui.recordissue;

import android.content.ContentResolver;
import android.content.SharedPreferences;
import android.database.ContentObserver;
import android.os.Handler;
import android.provider.Settings;
import android.util.ArraySet;
import com.android.systemui.settings.UserFileManager;
import com.android.systemui.settings.UserFileManagerImpl;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.util.settings.GlobalSettings;
import com.android.systemui.util.settings.GlobalSettingsImpl;
import com.android.traceur.PresetTraceConfigs;
import com.android.traceur.TraceConfig;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.MapsKt__MapsJVMKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class IssueRecordingState {
    public static final LinkedHashMap ALL_ISSUE_TYPES;
    public final CustomTraceState customTraceState;
    public final GlobalSettings globalSettings;
    public boolean isRecording;
    public final CopyOnWriteArrayList listeners;
    public final IssueRecordingState$onRecordingChangeListener$1 onRecordingChangeListener;
    public final ContentResolver resolver;
    public final UserFileManager userFileManager;
    public final UserTracker userTracker;

    static {
        Integer numValueOf = Integer.valueOf(R.string.performance);
        if (PresetTraceConfigs.mPerformanceTagList == null) {
            ArraySet arraySet = new ArraySet(PresetTraceConfigs.PERFORMANCE_TRACE_TAGS);
            PresetTraceConfigs.mPerformanceTagList = arraySet;
            PresetTraceConfigs.updateTagsIfUserBuild(arraySet);
        }
        Pair pair = new Pair(numValueOf, new TraceConfig(PresetTraceConfigs.PERFORMANCE_TRACE_OPTIONS, PresetTraceConfigs.mPerformanceTagList));
        Integer numValueOf2 = Integer.valueOf(R.string.user_interface);
        if (PresetTraceConfigs.mUiTagList == null) {
            ArraySet arraySet2 = new ArraySet(PresetTraceConfigs.UI_TRACE_TAGS);
            PresetTraceConfigs.mUiTagList = arraySet2;
            PresetTraceConfigs.updateTagsIfUserBuild(arraySet2);
        }
        Pair pair2 = new Pair(numValueOf2, new TraceConfig(PresetTraceConfigs.UI_TRACE_OPTIONS, PresetTraceConfigs.mUiTagList));
        Integer numValueOf3 = Integer.valueOf(R.string.battery);
        if (PresetTraceConfigs.mBatteryTagList == null) {
            ArraySet arraySet3 = new ArraySet(PresetTraceConfigs.BATTERY_TRACE_TAGS);
            PresetTraceConfigs.mBatteryTagList = arraySet3;
            PresetTraceConfigs.updateTagsIfUserBuild(arraySet3);
        }
        Pair pair3 = new Pair(numValueOf3, new TraceConfig(PresetTraceConfigs.BATTERY_TRACE_OPTIONS, PresetTraceConfigs.mBatteryTagList));
        Integer numValueOf4 = Integer.valueOf(R.string.thermal);
        if (PresetTraceConfigs.mThermalTagList == null) {
            ArraySet arraySet4 = new ArraySet(PresetTraceConfigs.THERMAL_TRACE_TAGS);
            PresetTraceConfigs.mThermalTagList = arraySet4;
            PresetTraceConfigs.updateTagsIfUserBuild(arraySet4);
        }
        Pair[] pairArr = {pair, pair2, pair3, new Pair(numValueOf4, new TraceConfig(PresetTraceConfigs.THERMAL_TRACE_OPTIONS, PresetTraceConfigs.mThermalTagList)), new Pair(Integer.valueOf(R.string.custom), null)};
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(5));
        MapsKt.putAll(linkedHashMap, pairArr);
        ALL_ISSUE_TYPES = linkedHashMap;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [com.android.systemui.recordissue.IssueRecordingState$onRecordingChangeListener$1] */
    public IssueRecordingState(UserTracker userTracker, UserFileManager userFileManager, final Handler handler, ContentResolver contentResolver, GlobalSettings globalSettings) {
        this.userTracker = userTracker;
        this.userFileManager = userFileManager;
        this.resolver = contentResolver;
        this.globalSettings = globalSettings;
        SharedPreferences prefs = getPrefs();
        CustomTraceState customTraceState = new CustomTraceState();
        customTraceState.prefs = prefs;
        VarHandle.storeStoreFence();
        this.customTraceState = customTraceState;
        this.listeners = new CopyOnWriteArrayList();
        this.onRecordingChangeListener = new ContentObserver(handler) { // from class: com.android.systemui.recordissue.IssueRecordingState$onRecordingChangeListener$1
            /* JADX WARN: Type inference failed for: r1v0 */
            /* JADX WARN: Type inference failed for: r1v1, types: [boolean, int] */
            /* JADX WARN: Type inference failed for: r1v2 */
            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                IssueRecordingState issueRecordingState = this;
                GlobalSettings globalSettings2 = issueRecordingState.globalSettings;
                ?? r1 = globalSettings2.getInt(0, "issueRecordingOngoing") == 1 ? 1 : 0;
                Settings.Global.putString(((GlobalSettingsImpl) globalSettings2).mContentResolver, "issueRecordingOngoing", String.valueOf((int) r1));
                issueRecordingState.isRecording = r1;
                Iterator it = this.listeners.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
            }
        };
    }

    public final void addListener(Runnable runnable) {
        if (this.listeners.isEmpty()) {
            this.resolver.registerContentObserver(Settings.Global.getUriFor("issueRecordingOngoing"), false, this.onRecordingChangeListener);
        }
        this.listeners.add(runnable);
    }

    public final int getIssueTypeRes() {
        if (getPrefs().getInt("key_issueTypeIndex", -1) == -1) {
            return -1;
        }
        return CollectionsKt.toIntArray(ALL_ISSUE_TYPES.keySet())[getPrefs().getInt("key_issueTypeIndex", -1)];
    }

    public final SharedPreferences getPrefs() {
        return ((UserFileManagerImpl) this.userFileManager).getSharedPreferences$1(((UserTrackerImpl) this.userTracker).getUserId(), "record_issue");
    }

    public static /* synthetic */ void getOnRecordingChangeListener$annotations() {
    }
}
