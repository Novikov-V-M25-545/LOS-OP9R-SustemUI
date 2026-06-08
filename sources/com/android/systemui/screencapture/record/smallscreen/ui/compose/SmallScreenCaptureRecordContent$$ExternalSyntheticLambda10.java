package com.android.systemui.screencapture.record.smallscreen.ui.compose;

import com.android.systemui.screencapture.common.domain.model.ScreenCaptureRecentTask;
import com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.RecordDetailsPopupType;
import com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.RecordDetailsTargetItemViewModel;
import com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.SmallScreenCaptureRecordViewModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SmallScreenCaptureRecordContent$$ExternalSyntheticLambda10 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SmallScreenCaptureRecordViewModel f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Object value;
        ArrayList arrayList;
        switch (this.$r8$classId) {
            case 0:
                SmallScreenCaptureRecordViewModel smallScreenCaptureRecordViewModel = this.f$0;
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                if (((Boolean) smallScreenCaptureRecordViewModel.shouldShowSettingsButton$delegate.getValue()).booleanValue()) {
                    smallScreenCaptureRecordViewModel.shouldShowDetails$delegate.setValue(bool);
                }
                break;
            default:
                SmallScreenCaptureRecordViewModel smallScreenCaptureRecordViewModel2 = this.f$0;
                ScreenCaptureRecentTask screenCaptureRecentTask = (ScreenCaptureRecentTask) obj;
                StateFlowImpl stateFlowImpl = smallScreenCaptureRecordViewModel2.recordDetailsTargetViewModel._items;
                do {
                    value = stateFlowImpl.getValue();
                    List<Object> list = (List) value;
                    if (list != null) {
                        arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                        for (Object singleApp : list) {
                            if (singleApp instanceof RecordDetailsTargetItemViewModel.SingleApp) {
                                singleApp = new RecordDetailsTargetItemViewModel.SingleApp(screenCaptureRecentTask);
                            }
                            arrayList.add(singleApp);
                        }
                    } else {
                        arrayList = null;
                    }
                } while (!stateFlowImpl.compareAndSet(value, arrayList));
                smallScreenCaptureRecordViewModel2.detailsPopup$delegate.setValue(RecordDetailsPopupType.Settings);
                break;
        }
        return Unit.INSTANCE;
    }
}
