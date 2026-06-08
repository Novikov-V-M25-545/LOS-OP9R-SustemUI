package com.android.systemui.communal.ui.compose;

import android.widget.RemoteViews;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.foundation.lazy.grid.LazyGridIntervalContent;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.android.compose.animation.scene.ContentScope;
import com.android.systemui.communal.domain.model.CommunalContentModel;
import com.android.systemui.communal.shared.model.CommunalContentSize;
import com.android.systemui.communal.ui.compose.CommunalHubKt$WidgetContent$2$1;
import com.android.systemui.communal.ui.view.layout.sections.CommunalAppWidgetSection;
import com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel;
import com.android.systemui.communal.util.WindowSizeUtils;
import com.android.systemui.communal.widgets.WidgetConfigurator;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CommunalHubKt$$ExternalSyntheticLambda42 implements Function2 {
    public /* synthetic */ Ref$ObjectRef f$0;
    public /* synthetic */ MutableState f$1;
    public /* synthetic */ CommunalAppWidgetSection f$10;
    public /* synthetic */ ContentScope f$11;
    public /* synthetic */ WidgetConfigurator f$12;
    public /* synthetic */ State f$2;
    public /* synthetic */ WindowSizeUtils.WindowSizeCategory f$3;
    public /* synthetic */ LazyGridState f$4;
    public /* synthetic */ BaseCommunalViewModel f$5;
    public /* synthetic */ Ref$ObjectRef f$6;
    public /* synthetic */ PaddingValuesImpl f$7;
    public /* synthetic */ ContentListState f$8;
    public /* synthetic */ RemoteViews.InteractionHandler f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        State state;
        LazyGridIntervalContent lazyGridIntervalContent;
        List arrayList;
        int i;
        LazyGridIntervalContent lazyGridIntervalContent2;
        Ref$ObjectRef ref$ObjectRef = this.f$0;
        MutableState mutableState = this.f$1;
        State state2 = this.f$2;
        WindowSizeUtils.WindowSizeCategory windowSizeCategory = this.f$3;
        LazyGridState lazyGridState = this.f$4;
        BaseCommunalViewModel baseCommunalViewModel = this.f$5;
        Ref$ObjectRef ref$ObjectRef2 = this.f$6;
        PaddingValuesImpl paddingValuesImpl = this.f$7;
        ContentListState contentListState = this.f$8;
        RemoteViews.InteractionHandler interactionHandler = this.f$9;
        CommunalAppWidgetSection communalAppWidgetSection = this.f$10;
        ContentScope contentScope = this.f$11;
        WidgetConfigurator widgetConfigurator = this.f$12;
        LazyGridIntervalContent lazyGridIntervalContent3 = (LazyGridIntervalContent) obj;
        SizeInfo sizeInfo = (SizeInfo) obj2;
        mutableState.setValue(sizeInfo);
        if (sizeInfo != null) {
            List list = (List) ref$ObjectRef.element;
            state = state2;
            int i2 = (int) (sizeInfo.gridSize & 4294967295L);
            arrayList = new ArrayList();
            if (list == null || !list.isEmpty()) {
                Iterator it = list.iterator();
                i = 0;
                while (it.hasNext()) {
                    if ((((CommunalContentModel) it.next()) instanceof CommunalContentModel.Ongoing) && (i = i + 1) < 0) {
                        CollectionsKt__CollectionsKt.throwCountOverflow();
                        throw null;
                    }
                }
            } else {
                i = 0;
            }
            int i3 = i % i2;
            int i4 = i3 != 0 ? i2 - i3 : 0;
            Iterator it2 = list.iterator();
            int i5 = i2;
            while (it2.hasNext()) {
                Iterator it3 = it2;
                CommunalContentModel communalContentModel = (CommunalContentModel) it2.next();
                int i6 = i2;
                if (communalContentModel instanceof CommunalContentModel.Ongoing) {
                    if (i5 == 0) {
                        i5 = i6;
                    }
                    int i7 = (i4 <= 0 || i5 <= 1) ? 1 : 2;
                    lazyGridIntervalContent2 = lazyGridIntervalContent3;
                    ((CommunalContentModel.Ongoing) communalContentModel).setSize(CommunalContentSize.Responsive.m949boximpl(i7));
                    arrayList.add(communalContentModel);
                    i4 -= i7 - 1;
                    i5 -= i7;
                } else {
                    lazyGridIntervalContent2 = lazyGridIntervalContent3;
                    if (i > 0 && i5 > 0) {
                        arrayList.add(new CommunalContentModel.Spacer(CommunalContentSize.Responsive.m949boximpl(i5)));
                    }
                    arrayList.add(communalContentModel);
                    i5 = -1;
                }
                it2 = it3;
                i2 = i6;
                lazyGridIntervalContent3 = lazyGridIntervalContent2;
            }
            lazyGridIntervalContent = lazyGridIntervalContent3;
        } else {
            state = state2;
            lazyGridIntervalContent = lazyGridIntervalContent3;
            arrayList = (List) ref$ObjectRef.element;
        }
        CommunalHubKt$$ExternalSyntheticLambda48 communalHubKt$$ExternalSyntheticLambda48 = new CommunalHubKt$$ExternalSyntheticLambda48();
        CommunalHubKt$$ExternalSyntheticLambda32 communalHubKt$$ExternalSyntheticLambda32 = new CommunalHubKt$$ExternalSyntheticLambda32(1);
        communalHubKt$$ExternalSyntheticLambda32.f$0 = sizeInfo;
        VarHandle.storeStoreFence();
        int size = arrayList.size();
        CommunalHubKt$WidgetContent$2$1.AnonymousClass1 anonymousClass1 = new CommunalHubKt$WidgetContent$2$1.AnonymousClass1(2);
        anonymousClass1.$viewModel = communalHubKt$$ExternalSyntheticLambda48;
        anonymousClass1.$model = arrayList;
        VarHandle.storeStoreFence();
        CommunalHubKt$CommunalHubLazyGrid_MGE6UKE$lambda$116$$inlined$itemsIndexed$2 communalHubKt$CommunalHubLazyGrid_MGE6UKE$lambda$116$$inlined$itemsIndexed$2 = new CommunalHubKt$CommunalHubLazyGrid_MGE6UKE$lambda$116$$inlined$itemsIndexed$2();
        communalHubKt$CommunalHubLazyGrid_MGE6UKE$lambda$116$$inlined$itemsIndexed$2.$span = communalHubKt$$ExternalSyntheticLambda32;
        communalHubKt$CommunalHubLazyGrid_MGE6UKE$lambda$116$$inlined$itemsIndexed$2.$items = arrayList;
        VarHandle.storeStoreFence();
        CommunalHubKt$WidgetContent$3$1$1 communalHubKt$WidgetContent$3$1$1 = new CommunalHubKt$WidgetContent$3$1$1(1);
        communalHubKt$WidgetContent$3$1$1.$viewModel = arrayList;
        VarHandle.storeStoreFence();
        CommunalHubKt$CommunalHubLazyGrid_MGE6UKE$lambda$116$$inlined$itemsIndexed$4 communalHubKt$CommunalHubLazyGrid_MGE6UKE$lambda$116$$inlined$itemsIndexed$4 = new CommunalHubKt$CommunalHubLazyGrid_MGE6UKE$lambda$116$$inlined$itemsIndexed$4();
        communalHubKt$CommunalHubLazyGrid_MGE6UKE$lambda$116$$inlined$itemsIndexed$4.$items = arrayList;
        communalHubKt$CommunalHubLazyGrid_MGE6UKE$lambda$116$$inlined$itemsIndexed$4.$sizeInfo$inlined = sizeInfo;
        communalHubKt$CommunalHubLazyGrid_MGE6UKE$lambda$116$$inlined$itemsIndexed$4.$selectedKey$inlined = state;
        communalHubKt$CommunalHubLazyGrid_MGE6UKE$lambda$116$$inlined$itemsIndexed$4.$windowSize$inlined = windowSizeCategory;
        communalHubKt$CommunalHubLazyGrid_MGE6UKE$lambda$116$$inlined$itemsIndexed$4.$gridState$inlined = lazyGridState;
        communalHubKt$CommunalHubLazyGrid_MGE6UKE$lambda$116$$inlined$itemsIndexed$4.$viewModel$inlined = baseCommunalViewModel;
        communalHubKt$CommunalHubLazyGrid_MGE6UKE$lambda$116$$inlined$itemsIndexed$4.$dragDropState$inlined = ref$ObjectRef2;
        communalHubKt$CommunalHubLazyGrid_MGE6UKE$lambda$116$$inlined$itemsIndexed$4.$minContentPadding$inlined = paddingValuesImpl;
        communalHubKt$CommunalHubLazyGrid_MGE6UKE$lambda$116$$inlined$itemsIndexed$4.$contentListState$inlined = contentListState;
        communalHubKt$CommunalHubLazyGrid_MGE6UKE$lambda$116$$inlined$itemsIndexed$4.$interactionHandler$inlined = interactionHandler;
        communalHubKt$CommunalHubLazyGrid_MGE6UKE$lambda$116$$inlined$itemsIndexed$4.$widgetSection$inlined = communalAppWidgetSection;
        communalHubKt$CommunalHubLazyGrid_MGE6UKE$lambda$116$$inlined$itemsIndexed$4.$contentScope$inlined = contentScope;
        communalHubKt$CommunalHubLazyGrid_MGE6UKE$lambda$116$$inlined$itemsIndexed$4.$widgetConfigurator$inlined = widgetConfigurator;
        VarHandle.storeStoreFence();
        lazyGridIntervalContent.items(size, anonymousClass1, communalHubKt$CommunalHubLazyGrid_MGE6UKE$lambda$116$$inlined$itemsIndexed$2, communalHubKt$WidgetContent$3$1$1, ComposableLambdaKt.composableLambdaInstance(-1942245546, true, communalHubKt$CommunalHubLazyGrid_MGE6UKE$lambda$116$$inlined$itemsIndexed$4));
        return Unit.INSTANCE;
    }
}
