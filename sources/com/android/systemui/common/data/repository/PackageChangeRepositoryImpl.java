package com.android.systemui.common.data.repository;

import android.os.UserHandle;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PackageChangeRepositoryImpl implements PackageChangeRepository {
    public final Lazy monitor$delegate;
    public final DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass12 monitorFactory;
    public final ReadonlyStateFlow packageInstallSessionsForPrimaryUser;

    public PackageChangeRepositoryImpl(PackageInstallerMonitor packageInstallerMonitor, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass12 anonymousClass12) {
        this.monitorFactory = anonymousClass12;
        PackageChangeRepositoryImpl$$ExternalSyntheticLambda0 packageChangeRepositoryImpl$$ExternalSyntheticLambda0 = new PackageChangeRepositoryImpl$$ExternalSyntheticLambda0();
        packageChangeRepositoryImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.monitor$delegate = LazyKt__LazyJVMKt.lazy(packageChangeRepositoryImpl$$ExternalSyntheticLambda0);
        this.packageInstallSessionsForPrimaryUser = packageInstallerMonitor.installSessionsForPrimaryUser;
    }

    public final PackageChangeRepositoryImpl$packageChanged$$inlined$filter$1 packageChanged(UserHandle userHandle) {
        PackageUpdateMonitor packageUpdateMonitor = (PackageUpdateMonitor) this.monitor$delegate.getValue();
        FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 flowKt__TransformKt$onEach$$inlined$unsafeTransform$1OnEach = FlowKt.onEach(packageUpdateMonitor._packageChanged, new PackageUpdateMonitor$packageChanged$1(2, packageUpdateMonitor.logger, PackageUpdateLogger.class, "logChange", "logChange(Lcom/android/systemui/common/shared/model/PackageChangeModel;)V", 4));
        PackageChangeRepositoryImpl$packageChanged$$inlined$filter$1 packageChangeRepositoryImpl$packageChanged$$inlined$filter$1 = new PackageChangeRepositoryImpl$packageChanged$$inlined$filter$1();
        packageChangeRepositoryImpl$packageChanged$$inlined$filter$1.$this_unsafeTransform$inlined = flowKt__TransformKt$onEach$$inlined$unsafeTransform$1OnEach;
        packageChangeRepositoryImpl$packageChanged$$inlined$filter$1.$user$inlined = userHandle;
        VarHandle.storeStoreFence();
        return packageChangeRepositoryImpl$packageChanged$$inlined$filter$1;
    }
}
