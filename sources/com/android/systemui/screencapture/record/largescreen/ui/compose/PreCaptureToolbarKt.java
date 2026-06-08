package com.android.systemui.screencapture.record.largescreen.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.lifecycle.Hydrator$StateDelegateProvider$provideDelegate$1;
import com.android.systemui.screencapture.common.ui.compose.RadioButtonGroupItem;
import com.android.systemui.screencapture.common.ui.compose.ToolbarKt;
import com.android.systemui.screencapture.record.largescreen.ui.viewmodel.PreCaptureViewModel;
import com.android.systemui.screencapture.record.largescreen.ui.viewmodel.RadioButtonGroupItemViewModel;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.KProperty;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class PreCaptureToolbarKt {
    public static final void PreCaptureToolbar(PreCaptureViewModel preCaptureViewModel, Function0 function0, Modifier modifier, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-1049686267);
        int i2 = i | (composerStartRestartGroup.changedInstance(preCaptureViewModel) ? 4 : 2) | (composerStartRestartGroup.changedInstance(function0) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128) | (composerStartRestartGroup.changed(modifier) ? LineageHardwareManager.FEATURE_TOUCH_HOVERING : LineageHardwareManager.FEATURE_VIBRATOR);
        if (composerStartRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.screencapture.record.largescreen.ui.compose.PreCaptureToolbar (PreCaptureToolbar.kt:37)");
            }
            Hydrator$StateDelegateProvider$provideDelegate$1 hydrator$StateDelegateProvider$provideDelegate$1 = preCaptureViewModel.captureTypeButtonViewModels$delegate;
            KProperty kProperty = PreCaptureViewModel.$$delegatedProperties[6];
            List<RadioButtonGroupItemViewModel> list = (List) hydrator$StateDelegateProvider$provideDelegate$1.$internalState.getValue();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (RadioButtonGroupItemViewModel radioButtonGroupItemViewModel : list) {
                String str = radioButtonGroupItemViewModel.label;
                boolean z = radioButtonGroupItemViewModel.isSelected;
                arrayList.add(new RadioButtonGroupItem(z, radioButtonGroupItemViewModel.onClick, z ? radioButtonGroupItemViewModel.selectedIcon : radioButtonGroupItemViewModel.unselectedIcon, str, radioButtonGroupItemViewModel.contentDescription));
            }
            Hydrator$StateDelegateProvider$provideDelegate$1 hydrator$StateDelegateProvider$provideDelegate$12 = preCaptureViewModel.captureRegionButtonViewModels$delegate;
            KProperty kProperty2 = PreCaptureViewModel.$$delegatedProperties[7];
            List<RadioButtonGroupItemViewModel> list2 = (List) hydrator$StateDelegateProvider$provideDelegate$12.$internalState.getValue();
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            for (RadioButtonGroupItemViewModel radioButtonGroupItemViewModel2 : list2) {
                boolean z2 = radioButtonGroupItemViewModel2.isSelected;
                arrayList2.add(new RadioButtonGroupItem(z2, radioButtonGroupItemViewModel2.onClick, z2 ? radioButtonGroupItemViewModel2.selectedIcon : radioButtonGroupItemViewModel2.unselectedIcon, radioButtonGroupItemViewModel2.contentDescription, 8));
            }
            PreCaptureToolbarKt$$ExternalSyntheticLambda0 preCaptureToolbarKt$$ExternalSyntheticLambda0 = new PreCaptureToolbarKt$$ExternalSyntheticLambda0();
            preCaptureToolbarKt$$ExternalSyntheticLambda0.f$0 = preCaptureViewModel;
            preCaptureToolbarKt$$ExternalSyntheticLambda0.f$1 = arrayList2;
            VarHandle.storeStoreFence();
            int i3 = i2 >> 3;
            ToolbarKt.m2545ToolbarWHejsw(function0, modifier, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(1511295138, true, preCaptureToolbarKt$$ExternalSyntheticLambda0, composerStartRestartGroup, 54), composerStartRestartGroup, (i3 & 112) | 196614 | (i3 & 896));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            PreCaptureToolbarKt$$ExternalSyntheticLambda1 preCaptureToolbarKt$$ExternalSyntheticLambda1 = new PreCaptureToolbarKt$$ExternalSyntheticLambda1();
            preCaptureToolbarKt$$ExternalSyntheticLambda1.f$0 = preCaptureViewModel;
            preCaptureToolbarKt$$ExternalSyntheticLambda1.f$2 = function0;
            preCaptureToolbarKt$$ExternalSyntheticLambda1.f$3 = modifier;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(preCaptureToolbarKt$$ExternalSyntheticLambda1);
        }
    }
}
