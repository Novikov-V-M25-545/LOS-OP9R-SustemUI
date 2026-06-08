package com.android.systemui.communal.ui.compose;

import android.content.Context;
import androidx.compose.ui.semantics.CustomAccessibilityAction;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import com.android.systemui.communal.ui.viewmodel.CommunalViewModel;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CommunalTouchableSurfaceKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Context f$0;
    public /* synthetic */ CommunalViewModel f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Context context = this.f$0;
        CommunalViewModel communalViewModel = this.f$1;
        SemanticsConfiguration semanticsConfiguration = (SemanticsConfiguration) obj;
        SemanticsPropertiesKt.setContentDescription(semanticsConfiguration, context.getString(R.string.accessibility_content_description_for_communal_hub));
        String string = context.getString(R.string.accessibility_action_label_close_communal_hub);
        CommunalTouchableSurfaceKt$$ExternalSyntheticLambda3 communalTouchableSurfaceKt$$ExternalSyntheticLambda3 = new CommunalTouchableSurfaceKt$$ExternalSyntheticLambda3(0);
        communalTouchableSurfaceKt$$ExternalSyntheticLambda3.f$0 = communalViewModel;
        VarHandle.storeStoreFence();
        CustomAccessibilityAction customAccessibilityAction = new CustomAccessibilityAction(string, communalTouchableSurfaceKt$$ExternalSyntheticLambda3);
        String string2 = context.getString(R.string.accessibility_action_label_edit_widgets);
        CommunalTouchableSurfaceKt$$ExternalSyntheticLambda3 communalTouchableSurfaceKt$$ExternalSyntheticLambda32 = new CommunalTouchableSurfaceKt$$ExternalSyntheticLambda3(1);
        communalTouchableSurfaceKt$$ExternalSyntheticLambda32.f$0 = communalViewModel;
        VarHandle.storeStoreFence();
        SemanticsPropertiesKt.setCustomActions(semanticsConfiguration, Arrays.asList(customAccessibilityAction, new CustomAccessibilityAction(string2, communalTouchableSurfaceKt$$ExternalSyntheticLambda32)));
        return Unit.INSTANCE;
    }
}
