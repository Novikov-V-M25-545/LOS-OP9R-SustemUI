package com.android.systemui.qs.panels.data.repository;

import android.content.IntentFilter;
import android.content.SharedPreferences;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.settings.UserFileManager;
import com.android.systemui.settings.UserFileManagerImpl;
import com.android.systemui.user.data.repository.UserRepositoryImpl;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class QSPreferencesRepository {
    public final FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 backupRestorationEvents;
    public final DefaultLargeTilesRepositoryImpl defaultLargeTilesRepository;
    public final Flow editTooltipShown;
    public final Flow largeTilesSpecs;
    public final LogBuffer logBuffer;
    public final Lazy logger$delegate;
    public final UserFileManager userFileManager;
    public final UserRepositoryImpl userRepository;

    public QSPreferencesRepository(UserFileManager userFileManager, UserRepositoryImpl userRepositoryImpl, DefaultLargeTilesRepositoryImpl defaultLargeTilesRepositoryImpl, CoroutineDispatcher coroutineDispatcher, LogBuffer logBuffer, BroadcastDispatcher broadcastDispatcher) {
        this.userFileManager = userFileManager;
        this.userRepository = userRepositoryImpl;
        this.defaultLargeTilesRepository = defaultLargeTilesRepositoryImpl;
        this.logBuffer = logBuffer;
        QSPreferencesRepository$$ExternalSyntheticLambda0 qSPreferencesRepository$$ExternalSyntheticLambda0 = new QSPreferencesRepository$$ExternalSyntheticLambda0();
        qSPreferencesRepository$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.logger$delegate = LazyKt__LazyJVMKt.lazy(qSPreferencesRepository$$ExternalSyntheticLambda0);
        FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart = FlowKt.onStart(FlowKt.onEach(BroadcastDispatcher.broadcastFlow$default(broadcastDispatcher, new IntentFilter("com.android.systemui.backup.RESTORE_FINISHED"), null, 2), new QSPreferencesRepository$backupRestorationEvents$1(this, null)), new QSPreferencesRepository$special$$inlined$emitOnStart$1(2, null));
        this.backupRestorationEvents = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart;
        this.largeTilesSpecs = FlowKt.flowOn(FlowKt.transformLatest(FlowKt.flowCombine(flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart, userRepositoryImpl.selectedUserInfo, QSPreferencesRepository$largeTilesSpecs$3.INSTANCE), new QSPreferencesRepository$special$$inlined$flatMapLatest$1(this, null)), coroutineDispatcher);
        this.editTooltipShown = FlowKt.flowOn(FlowKt.transformLatest(FlowKt.flowCombine(flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart, userRepositoryImpl.selectedUserInfo, QSPreferencesRepository$editTooltipShown$3.INSTANCE), new QSPreferencesRepository$special$$inlined$flatMapLatest$2(this, null)), coroutineDispatcher);
    }

    public static void setLargeTilesDefault(SharedPreferences sharedPreferences, boolean z) {
        sharedPreferences.edit().putBoolean("large_tiles_default", z).apply();
    }

    public static void writeLargeTileSpecs(SharedPreferences sharedPreferences, Set set) {
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        Set set2 = set;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set2, 10));
        Iterator it = set2.iterator();
        while (it.hasNext()) {
            arrayList.add(((TileSpec) it.next()).getSpec());
        }
        editorEdit.putStringSet("large_tiles_specs", CollectionsKt.toSet(arrayList)).apply();
    }

    public final Set getLargeTilesSpecs(SharedPreferences sharedPreferences) {
        DefaultLargeTilesRepositoryImpl defaultLargeTilesRepositoryImpl = this.defaultLargeTilesRepository;
        Set set = defaultLargeTilesRepositoryImpl.defaultLargeTiles;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set, 10));
        Iterator it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(((TileSpec) it.next()).getSpec());
        }
        Set<String> stringSet = sharedPreferences.getStringSet("large_tiles_specs", CollectionsKt.toSet(arrayList));
        if (stringSet != null) {
            Set<String> set2 = stringSet;
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set2, 10));
            for (String str : set2) {
                str.getClass();
                arrayList2.add(TileSpec.Companion.create(str));
            }
            Set set3 = CollectionsKt.toSet(arrayList2);
            if (set3 != null) {
                return set3;
            }
        }
        return defaultLargeTilesRepositoryImpl.defaultLargeTiles;
    }

    public final SharedPreferences getSharedPrefs(int i) {
        return ((UserFileManagerImpl) this.userFileManager).getSharedPreferences$1(i, "quick_settings_prefs");
    }
}
