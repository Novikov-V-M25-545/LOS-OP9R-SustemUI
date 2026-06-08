package com.android.systemui.keyguard.data.quickaffordance;

import android.content.Context;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.settings.UserFileManager;
import com.android.systemui.settings.UserFileManagerImpl;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import com.android.wm.shell.R;
import java.io.IOException;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptyList;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardQuickAffordanceLocalUserSelectionManager implements KeyguardQuickAffordanceSelectionManager {
    public final Context context;
    public final Lazy defaults$delegate;
    public final ChannelFlowTransformLatest selections;
    public SharedPreferences sharedPrefs;
    public final UserFileManager userFileManager;
    public final UserTracker userTracker;

    public KeyguardQuickAffordanceLocalUserSelectionManager(Context context, UserFileManager userFileManager, UserTracker userTracker, BroadcastDispatcher broadcastDispatcher) {
        this.context = context;
        this.userFileManager = userFileManager;
        this.userTracker = userTracker;
        this.sharedPrefs = ((UserFileManagerImpl) userFileManager).getSharedPreferences$1(((UserTrackerImpl) userTracker).getUserId(), "quick_affordance_selections");
        Flow flowConflatedCallbackFlow = FlowConflatedKt.conflatedCallbackFlow(new KeyguardQuickAffordanceLocalUserSelectionManager$userId$1(this, null));
        KeyguardQuickAffordanceLocalUserSelectionManager$$ExternalSyntheticLambda0 keyguardQuickAffordanceLocalUserSelectionManager$$ExternalSyntheticLambda0 = new KeyguardQuickAffordanceLocalUserSelectionManager$$ExternalSyntheticLambda0();
        keyguardQuickAffordanceLocalUserSelectionManager$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.defaults$delegate = LazyKt__LazyJVMKt.lazy(keyguardQuickAffordanceLocalUserSelectionManager$$ExternalSyntheticLambda0);
        this.selections = FlowKt.transformLatest(FlowKt.flowCombine(flowConflatedCallbackFlow, FlowKt.onStart(BroadcastDispatcher.broadcastFlow$default(broadcastDispatcher, new IntentFilter("com.android.systemui.backup.RESTORE_FINISHED"), null, 2), new KeyguardQuickAffordanceLocalUserSelectionManager$selections$1(2, null)), new KeyguardQuickAffordanceLocalUserSelectionManager$selections$2(3, null)), new KeyguardQuickAffordanceLocalUserSelectionManager$special$$inlined$flatMapLatest$1(this, null));
    }

    @Override // com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceSelectionManager
    /* JADX INFO: renamed from: getSelections, reason: collision with other method in class */
    public final Flow mo2318getSelections() {
        return this.selections;
    }

    @Override // com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceSelectionManager
    public final void setSelections(String str, List list) throws IOException {
        this.sharedPrefs.edit().putString(AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("slot_", str), CollectionsKt.joinToString$default(list, ",", null, null, null, 62)).apply();
    }

    @Override // com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceSelectionManager
    public final Map getSelections() {
        boolean z = this.context.getResources().getBoolean(R.bool.custom_lockscreen_shortcuts_enabled);
        Lazy lazy = this.defaults$delegate;
        if (!z) {
            return (Map) lazy.getValue();
        }
        Set<String> setKeySet = this.sharedPrefs.getAll().keySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setKeySet) {
            String str = (String) obj;
            str.getClass();
            if (str.startsWith("slot_")) {
                arrayList.add(obj);
            }
        }
        int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        if (iMapCapacity < 16) {
            iMapCapacity = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            String str2 = (String) obj2;
            str2.getClass();
            String strSubstring = str2.substring(5);
            String string = this.sharedPrefs.getString(str2, null);
            Pair pair = new Pair(strSubstring, (string == null || string.length() == 0) ? EmptyList.INSTANCE : StringsKt.split$default(string, new String[]{","}, 6));
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap);
        for (Map.Entry entry : ((Map) lazy.getValue()).entrySet()) {
            String str3 = (String) entry.getKey();
            List list = (List) entry.getValue();
            if (!linkedHashMap2.containsKey(str3)) {
                linkedHashMap2.put(str3, list);
            }
        }
        return linkedHashMap2;
    }
}
