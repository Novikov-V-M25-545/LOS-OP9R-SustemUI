package com.android.systemui.notifications.ui.composable.row;

import com.android.compose.animation.scene.MutableSceneTransitionLayoutStateImpl;
import com.android.systemui.statusbar.notification.row.ui.viewmodel.BundleHeaderViewModel;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BundleHeaderKt$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BundleHeaderViewModel f$0;
    public /* synthetic */ Object f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                BundleHeaderViewModel bundleHeaderViewModel = this.f$0;
                bundleHeaderViewModel.interactor.repository.state$delegate.setValue((MutableSceneTransitionLayoutStateImpl) this.f$1);
                BundleHeaderKt$BundleHeader$lambda$12$lambda$11$$inlined$onDispose$1 bundleHeaderKt$BundleHeader$lambda$12$lambda$11$$inlined$onDispose$1 = new BundleHeaderKt$BundleHeader$lambda$12$lambda$11$$inlined$onDispose$1(0);
                bundleHeaderKt$BundleHeader$lambda$12$lambda$11$$inlined$onDispose$1.$viewModel$inlined = bundleHeaderViewModel;
                VarHandle.storeStoreFence();
                return bundleHeaderKt$BundleHeader$lambda$12$lambda$11$$inlined$onDispose$1;
            default:
                BundleHeaderViewModel bundleHeaderViewModel2 = this.f$0;
                bundleHeaderViewModel2.interactor.composeScope = (CoroutineScope) this.f$1;
                BundleHeaderKt$BundleHeader$lambda$12$lambda$11$$inlined$onDispose$1 bundleHeaderKt$BundleHeader$lambda$12$lambda$11$$inlined$onDispose$12 = new BundleHeaderKt$BundleHeader$lambda$12$lambda$11$$inlined$onDispose$1(1);
                bundleHeaderKt$BundleHeader$lambda$12$lambda$11$$inlined$onDispose$12.$viewModel$inlined = bundleHeaderViewModel2;
                VarHandle.storeStoreFence();
                return bundleHeaderKt$BundleHeader$lambda$12$lambda$11$$inlined$onDispose$12;
        }
    }
}
