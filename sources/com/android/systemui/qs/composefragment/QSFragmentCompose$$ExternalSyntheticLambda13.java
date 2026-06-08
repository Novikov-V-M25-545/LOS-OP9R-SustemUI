package com.android.systemui.qs.composefragment;

import android.os.Trace;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.semantics.CustomAccessibilityAction;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.unit.IntOffsetKt;
import com.android.compose.animation.scene.content.state.TransitionState;
import com.android.systemui.qs.composefragment.viewmodel.QSFragmentComposeViewModel;
import java.lang.invoke.VarHandle;
import java.util.Collections;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class QSFragmentCompose$$ExternalSyntheticLambda13 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ QSFragmentCompose$$ExternalSyntheticLambda13(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (i) {
            case 0:
                String str = (String) this.f$0;
                Runnable runnable = (Runnable) this.f$1;
                QSFragmentCompose$$ExternalSyntheticLambda11 qSFragmentCompose$$ExternalSyntheticLambda11 = new QSFragmentCompose$$ExternalSyntheticLambda11(2);
                qSFragmentCompose$$ExternalSyntheticLambda11.f$0 = runnable;
                VarHandle.storeStoreFence();
                SemanticsPropertiesKt.setCustomActions((SemanticsConfiguration) obj, Collections.singletonList(new CustomAccessibilityAction(str, qSFragmentCompose$$ExternalSyntheticLambda11)));
                break;
            case 1:
                QSFragmentCompose$CollapsableQuickSettingsSTL$nextCookie$1$1 qSFragmentCompose$CollapsableQuickSettingsSTL$nextCookie$1$1 = (QSFragmentCompose$CollapsableQuickSettingsSTL$nextCookie$1$1) this.f$0;
                Map map = (Map) this.f$1;
                TransitionState.Transition transition = (TransitionState.Transition) obj;
                int i2 = qSFragmentCompose$CollapsableQuickSettingsSTL$nextCookie$1$1.value;
                qSFragmentCompose$CollapsableQuickSettingsSTL$nextCookie$1$1.value = i2 + 1;
                map.put(transition, Integer.valueOf(i2));
                Trace.beginAsyncSection("CollapsableQuickSettingsSTL ".concat(SceneKeys.getDebugName(transition)), i2);
                break;
            case 2:
                QSFragmentCompose qSFragmentCompose = (QSFragmentCompose) this.f$0;
                Placeable placeable = (Placeable) this.f$1;
                Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
                QSFragmentComposeViewModel qSFragmentComposeViewModel = qSFragmentCompose.viewModel;
                if ((qSFragmentComposeViewModel != null ? qSFragmentComposeViewModel : null).isQsVisibleAndAnyShadeExpanded()) {
                    placementScope.place(placeable, 0, 0, 0.0f);
                }
                break;
            default:
                QSFragmentCompose qSFragmentCompose2 = (QSFragmentCompose) this.f$0;
                MutableState mutableState = (MutableState) this.f$1;
                LayoutCoordinates layoutCoordinates = (LayoutCoordinates) obj;
                long jM755roundk4lQ0M = IntOffsetKt.m755roundk4lQ0M(layoutCoordinates.mo554localToRootMKHz9U(0L));
                int i3 = (int) (jM755roundk4lQ0M >> 32);
                int i4 = (int) (jM755roundk4lQ0M & 4294967295L);
                qSFragmentCompose2.qqsPositionOnRoot.set(i3, i4, ((int) (layoutCoordinates.mo551getSizeYbymL2g() >> 32)) + i3, ((int) (layoutCoordinates.mo551getSizeYbymL2g() & 4294967295L)) + i4);
                if (((Number) mutableState.getValue()).floatValue() == 1.0f) {
                    QSFragmentComposeViewModel qSFragmentComposeViewModel2 = qSFragmentCompose2.viewModel;
                    (qSFragmentComposeViewModel2 != null ? qSFragmentComposeViewModel2 : null).qqsHeight$delegate.setValue(Integer.valueOf((int) (layoutCoordinates.mo551getSizeYbymL2g() & 4294967295L)));
                }
                break;
        }
        return unit;
    }
}
