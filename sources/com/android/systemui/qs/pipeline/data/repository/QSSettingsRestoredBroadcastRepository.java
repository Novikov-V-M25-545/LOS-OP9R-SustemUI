package com.android.systemui.qs.pipeline.data.repository;

import android.content.Intent;
import android.content.IntentFilter;
import android.os.UserHandle;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.qs.pipeline.data.model.RestoreData;
import com.android.systemui.qs.pipeline.shared.logging.QSPipelineLogger;
import com.android.systemui.statusbar.policy.DeviceProvisionedController;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.EmptySet;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.FlowKt__ErrorsKt$catch$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.FlowKt__MergeKt;
import kotlinx.coroutines.flow.FlowKt__MergeKt$flattenConcat$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.sync.MutexImpl;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class QSSettingsRestoredBroadcastRepository {
    public static final Companion Companion = null;
    public static final IntentFilter INTENT_FILTER = new IntentFilter("android.os.action.SETTING_RESTORED");
    public static final List requiredExtras = Arrays.asList("setting_name", "previous_value", "new_value");
    public final DeviceProvisionedController deviceProvisionedController;
    public final FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 onUserSetupChangedForSomeUser;
    public final FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 restoreData;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Companion {
        public static final void access$validateIntent(Intent intent) {
            Companion companion = QSSettingsRestoredBroadcastRepository.Companion;
            for (String str : QSSettingsRestoredBroadcastRepository.requiredExtras) {
                if (!intent.hasExtra(str)) {
                    throw new IllegalStateException(intent + " doesn't have " + str);
                }
            }
        }
    }

    public QSSettingsRestoredBroadcastRepository(BroadcastDispatcher broadcastDispatcher, DeviceProvisionedController deviceProvisionedController, QSPipelineLogger qSPipelineLogger, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher) {
        this.deviceProvisionedController = deviceProvisionedController;
        FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart = FlowKt.onStart(FlowConflatedKt.conflatedCallbackFlow(new QSSettingsRestoredBroadcastRepository$onUserSetupChangedForSomeUser$1(this, null)), new QSSettingsRestoredBroadcastRepository$special$$inlined$emitOnStart$1(2, null));
        this.onUserSetupChangedForSomeUser = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart;
        MutexImpl mutexImplMutex = MutexKt.Mutex(false);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Flow flowBroadcastFlow$default = BroadcastDispatcher.broadcastFlow$default(broadcastDispatcher, INTENT_FILTER, UserHandle.ALL, new QSSettingsRestoredBroadcastRepository$$ExternalSyntheticLambda0(), 12);
        QSSettingsRestoredBroadcastRepository$restoreData$lambda$9$$inlined$filter$1 qSSettingsRestoredBroadcastRepository$restoreData$lambda$9$$inlined$filter$1 = new QSSettingsRestoredBroadcastRepository$restoreData$lambda$9$$inlined$filter$1();
        qSSettingsRestoredBroadcastRepository$restoreData$lambda$9$$inlined$filter$1.$this_unsafeTransform$inlined = flowBroadcastFlow$default;
        VarHandle.storeStoreFence();
        QSSettingsRestoredBroadcastRepository$restoreData$lambda$9$$inlined$map$1 qSSettingsRestoredBroadcastRepository$restoreData$lambda$9$$inlined$map$1 = new QSSettingsRestoredBroadcastRepository$restoreData$lambda$9$$inlined$map$1(1);
        qSSettingsRestoredBroadcastRepository$restoreData$lambda$9$$inlined$map$1.$this_unsafeTransform$inlined = qSSettingsRestoredBroadcastRepository$restoreData$lambda$9$$inlined$filter$1;
        qSSettingsRestoredBroadcastRepository$restoreData$lambda$9$$inlined$map$1.$mutex$inlined = mutexImplMutex;
        qSSettingsRestoredBroadcastRepository$restoreData$lambda$9$$inlined$map$1.$firstIntent$inlined = linkedHashMap;
        qSSettingsRestoredBroadcastRepository$restoreData$lambda$9$$inlined$map$1.$this_run$inlined = this;
        VarHandle.storeStoreFence();
        FlowKt__ErrorsKt$catch$$inlined$unsafeFlow$1 flowKt__ErrorsKt$catch$$inlined$unsafeFlow$1M2681catch = FlowKt.m2681catch(qSSettingsRestoredBroadcastRepository$restoreData$lambda$9$$inlined$map$1, new QSSettingsRestoredBroadcastRepository$restoreData$1$restoresFromTwoBroadcasts$4(3, null));
        QSSettingsRestoredBroadcastRepository$restoreData$lambda$9$$inlined$map$1 qSSettingsRestoredBroadcastRepository$restoreData$lambda$9$$inlined$map$12 = new QSSettingsRestoredBroadcastRepository$restoreData$lambda$9$$inlined$map$1(0);
        qSSettingsRestoredBroadcastRepository$restoreData$lambda$9$$inlined$map$12.$this_unsafeTransform$inlined = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart;
        qSSettingsRestoredBroadcastRepository$restoreData$lambda$9$$inlined$map$12.$mutex$inlined = mutexImplMutex;
        qSSettingsRestoredBroadcastRepository$restoreData$lambda$9$$inlined$map$12.$firstIntent$inlined = linkedHashMap;
        qSSettingsRestoredBroadcastRepository$restoreData$lambda$9$$inlined$map$12.$this_run$inlined = this;
        VarHandle.storeStoreFence();
        int i = FlowKt__MergeKt.DEFAULT_CONCURRENCY;
        FlowKt__MergeKt$flattenConcat$$inlined$unsafeFlow$1 flowKt__MergeKt$flattenConcat$$inlined$unsafeFlow$1 = new FlowKt__MergeKt$flattenConcat$$inlined$unsafeFlow$1();
        flowKt__MergeKt$flattenConcat$$inlined$unsafeFlow$1.$this_flattenConcat$inlined = qSSettingsRestoredBroadcastRepository$restoreData$lambda$9$$inlined$map$12;
        VarHandle.storeStoreFence();
        this.restoreData = FlowKt.onEach(FlowKt.shareIn(FlowKt.buffer$default(FlowKt.flowOn(FlowKt.merge(flowKt__ErrorsKt$catch$$inlined$unsafeFlow$1M2681catch, FlowKt.onEach(FlowKt.m2681catch(flowKt__MergeKt$flattenConcat$$inlined$unsafeFlow$1, new QSSettingsRestoredBroadcastRepository$restoreData$1$restoresFromUserSetup$2(3, null)), new QSSettingsRestoredBroadcastRepository$restoreData$1$restoresFromUserSetup$3(qSPipelineLogger, null))), coroutineDispatcher), 10, 2), coroutineScope, SharingStarted.Companion.Eagerly, 0), new QSSettingsRestoredBroadcastRepository$restoreData$2(2, qSPipelineLogger, QSPipelineLogger.class, "logSettingsRestored", "logSettingsRestored(Lcom/android/systemui/qs/pipeline/data/model/RestoreData;)V", 4));
    }

    public static final RestoreData access$processIntents(QSSettingsRestoredBroadcastRepository qSSettingsRestoredBroadcastRepository, int i, Intent intent, Intent intent2) {
        Pair pair;
        Companion.access$validateIntent(intent);
        Companion.access$validateIntent(intent2);
        String stringExtra = intent.getStringExtra("setting_name");
        String stringExtra2 = intent2.getStringExtra("setting_name");
        if (Intrinsics.areEqual(stringExtra, "sysui_qs_tiles") && Intrinsics.areEqual(stringExtra2, "qs_auto_tiles")) {
            pair = new Pair(intent, intent2);
        } else {
            if (!Intrinsics.areEqual(stringExtra, "qs_auto_tiles") || !Intrinsics.areEqual(stringExtra2, "sysui_qs_tiles")) {
                throw new IllegalStateException("Wrong intents (" + intent + ", " + intent2 + ")");
            }
            pair = new Pair(intent2, intent);
        }
        Intent intent3 = (Intent) pair.component1();
        Intent intent4 = (Intent) pair.component2();
        String stringExtra3 = intent3.getStringExtra("new_value");
        if (stringExtra3 == null) {
            stringExtra3 = "";
        }
        List tilesList = TilesSettingConverter.toTilesList(stringExtra3);
        String stringExtra4 = intent4.getStringExtra("new_value");
        return new RestoreData(i, tilesList, TilesSettingConverter.toTilesSet(stringExtra4 != null ? stringExtra4 : ""));
    }

    public static final RestoreData access$processSingleIntent(QSSettingsRestoredBroadcastRepository qSSettingsRestoredBroadcastRepository, int i, Intent intent) {
        Companion.access$validateIntent(intent);
        if (Intrinsics.areEqual(intent.getStringExtra("setting_name"), "sysui_qs_tiles")) {
            String stringExtra = intent.getStringExtra("new_value");
            if (stringExtra == null) {
                stringExtra = "";
            }
            return new RestoreData(i, TilesSettingConverter.toTilesList(stringExtra), EmptySet.INSTANCE);
        }
        throw new IllegalStateException("Single intent restored for user " + i + " is not tiles: " + intent);
    }
}
