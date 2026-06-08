package com.android.systemui.keyguard.ui.composable.elements;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import com.android.app.viewcapture.data.ViewNode;
import com.android.compose.animation.Easings;
import com.android.compose.animation.scene.SceneKey;
import com.android.compose.animation.scene.SceneTransitionsBuilder;
import com.android.compose.animation.scene.TransitionBuilderImpl;
import com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenSceneKeys;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LockscreenUpperRegionElementProvider.WideLayout f$0;

    public /* synthetic */ LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (i) {
            case 0:
                LockscreenUpperRegionElementProvider.WideLayout wideLayout = this.f$0;
                SceneTransitionsBuilder sceneTransitionsBuilder = (SceneTransitionsBuilder) obj;
                LockscreenSceneKeys.UpperRegion.WideLayout wideLayout2 = LockscreenSceneKeys.UpperRegion.WideLayout.INSTANCE;
                SceneKey centeredClock = wideLayout2.getCenteredClock();
                LockscreenSceneKeys.UpperRegion.WideLayout.TwoColumn twoColumn = LockscreenSceneKeys.UpperRegion.WideLayout.TwoColumn.INSTANCE;
                final int i2 = 0;
                SceneTransitionsBuilder.from$default(sceneTransitionsBuilder, centeredClock, twoColumn.getLargeClock(), null, null, null, new Function1() { // from class: com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        TransitionBuilderImpl transitionBuilderImpl = (TransitionBuilderImpl) obj2;
                        switch (i2) {
                            case 0:
                                transitionBuilderImpl.spec = AnimationSpecKt.tween$default(1000, 0, Easings.Emphasized, 2);
                                break;
                            default:
                                transitionBuilderImpl.spec = AnimationSpecKt.tween$default(1000, 0, Easings.Emphasized, 2);
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }, 60);
                final int i3 = 1;
                SceneTransitionsBuilder.from$default(sceneTransitionsBuilder, twoColumn.getLargeClock(), wideLayout2.getCenteredClock(), null, null, null, new Function1() { // from class: com.android.systemui.keyguard.ui.composable.elements.LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        TransitionBuilderImpl transitionBuilderImpl = (TransitionBuilderImpl) obj2;
                        switch (i3) {
                            case 0:
                                transitionBuilderImpl.spec = AnimationSpecKt.tween$default(1000, 0, Easings.Emphasized, 2);
                                break;
                            default:
                                transitionBuilderImpl.spec = AnimationSpecKt.tween$default(1000, 0, Easings.Emphasized, 2);
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }, 60);
                SceneKey centeredClock2 = wideLayout2.getCenteredClock();
                SceneKey smallClock = twoColumn.getSmallClock();
                LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda1 lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda1 = new LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda1(12);
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda1.f$0 = wideLayout;
                VarHandle.storeStoreFence();
                SceneTransitionsBuilder.from$default(sceneTransitionsBuilder, centeredClock2, smallClock, null, null, null, lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda1, 60);
                SceneKey smallClock2 = twoColumn.getSmallClock();
                SceneKey centeredClock3 = wideLayout2.getCenteredClock();
                LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda1 lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda12 = new LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda1(13);
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda12.f$0 = wideLayout;
                VarHandle.storeStoreFence();
                SceneTransitionsBuilder.from$default(sceneTransitionsBuilder, smallClock2, centeredClock3, null, null, null, lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda12, 60);
                SceneKey largeClock = twoColumn.getLargeClock();
                SceneKey smallClock3 = twoColumn.getSmallClock();
                LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda1 lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda13 = new LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda1(14);
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda13.f$0 = wideLayout;
                VarHandle.storeStoreFence();
                SceneTransitionsBuilder.from$default(sceneTransitionsBuilder, largeClock, smallClock3, null, null, null, lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda13, 60);
                SceneKey smallClock4 = twoColumn.getSmallClock();
                SceneKey largeClock2 = twoColumn.getLargeClock();
                LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda1 lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda14 = new LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda1(i3);
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda14.f$0 = wideLayout;
                VarHandle.storeStoreFence();
                SceneTransitionsBuilder.from$default(sceneTransitionsBuilder, smallClock4, largeClock2, null, null, null, lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda14, 60);
                break;
            case 1:
                LockscreenUpperRegionElementProvider.WideLayout wideLayout3 = this.f$0;
                LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda1 lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda15 = new LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda1(2);
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda15.f$0 = wideLayout3;
                VarHandle.storeStoreFence();
                LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda1 lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda16 = new LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda1(3);
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda16.f$0 = wideLayout3;
                VarHandle.storeStoreFence();
                LockscreenUpperRegionElementProvider.RegionLayout.configureClockTransition((TransitionBuilderImpl) obj, lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda15, lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda16);
                break;
            case 2:
                LockscreenUpperRegionElementProvider.RegionLayout.fadeLargeClock((TransitionBuilderImpl) obj);
                break;
            case 3:
                LockscreenUpperRegionElementProvider.RegionLayout.fadeSmallClock((TransitionBuilderImpl) obj);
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
            case 7:
                LockscreenUpperRegionElementProvider.RegionLayout.fadeLargeClock((TransitionBuilderImpl) obj);
                break;
            case 8:
                LockscreenUpperRegionElementProvider.RegionLayout.fadeSmallClock((TransitionBuilderImpl) obj);
                break;
            case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                LockscreenUpperRegionElementProvider.RegionLayout.fadeLargeClock((TransitionBuilderImpl) obj);
                break;
            case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                ((ReusableGraphicsLayerScope) obj).setTranslationX(((Number) this.f$0.viewModel.unfoldTranslations.start$delegate.getValue()).floatValue());
                break;
            case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                ((ReusableGraphicsLayerScope) obj).setTranslationX(((Number) this.f$0.viewModel.unfoldTranslations.end$delegate.getValue()).floatValue());
                break;
            case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                LockscreenUpperRegionElementProvider.WideLayout wideLayout4 = this.f$0;
                LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda1 lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17 = new LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda1(8);
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17.f$0 = wideLayout4;
                VarHandle.storeStoreFence();
                LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda1 lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda18 = new LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda1(9);
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda18.f$0 = wideLayout4;
                VarHandle.storeStoreFence();
                LockscreenUpperRegionElementProvider.RegionLayout.configureClockTransition((TransitionBuilderImpl) obj, lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda17, lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda18);
                break;
            case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                LockscreenUpperRegionElementProvider.WideLayout wideLayout5 = this.f$0;
                LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda1 lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda19 = new LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda1(4);
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda19.f$0 = wideLayout5;
                VarHandle.storeStoreFence();
                LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda1 lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda110 = new LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda1(5);
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda110.f$0 = wideLayout5;
                VarHandle.storeStoreFence();
                LockscreenUpperRegionElementProvider.RegionLayout.configureClockTransition((TransitionBuilderImpl) obj, lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda19, lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda110);
                break;
            default:
                LockscreenUpperRegionElementProvider.WideLayout wideLayout6 = this.f$0;
                LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda1 lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda111 = new LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda1(6);
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda111.f$0 = wideLayout6;
                VarHandle.storeStoreFence();
                LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda1 lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda112 = new LockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda1(7);
                lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda112.f$0 = wideLayout6;
                VarHandle.storeStoreFence();
                LockscreenUpperRegionElementProvider.RegionLayout.configureClockTransition((TransitionBuilderImpl) obj, lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda111, lockscreenUpperRegionElementProvider$WideLayout$$ExternalSyntheticLambda112);
                break;
        }
        return unit;
    }
}
