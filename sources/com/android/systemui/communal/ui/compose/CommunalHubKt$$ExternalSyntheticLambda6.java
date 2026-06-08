package com.android.systemui.communal.ui.compose;

import androidx.compose.material3.SheetState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.snapshots.StateListIterator;
import com.android.systemui.communal.domain.model.CommunalContentModel;
import com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel;
import com.android.systemui.communal.widgets.WidgetConfigurator;
import java.lang.invoke.VarHandle;
import java.util.ListIterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.StandaloneCoroutine;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CommunalHubKt$$ExternalSyntheticLambda6 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Object f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Integer numValueOf;
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (i) {
            case 0:
                BuildersKt.launch$default((CoroutineScope) this.f$0, null, null, new CommunalHubKt$WidgetConfigureButton$1$1$1$1((WidgetConfigurator) this.f$1, (CommunalContentModel.WidgetContent.Widget) this.f$2, null), 3);
                break;
            case 1:
                CoroutineScope coroutineScope = (CoroutineScope) this.f$0;
                SheetState sheetState = (SheetState) this.f$1;
                BaseCommunalViewModel baseCommunalViewModel = (BaseCommunalViewModel) this.f$2;
                StandaloneCoroutine standaloneCoroutineLaunch$default = BuildersKt.launch$default(coroutineScope, null, null, new CommunalHubKt$CommunalHub$6$8$1$1$1(sheetState, null), 3);
                CommunalHubKt$$ExternalSyntheticLambda28 communalHubKt$$ExternalSyntheticLambda28 = new CommunalHubKt$$ExternalSyntheticLambda28();
                communalHubKt$$ExternalSyntheticLambda28.f$0 = sheetState;
                communalHubKt$$ExternalSyntheticLambda28.f$1 = baseCommunalViewModel;
                VarHandle.storeStoreFence();
                standaloneCoroutineLaunch$default.invokeOnCompletion(communalHubKt$$ExternalSyntheticLambda28);
                break;
            default:
                MutableState mutableState = (MutableState) this.f$0;
                ContentListState contentListState = (ContentListState) this.f$1;
                BaseCommunalViewModel baseCommunalViewModel2 = (BaseCommunalViewModel) this.f$2;
                String str = (String) mutableState.getValue();
                if (str != null) {
                    ListIterator listIterator = contentListState.list.listIterator();
                    int i2 = 0;
                    while (true) {
                        StateListIterator stateListIterator = (StateListIterator) listIterator;
                        if (!stateListIterator.hasNext()) {
                            i2 = -1;
                        } else if (!Intrinsics.areEqual(((CommunalContentModel) stateListIterator.next()).getKey(), str)) {
                            i2++;
                        }
                    }
                    numValueOf = Integer.valueOf(i2);
                } else {
                    numValueOf = null;
                }
                if (numValueOf != null) {
                    contentListState.onRemove(numValueOf.intValue());
                    contentListState.onSaveList(null, null, null);
                    baseCommunalViewModel2.setSelectedKey(null);
                }
                break;
        }
        return unit;
    }
}
