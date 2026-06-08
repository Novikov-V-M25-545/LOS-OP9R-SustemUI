package com.android.systemui.keyguard.data.repository;

import android.content.Context;
import android.os.UserHandle;
import androidx.appcompat.widget.MenuPopupWindow$$ExternalSyntheticOutline0;
import androidx.compose.foundation.gestures.ContentInViewNode$Request$$ExternalSyntheticOutline0;
import androidx.constraintlayout.motion.widget.MotionLayout$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.Dumpable;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig;
import com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceLegacySettingSyncer;
import com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceLegacySettingSyncer$startSyncing$1;
import com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceLocalUserSelectionManager;
import com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceRemoteUserSelectionManager;
import com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceSelectionManager;
import com.android.systemui.keyguard.shared.model.KeyguardSlotPickerRepresentation;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.util.kotlin.FlowDumperImpl;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import com.android.wm.shell.R;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StartedEagerly;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardQuickAffordanceRepository extends FlowDumperImpl {
    public final Context appContext;
    public final Map configsByAffordanceId;
    public final MutableStateFlow launchingAffordance;
    public final KeyguardQuickAffordanceLocalUserSelectionManager localUserSelectionManager;
    public final KeyguardQuickAffordanceRemoteUserSelectionManager remoteUserSelectionManager;
    public final CoroutineScope scope;
    public final ReadonlyStateFlow selectionManager;
    public final ReadonlyStateFlow selections;
    public final UserTracker userTracker;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Dumpster implements Dumpable {
        public /* synthetic */ KeyguardQuickAffordanceRepository this$0;

        @Override // com.android.systemui.Dumpable
        public final void dump(PrintWriter printWriter, String[] strArr) {
            KeyguardQuickAffordanceRepository keyguardQuickAffordanceRepository = this.this$0;
            List<KeyguardSlotPickerRepresentation> slotPickerRepresentations = keyguardQuickAffordanceRepository.getSlotPickerRepresentations();
            Map currentSelections = keyguardQuickAffordanceRepository.getCurrentSelections();
            printWriter.println("Slots & selections:");
            for (KeyguardSlotPickerRepresentation keyguardSlotPickerRepresentation : slotPickerRepresentations) {
                String str = keyguardSlotPickerRepresentation.id;
                int i = keyguardSlotPickerRepresentation.maxSelectedAffordances;
                List list = (List) currentSelections.get(str);
                printWriter.println("    " + str + ((list == null || list.isEmpty()) ? " is empty" : ": ".concat(CollectionsKt.joinToString$default(list, ", ", null, null, null, 62))) + " (capacity = " + i + ")");
            }
            printWriter.println("Available affordances on device:");
            for (KeyguardQuickAffordanceConfig keyguardQuickAffordanceConfig : keyguardQuickAffordanceRepository.configsByAffordanceId.values()) {
                printWriter.println(MotionLayout$$ExternalSyntheticOutline0.m("    ", keyguardQuickAffordanceConfig.getKey(), " (\"", keyguardQuickAffordanceConfig.pickerName(), "\")"));
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.keyguard.data.repository.KeyguardQuickAffordanceRepository$getAffordancePickerRepresentations$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return KeyguardQuickAffordanceRepository.this.getAffordancePickerRepresentations(this);
        }
    }

    public KeyguardQuickAffordanceRepository(Context context, CoroutineScope coroutineScope, KeyguardQuickAffordanceLocalUserSelectionManager keyguardQuickAffordanceLocalUserSelectionManager, KeyguardQuickAffordanceRemoteUserSelectionManager keyguardQuickAffordanceRemoteUserSelectionManager, UserTracker userTracker, KeyguardQuickAffordanceLegacySettingSyncer keyguardQuickAffordanceLegacySettingSyncer, Set set, DumpManager dumpManager, UserHandle userHandle) {
        super(dumpManager);
        this.appContext = context;
        this.scope = coroutineScope;
        this.localUserSelectionManager = keyguardQuickAffordanceLocalUserSelectionManager;
        this.remoteUserSelectionManager = keyguardQuickAffordanceRemoteUserSelectionManager;
        this.userTracker = userTracker;
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        dumpValue("launchingAffordance", stateFlowImplMutableStateFlow);
        this.launchingAffordance = stateFlowImplMutableStateFlow;
        Set set2 = set;
        int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(set2, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity < 16 ? 16 : iMapCapacity);
        for (Object obj : set2) {
            linkedHashMap.put(((KeyguardQuickAffordanceConfig) obj).getKey(), obj);
        }
        this.configsByAffordanceId = linkedHashMap;
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(FlowConflatedKt.conflatedCallbackFlow(new KeyguardQuickAffordanceRepository$userId$1(this, null)));
        KeyguardQuickAffordanceRepository$special$$inlined$map$1 keyguardQuickAffordanceRepository$special$$inlined$map$1 = new KeyguardQuickAffordanceRepository$special$$inlined$map$1();
        keyguardQuickAffordanceRepository$special$$inlined$map$1.$this_unsafeTransform$inlined = flowDistinctUntilChanged;
        keyguardQuickAffordanceRepository$special$$inlined$map$1.$userHandle$inlined = userHandle;
        keyguardQuickAffordanceRepository$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        CoroutineScope coroutineScope2 = this.scope;
        KeyguardQuickAffordanceLocalUserSelectionManager keyguardQuickAffordanceLocalUserSelectionManager2 = this.localUserSelectionManager;
        StartedEagerly startedEagerly = SharingStarted.Companion.Eagerly;
        ReadonlyStateFlow readonlyStateFlowStateIn = FlowKt.stateIn(keyguardQuickAffordanceRepository$special$$inlined$map$1, coroutineScope2, startedEagerly, keyguardQuickAffordanceLocalUserSelectionManager2);
        this.selectionManager = readonlyStateFlowStateIn;
        this.selections = FlowKt.stateIn(FlowKt.transformLatest(readonlyStateFlowStateIn, new KeyguardQuickAffordanceRepository$special$$inlined$flatMapLatest$1(set, null)), this.scope, startedEagerly, MapsKt.emptyMap());
        CoroutineTracingKt.launchTraced$default(keyguardQuickAffordanceLegacySettingSyncer.scope, null, null, null, new KeyguardQuickAffordanceLegacySettingSyncer$startSyncing$1(KeyguardQuickAffordanceLegacySettingSyncer.BINDINGS, keyguardQuickAffordanceLegacySettingSyncer, null), 7);
        Dumpster dumpster = new Dumpster();
        dumpster.this$0 = this;
        VarHandle.storeStoreFence();
        dumpManager.registerNormalDumpable("KeyguardQuickAffordances", dumpster);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x00a2 -> B:24:0x00a6). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object getAffordancePickerRepresentations(kotlin.coroutines.jvm.internal.ContinuationImpl r11) {
        /*
            Method dump skipped, instruction units count: 364
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.data.repository.KeyguardQuickAffordanceRepository.getAffordancePickerRepresentations(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final Map getCurrentSelections() {
        return ((KeyguardQuickAffordanceSelectionManager) this.selectionManager.$$delegate_0.getValue()).getSelections();
    }

    public final List getSlotPickerRepresentations() {
        int length;
        String[] stringArray = this.appContext.getResources().getStringArray(R.array.config_keyguardQuickAffordanceSlots);
        if (MenuPopupWindow$$ExternalSyntheticOutline0.m(this.appContext) == 1 && (length = (stringArray.length / 2) - 1) >= 0) {
            int length2 = stringArray.length - 1;
            if (length >= 0) {
                int i = 0;
                while (true) {
                    String str = stringArray[i];
                    stringArray[i] = stringArray[length2];
                    stringArray[length2] = str;
                    length2--;
                    if (i == length) {
                        break;
                    }
                    i++;
                }
            }
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayList arrayList = new ArrayList();
        for (String str2 : stringArray) {
            str2.getClass();
            List listSplit$default = StringsKt.split$default(str2, new String[]{":"}, 6);
            if (listSplit$default.size() != 2) {
                throw new IllegalStateException("Check failed.");
            }
            Pair pair = new Pair((String) listSplit$default.get(0), Integer.valueOf(Integer.parseInt((String) listSplit$default.get(1))));
            String str3 = (String) pair.component1();
            int iIntValue = ((Number) pair.component2()).intValue();
            if (linkedHashSet.contains(str3)) {
                throw new IllegalStateException(ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Duplicate slot \"", str3, "\"!").toString());
            }
            linkedHashSet.add(str3);
            KeyguardSlotPickerRepresentation keyguardSlotPickerRepresentation = new KeyguardSlotPickerRepresentation();
            keyguardSlotPickerRepresentation.id = str3;
            keyguardSlotPickerRepresentation.maxSelectedAffordances = iIntValue;
            VarHandle.storeStoreFence();
            arrayList.add(keyguardSlotPickerRepresentation);
        }
        return arrayList;
    }
}
