package com.android.systemui.notifications.ui.composable.row;

import android.content.res.Resources;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import com.android.compose.animation.scene.SceneKey;
import com.android.compose.animation.scene.SceneTransitionLayoutScope;
import com.android.systemui.statusbar.notification.row.domain.interactor.BundleInteractor;
import com.android.systemui.statusbar.notification.row.ui.viewmodel.BundleHeaderViewModel;
import com.android.systemui.util.PluralMessageFormaterKt;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BundleHeaderKt$$ExternalSyntheticLambda3 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                BundleHeaderViewModel bundleHeaderViewModel = (BundleHeaderViewModel) obj2;
                SceneTransitionLayoutScope sceneTransitionLayoutScope = (SceneTransitionLayoutScope) obj;
                SceneKey sceneKey = BundleHeader$Scenes.Collapsed;
                BundleHeaderKt$$ExternalSyntheticLambda6 bundleHeaderKt$$ExternalSyntheticLambda6 = new BundleHeaderKt$$ExternalSyntheticLambda6(i);
                bundleHeaderKt$$ExternalSyntheticLambda6.f$0 = bundleHeaderViewModel;
                VarHandle.storeStoreFence();
                SceneTransitionLayoutScope.scene$default(sceneTransitionLayoutScope, sceneKey, null, ComposableLambdaKt.composableLambdaInstance(275067999, true, bundleHeaderKt$$ExternalSyntheticLambda6), 14);
                SceneKey sceneKey2 = BundleHeader$Scenes.Expanded;
                BundleHeaderKt$$ExternalSyntheticLambda6 bundleHeaderKt$$ExternalSyntheticLambda62 = new BundleHeaderKt$$ExternalSyntheticLambda6(1);
                bundleHeaderKt$$ExternalSyntheticLambda62.f$0 = bundleHeaderViewModel;
                VarHandle.storeStoreFence();
                SceneTransitionLayoutScope.scene$default(sceneTransitionLayoutScope, sceneKey2, null, ComposableLambdaKt.composableLambdaInstance(2000476808, true, bundleHeaderKt$$ExternalSyntheticLambda62), 14);
                break;
            case 1:
                SemanticsConfiguration semanticsConfiguration = (SemanticsConfiguration) obj;
                BundleInteractor bundleInteractor = ((BundleHeaderViewModel) obj2).interactor;
                Resources resources = bundleInteractor.context.getResources();
                Integer num = (Integer) bundleInteractor.repository.numberOfChildren$delegate.getValue();
                SemanticsPropertiesKt.setContentDescription(semanticsConfiguration, PluralMessageFormaterKt.icuMessageFormat(resources, R.string.notification_bundle_header_counter, num != null ? num.intValue() : 0));
                break;
            default:
                List list = (List) obj2;
                Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
                int size = list.size();
                int i2 = 0;
                for (int i3 = 0; i3 < size; i3++) {
                    i2 += ((Placeable) list.get(i3)).width / 2;
                }
                int size2 = list.size();
                while (i < size2) {
                    Placeable placeable = (Placeable) list.get(i);
                    int i4 = i2 - (placeable.width / 2);
                    Placeable.PlacementScope.placeRelative$default(placementScope, placeable, i4, 0, 0.0f, 4, null);
                    i++;
                    i2 = i4;
                }
                break;
        }
        return unit;
    }
}
