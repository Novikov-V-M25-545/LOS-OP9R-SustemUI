package com.android.systemui.keyguard.ui.binder;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.keyguard.shared.model.KeyguardBlueprint;
import com.android.systemui.keyguard.shared.model.KeyguardSection;
import com.android.systemui.keyguard.ui.view.layout.blueprints.transitions.IntraBlueprintTransition;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardClockViewModel;
import com.android.systemui.log.core.Logger;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardBlueprintViewBinder$bind$1$1$2$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ KeyguardBlueprint f$0;
    public /* synthetic */ ConstraintLayout f$1;
    public /* synthetic */ IntraBlueprintTransition.Config f$2;
    public /* synthetic */ Logger f$3;
    public /* synthetic */ KeyguardClockViewModel f$4;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        KeyguardBlueprint keyguardBlueprint = this.f$0;
        ConstraintLayout constraintLayout = this.f$1;
        IntraBlueprintTransition.Config config = this.f$2;
        Logger logger = this.f$3;
        KeyguardClockViewModel keyguardClockViewModel = this.f$4;
        List<KeyguardSection> list = config.rebuildSections;
        keyguardBlueprint.getClass();
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((KeyguardSection) it.next()).onRebuildBegin();
            }
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                ((KeyguardSection) it2.next()).removeViews(constraintLayout);
            }
            for (KeyguardSection keyguardSection : list) {
                keyguardSection.addViews(constraintLayout);
                keyguardSection.bindData(constraintLayout);
            }
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                ((KeyguardSection) it3.next()).onRebuildEnd();
            }
        }
        ConstraintSet constraintSet = new ConstraintSet();
        constraintSet.clone(constraintLayout);
        Iterator it4 = keyguardBlueprint.getSections().iterator();
        while (it4.hasNext()) {
            ((KeyguardSection) it4.next()).applyConstraints(constraintSet);
        }
        KeyguardBlueprintViewBinder.access$logConstraintSet(logger, constraintSet, keyguardClockViewModel);
        constraintSet.applyTo(constraintLayout);
        KeyguardBlueprintViewBinder.access$manuallySetDateWeatherConstraintsOnConstraintLayout(constraintSet, constraintLayout);
        return Unit.INSTANCE;
    }
}
