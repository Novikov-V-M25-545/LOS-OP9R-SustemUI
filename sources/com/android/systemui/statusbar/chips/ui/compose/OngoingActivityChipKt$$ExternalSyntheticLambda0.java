package com.android.systemui.statusbar.chips.ui.compose;

import android.content.res.ColorStateList;
import android.widget.FrameLayout;
import com.android.systemui.animation.Expandable;
import com.android.systemui.statusbar.StatusBarIconView;
import com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel;
import com.android.wm.shell.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class OngoingActivityChipKt$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                ((OngoingActivityChipModel.ClickBehavior.ExpandAction) ((OngoingActivityChipModel.ClickBehavior) obj2)).onClick.invoke((Expandable) obj);
                break;
            case 1:
                ((OngoingActivityChipModel.ClickBehavior.ShowHeadsUpNotification) ((OngoingActivityChipModel.ClickBehavior) obj2)).onClick.invoke();
                break;
            case 2:
                ((OngoingActivityChipModel.ClickBehavior.HideHeadsUpNotification) ((OngoingActivityChipModel.ClickBehavior) obj2)).onClick.invoke();
                break;
            default:
                ColorStateList colorStateList = (ColorStateList) obj2;
                StatusBarIconView statusBarIconView = (StatusBarIconView) ((FrameLayout) obj).findViewById(R.id.ongoing_activity_chip_custom_icon);
                if (statusBarIconView != null) {
                    statusBarIconView.setImageTintList(colorStateList);
                }
                break;
        }
        return unit;
    }
}
