package com.android.systemui.keyguard.ui.composable.elements;

import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenSceneKeys;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ LockscreenUpperRegionElementProvider.WideLayout f$0;
    public /* synthetic */ LockscreenUpperRegionElementProvider f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LockscreenUpperRegionElementProvider.WideLayout wideLayout = this.f$0;
        LockscreenUpperRegionElementProvider lockscreenUpperRegionElementProvider = this.f$1;
        LockscreenScope.NestedSceneScope nestedSceneScope = (LockscreenScope.NestedSceneScope) obj;
        nestedSceneScope.scene(LockscreenSceneKeys.UpperRegion.WideLayout.INSTANCE.getCenteredClock(), ComposableSingletons$LockscreenUpperRegionElementProviderKt.f38lambda$228599506);
        LockscreenSceneKeys.UpperRegion.WideLayout.TwoColumn twoColumn = LockscreenSceneKeys.UpperRegion.WideLayout.TwoColumn.INSTANCE;
        SceneKey largeClock = twoColumn.getLargeClock();
        LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda3 lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda3 = new LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda3(0);
        lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda3.f$0 = wideLayout;
        lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda3.f$1 = lockscreenUpperRegionElementProvider;
        VarHandle.storeStoreFence();
        nestedSceneScope.scene(largeClock, ComposableLambdaKt.composableLambdaInstance(1718521765, true, lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda3));
        SceneKey smallClock = twoColumn.getSmallClock();
        LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda3 lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda32 = new LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda3(1);
        lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda32.f$0 = wideLayout;
        lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda32.f$1 = lockscreenUpperRegionElementProvider;
        VarHandle.storeStoreFence();
        nestedSceneScope.scene(smallClock, ComposableLambdaKt.composableLambdaInstance(1207509606, true, lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda32));
        return Unit.INSTANCE;
    }
}
