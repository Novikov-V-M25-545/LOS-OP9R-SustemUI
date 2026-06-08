package com.android.systemui.qs.pipeline.data.repository;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.UserHandle;
import com.android.systemui.common.data.repository.PackageChangeRepository;
import com.android.systemui.common.data.repository.PackageChangeRepositoryImpl;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.EmptyList;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class InstalledTilesComponentRepositoryImpl {
    public final CoroutineScope backgroundScope;
    public final Context context;
    public final PackageChangeRepository packageChangeRepository;
    public final Map userMap = new LinkedHashMap();
    public static final Intent INTENT = new Intent("android.service.quicksettings.action.QS_TILE");
    public static final PackageManager.ResolveInfoFlags FLAGS = PackageManager.ResolveInfoFlags.of(786564);

    public InstalledTilesComponentRepositoryImpl(Context context, CoroutineScope coroutineScope, PackageChangeRepository packageChangeRepository) {
        this.context = context;
        this.backgroundScope = coroutineScope;
        this.packageChangeRepository = packageChangeRepository;
    }

    public final StateFlow getForUserLocked(int i) {
        Map map = this.userMap;
        Integer numValueOf = Integer.valueOf(i);
        Object objStateIn = map.get(numValueOf);
        if (objStateIn == null) {
            PackageManager packageManager = this.context.getUserId() == i ? this.context.getPackageManager() : this.context.createContextAsUser(UserHandle.of(i), 0).getPackageManager();
            FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart = FlowKt.onStart(((PackageChangeRepositoryImpl) this.packageChangeRepository).packageChanged(UserHandle.of(i)), new InstalledTilesComponentRepositoryImpl$getForUserLocked$1$1(2, null));
            InstalledTilesComponentRepositoryImpl$getForUserLocked$lambda$5$$inlined$map$1 installedTilesComponentRepositoryImpl$getForUserLocked$lambda$5$$inlined$map$1 = new InstalledTilesComponentRepositoryImpl$getForUserLocked$lambda$5$$inlined$map$1();
            installedTilesComponentRepositoryImpl$getForUserLocked$lambda$5$$inlined$map$1.$this_unsafeTransform$inlined = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart;
            installedTilesComponentRepositoryImpl$getForUserLocked$lambda$5$$inlined$map$1.this$0 = this;
            installedTilesComponentRepositoryImpl$getForUserLocked$lambda$5$$inlined$map$1.$userId$inlined = i;
            installedTilesComponentRepositoryImpl$getForUserLocked$lambda$5$$inlined$map$1.$packageManager$inlined = packageManager;
            VarHandle.storeStoreFence();
            objStateIn = FlowKt.stateIn(FlowKt.distinctUntilChanged(installedTilesComponentRepositoryImpl$getForUserLocked$lambda$5$$inlined$map$1), this.backgroundScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), EmptyList.INSTANCE);
            map.put(numValueOf, objStateIn);
        }
        return (StateFlow) objStateIn;
    }
}
