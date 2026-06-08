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
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardBlueprintViewBinder$bind$1$1$1$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ KeyguardBlueprint f$0;
    public /* synthetic */ ConstraintLayout f$1;
    public /* synthetic */ KeyguardBlueprint f$2;
    public /* synthetic */ IntraBlueprintTransition.Config f$3;
    public /* synthetic */ Logger f$4;
    public /* synthetic */ KeyguardClockViewModel f$5;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        List sections;
        KeyguardBlueprint keyguardBlueprint = this.f$0;
        ConstraintLayout constraintLayout = this.f$1;
        KeyguardBlueprint keyguardBlueprint2 = this.f$2;
        IntraBlueprintTransition.Config config = this.f$3;
        Logger logger = this.f$4;
        KeyguardClockViewModel keyguardClockViewModel = this.f$5;
        List list = config.rebuildSections;
        keyguardBlueprint.getClass();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((KeyguardSection) it.next()).onRebuildBegin();
        }
        if (keyguardBlueprint2 == null || (sections = keyguardBlueprint2.getSections()) == null) {
            sections = EmptyList.INSTANCE;
        }
        Set setSubtract = CollectionsKt.subtract(CollectionsKt.intersect(keyguardBlueprint.getSections(), sections), list);
        Iterator it2 = CollectionsKt.subtract(sections, setSubtract).iterator();
        while (it2.hasNext()) {
            ((KeyguardSection) it2.next()).removeViews(constraintLayout);
        }
        for (KeyguardSection keyguardSection : CollectionsKt.subtract(keyguardBlueprint.getSections(), setSubtract)) {
            keyguardSection.addViews(constraintLayout);
            keyguardSection.bindData(constraintLayout);
        }
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            ((KeyguardSection) it3.next()).onRebuildEnd();
        }
        ConstraintSet constraintSet = new ConstraintSet();
        constraintSet.clone(constraintLayout);
        ConstraintSet.Layout layout = new ConstraintSet.Layout();
        for (int i : constraintSet.getKnownIds()) {
            constraintSet.getConstraint(i).layout.copyFrom(layout);
        }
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
