package com.android.systemui.keyguard.ui.composable.elements;

import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.android.compose.animation.scene.SceneKey;
import com.android.compose.animation.scene.SceneTransitionsBuilder;
import com.android.compose.animation.scene.TransitionBuilderImpl;
import com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenSceneKeys;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LockscreenUpperRegionElementProvider$NarrowLayout$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LockscreenUpperRegionElementProvider.NarrowLayout f$0;

    public /* synthetic */ LockscreenUpperRegionElementProvider$NarrowLayout$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        int i2 = 5;
        Unit unit = Unit.INSTANCE;
        switch (i) {
            case 0:
                LockscreenUpperRegionElementProvider.NarrowLayout narrowLayout = this.f$0;
                SceneTransitionsBuilder sceneTransitionsBuilder = (SceneTransitionsBuilder) obj;
                LockscreenSceneKeys.UpperRegion.NarrowLayout narrowLayout2 = LockscreenSceneKeys.UpperRegion.NarrowLayout.INSTANCE;
                SceneKey smallClock = narrowLayout2.getSmallClock();
                SceneKey largeClock = narrowLayout2.getLargeClock();
                LockscreenUpperRegionElementProvider$NarrowLayout$$ExternalSyntheticLambda1 lockscreenUpperRegionElementProvider$NarrowLayout$$ExternalSyntheticLambda1 = new LockscreenUpperRegionElementProvider$NarrowLayout$$ExternalSyntheticLambda1(2);
                lockscreenUpperRegionElementProvider$NarrowLayout$$ExternalSyntheticLambda1.f$0 = narrowLayout;
                VarHandle.storeStoreFence();
                SceneTransitionsBuilder.from$default(sceneTransitionsBuilder, smallClock, largeClock, null, null, null, lockscreenUpperRegionElementProvider$NarrowLayout$$ExternalSyntheticLambda1, 60);
                SceneKey largeClock2 = narrowLayout2.getLargeClock();
                SceneKey smallClock2 = narrowLayout2.getSmallClock();
                LockscreenUpperRegionElementProvider$NarrowLayout$$ExternalSyntheticLambda1 lockscreenUpperRegionElementProvider$NarrowLayout$$ExternalSyntheticLambda12 = new LockscreenUpperRegionElementProvider$NarrowLayout$$ExternalSyntheticLambda1(3);
                lockscreenUpperRegionElementProvider$NarrowLayout$$ExternalSyntheticLambda12.f$0 = narrowLayout;
                VarHandle.storeStoreFence();
                SceneTransitionsBuilder.from$default(sceneTransitionsBuilder, largeClock2, smallClock2, null, null, null, lockscreenUpperRegionElementProvider$NarrowLayout$$ExternalSyntheticLambda12, 60);
                break;
            case 1:
                LockscreenUpperRegionElementProvider.NarrowLayout narrowLayout3 = this.f$0;
                LockscreenScope.NestedSceneScope nestedSceneScope = (LockscreenScope.NestedSceneScope) obj;
                LockscreenSceneKeys.UpperRegion.NarrowLayout narrowLayout4 = LockscreenSceneKeys.UpperRegion.NarrowLayout.INSTANCE;
                nestedSceneScope.scene(narrowLayout4.getLargeClock(), ComposableSingletons$LockscreenUpperRegionElementProviderKt.f37lambda$1828851610);
                SceneKey smallClock3 = narrowLayout4.getSmallClock();
                LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17 lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17 = new LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17(i2);
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17.f$0 = narrowLayout3;
                VarHandle.storeStoreFence();
                nestedSceneScope.scene(smallClock3, ComposableLambdaKt.composableLambdaInstance(1043916061, true, lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17));
                break;
            case 2:
                LockscreenUpperRegionElementProvider.NarrowLayout narrowLayout5 = this.f$0;
                LockscreenUpperRegionElementProvider$NarrowLayout$$ExternalSyntheticLambda1 lockscreenUpperRegionElementProvider$NarrowLayout$$ExternalSyntheticLambda13 = new LockscreenUpperRegionElementProvider$NarrowLayout$$ExternalSyntheticLambda1(4);
                lockscreenUpperRegionElementProvider$NarrowLayout$$ExternalSyntheticLambda13.f$0 = narrowLayout5;
                VarHandle.storeStoreFence();
                LockscreenUpperRegionElementProvider$NarrowLayout$$ExternalSyntheticLambda1 lockscreenUpperRegionElementProvider$NarrowLayout$$ExternalSyntheticLambda14 = new LockscreenUpperRegionElementProvider$NarrowLayout$$ExternalSyntheticLambda1(i2);
                lockscreenUpperRegionElementProvider$NarrowLayout$$ExternalSyntheticLambda14.f$0 = narrowLayout5;
                VarHandle.storeStoreFence();
                LockscreenUpperRegionElementProvider.RegionLayout.configureClockTransition((TransitionBuilderImpl) obj, lockscreenUpperRegionElementProvider$NarrowLayout$$ExternalSyntheticLambda13, lockscreenUpperRegionElementProvider$NarrowLayout$$ExternalSyntheticLambda14);
                break;
            case 3:
                LockscreenUpperRegionElementProvider.NarrowLayout narrowLayout6 = this.f$0;
                LockscreenUpperRegionElementProvider$NarrowLayout$$ExternalSyntheticLambda1 lockscreenUpperRegionElementProvider$NarrowLayout$$ExternalSyntheticLambda15 = new LockscreenUpperRegionElementProvider$NarrowLayout$$ExternalSyntheticLambda1(6);
                lockscreenUpperRegionElementProvider$NarrowLayout$$ExternalSyntheticLambda15.f$0 = narrowLayout6;
                VarHandle.storeStoreFence();
                LockscreenUpperRegionElementProvider$NarrowLayout$$ExternalSyntheticLambda1 lockscreenUpperRegionElementProvider$NarrowLayout$$ExternalSyntheticLambda16 = new LockscreenUpperRegionElementProvider$NarrowLayout$$ExternalSyntheticLambda1(7);
                lockscreenUpperRegionElementProvider$NarrowLayout$$ExternalSyntheticLambda16.f$0 = narrowLayout6;
                VarHandle.storeStoreFence();
                LockscreenUpperRegionElementProvider.RegionLayout.configureClockTransition((TransitionBuilderImpl) obj, lockscreenUpperRegionElementProvider$NarrowLayout$$ExternalSyntheticLambda15, lockscreenUpperRegionElementProvider$NarrowLayout$$ExternalSyntheticLambda16);
                break;
            case 4:
                LockscreenUpperRegionElementProvider.RegionLayout.fadeLargeClock((TransitionBuilderImpl) obj);
                break;
            case 5:
                LockscreenUpperRegionElementProvider.RegionLayout.fadeSmallClock((TransitionBuilderImpl) obj);
                break;
            case 6:
                LockscreenUpperRegionElementProvider.RegionLayout.fadeSmallClock((TransitionBuilderImpl) obj);
                break;
            default:
                LockscreenUpperRegionElementProvider.RegionLayout.fadeLargeClock((TransitionBuilderImpl) obj);
                break;
        }
        return unit;
    }
}
