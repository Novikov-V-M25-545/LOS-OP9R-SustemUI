package com.android.systemui.people.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.people.ui.viewmodel.PeopleViewModel;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PeopleScreenKt$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PeopleViewModel f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Object f$2;

    public /* synthetic */ PeopleScreenKt$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                PeopleViewModel peopleViewModel = this.f$0;
                MutableState mutableState = (MutableState) this.f$1;
                MutableState mutableState2 = (MutableState) this.f$2;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart("com.android.systemui.people.ui.compose.PeopleScreen.<anonymous> (PeopleScreen.kt:82)");
                    }
                    if (((List) mutableState.getValue()).isEmpty() && ((List) mutableState2.getValue()).isEmpty()) {
                        composer.startReplaceGroup(-291330381);
                        PeopleScreenEmptyKt.PeopleScreenEmpty(0, composer, null, peopleViewModel.onUserJourneyCancelled);
                        composer.endReplaceGroup();
                    } else {
                        composer.startReplaceGroup(-291440524);
                        PeopleScreenKt.PeopleScreenWithConversations((List) mutableState.getValue(), (List) mutableState2.getValue(), peopleViewModel.onTileClicked, null, composer, 0);
                        composer.endReplaceGroup();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                PeopleScreenKt.PeopleScreen(this.f$0, (Function1) this.f$1, (Modifier) this.f$2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(385));
                break;
        }
        return Unit.INSTANCE;
    }
}
