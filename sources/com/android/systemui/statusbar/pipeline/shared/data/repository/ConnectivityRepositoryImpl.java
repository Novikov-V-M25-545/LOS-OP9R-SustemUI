package com.android.systemui.statusbar.pipeline.shared.data.repository;

import android.content.Context;
import android.net.ConnectivityManager;
import com.android.systemui.Dumpable;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.statusbar.pipeline.shared.ConnectivityInputLogger;
import com.android.systemui.statusbar.pipeline.shared.data.model.ConnectivitySlot;
import com.android.systemui.statusbar.pipeline.shared.data.model.ConnectivitySlots;
import com.android.systemui.statusbar.pipeline.shared.data.model.DefaultConnectionModel;
import com.android.systemui.tuner.TunerService;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import com.android.wm.shell.R;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1;
import kotlinx.coroutines.flow.ReadonlySharedFlow;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StartedEagerly;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ConnectivityRepositoryImpl implements Dumpable {
    public static final Companion Companion = null;
    public final ConnectivityManager connectivityManager;
    public final ConnectivitySlots connectivitySlots;
    public final ReadonlyStateFlow defaultConnections;
    public final Set defaultHiddenIcons;
    public final ReadonlySharedFlow defaultNetworkCapabilities;
    public final ReadonlyStateFlow forceHiddenSlots;
    public final ReadonlyStateFlow vcnSubId;

    public ConnectivityRepositoryImpl(ConnectivityManager connectivityManager, ConnectivitySlots connectivitySlots, Context context, DumpManager dumpManager, ConnectivityInputLogger connectivityInputLogger, CoroutineScope coroutineScope, TunerService tunerService) {
        this.connectivityManager = connectivityManager;
        this.connectivitySlots = connectivitySlots;
        dumpManager.registerNormalDumpable("ConnectivityRepository", this);
        Set setAccess$toSlotSet = Companion.access$toSlotSet(Arrays.asList(context.getResources().getStringArray(R.array.config_statusBarIconsToExclude)), connectivitySlots);
        this.defaultHiddenIcons = setAccess$toSlotSet;
        this.forceHiddenSlots = FlowKt.stateIn(FlowConflatedKt.conflatedCallbackFlow(new ConnectivityRepositoryImpl$forceHiddenSlots$1(tunerService, connectivityInputLogger, this, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), setAccess$toSlotSet);
        ReadonlySharedFlow readonlySharedFlowShareIn = FlowKt.shareIn(FlowConflatedKt.conflatedCallbackFlow(new ConnectivityRepositoryImpl$defaultNetworkCapabilities$1(this, connectivityInputLogger, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), 0);
        this.defaultNetworkCapabilities = readonlySharedFlowShareIn;
        ConnectivityRepositoryImpl$special$$inlined$map$1 connectivityRepositoryImpl$special$$inlined$map$1 = new ConnectivityRepositoryImpl$special$$inlined$map$1(0);
        connectivityRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = readonlySharedFlowShareIn;
        connectivityRepositoryImpl$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 flowKt__TransformKt$onEach$$inlined$unsafeTransform$1OnEach = FlowKt.onEach(FlowKt.distinctUntilChanged(connectivityRepositoryImpl$special$$inlined$map$1), new ConnectivityRepositoryImpl$vcnSubId$2(connectivityInputLogger, null));
        StartedEagerly startedEagerly = SharingStarted.Companion.Eagerly;
        this.vcnSubId = FlowKt.stateIn(flowKt__TransformKt$onEach$$inlined$unsafeTransform$1OnEach, coroutineScope, startedEagerly, null);
        ConnectivityRepositoryImpl$special$$inlined$map$1 connectivityRepositoryImpl$special$$inlined$map$12 = new ConnectivityRepositoryImpl$special$$inlined$map$1(1);
        connectivityRepositoryImpl$special$$inlined$map$12.$this_unsafeTransform$inlined = readonlySharedFlowShareIn;
        connectivityRepositoryImpl$special$$inlined$map$12.this$0 = this;
        VarHandle.storeStoreFence();
        this.defaultConnections = FlowKt.stateIn(FlowKt.onEach(FlowKt.distinctUntilChanged(connectivityRepositoryImpl$special$$inlined$map$12), new ConnectivityRepositoryImpl$defaultConnections$2(connectivityInputLogger, null)), coroutineScope, startedEagerly, new DefaultConnectionModel(new DefaultConnectionModel.Wifi(false), new DefaultConnectionModel.Mobile(false), new DefaultConnectionModel.CarrierMerged(false), new DefaultConnectionModel.Ethernet(false), false));
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("defaultHiddenIcons=" + this.defaultHiddenIcons);
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Companion {
        public static final Set access$toSlotSet(List list, ConnectivitySlots connectivitySlots) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (!StringsKt.isBlank((String) obj)) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj2 = arrayList.get(i);
                i++;
                ConnectivitySlot connectivitySlot = (ConnectivitySlot) connectivitySlots.slotByName.get((String) obj2);
                if (connectivitySlot != null) {
                    arrayList2.add(connectivitySlot);
                }
            }
            return CollectionsKt.toSet(arrayList2);
        }

        public static /* synthetic */ void getDEFAULT_HIDDEN_ICONS_RESOURCE$frameworks__base__packages__SystemUI__android_common__SystemUI_core$annotations() {
        }

        public static /* synthetic */ void getHIDDEN_ICONS_TUNABLE_KEY$frameworks__base__packages__SystemUI__android_common__SystemUI_core$annotations() {
        }
    }
}
