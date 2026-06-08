package com.android.systemui.communal.domain.interactor;

import android.appwidget.AppWidgetProviderInfo;
import android.content.ComponentName;
import android.graphics.Bitmap;
import android.os.UserHandle;
import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import com.android.systemui.communal.domain.model.CommunalContentModel;
import com.android.systemui.communal.shared.model.CommunalContentSize;
import com.android.systemui.communal.shared.model.CommunalWidgetContentModel;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class CommunalInteractor$widgetContent$3 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ CommunalInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommunalInteractor$widgetContent$3(CommunalInteractor communalInteractor, Continuation continuation) {
        super(3, continuation);
        this.this$0 = communalInteractor;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        CommunalInteractor$widgetContent$3 communalInteractor$widgetContent$3 = new CommunalInteractor$widgetContent$3(this.this$0, (Continuation) obj3);
        communalInteractor$widgetContent$3.L$0 = (List) obj;
        return communalInteractor$widgetContent$3.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CommunalContentModel.WidgetContent widget;
        List<CommunalWidgetContentModel> list = (List) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        CommunalInteractor communalInteractor = this.this$0;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (CommunalWidgetContentModel communalWidgetContentModel : list) {
            if (communalWidgetContentModel instanceof CommunalWidgetContentModel.Available) {
                CommunalWidgetContentModel.Available available = (CommunalWidgetContentModel.Available) communalWidgetContentModel;
                int i = available.appWidgetId;
                int i2 = available.rank;
                AppWidgetProviderInfo appWidgetProviderInfo = available.providerInfo;
                UserHandle profile = appWidgetProviderInfo.getProfile();
                widget = new CommunalContentModel.WidgetContent.Widget(i, i2, appWidgetProviderInfo, communalInteractor.userManager.isManagedProfile(profile.getIdentifier()) && communalInteractor.userManager.isQuietModeEnabled(profile), CommunalContentSize.Responsive.m949boximpl(available.spanY));
            } else {
                if (!(communalWidgetContentModel instanceof CommunalWidgetContentModel.Pending)) {
                    throw new NoWhenBranchMatchedException();
                }
                CommunalWidgetContentModel.Pending pending = (CommunalWidgetContentModel.Pending) communalWidgetContentModel;
                int i3 = pending.appWidgetId;
                int i4 = pending.rank;
                ComponentName componentName = pending.componentName;
                Bitmap bitmap = pending.icon;
                CommunalContentSize.Responsive responsiveM949boximpl = CommunalContentSize.Responsive.m949boximpl(pending.spanY);
                CommunalContentModel.WidgetContent.PendingWidget pendingWidget = new CommunalContentModel.WidgetContent.PendingWidget();
                pendingWidget.appWidgetId = i3;
                pendingWidget.rank = i4;
                pendingWidget.componentName = componentName;
                pendingWidget.size = responsiveM949boximpl;
                pendingWidget.icon = bitmap;
                pendingWidget.key = SubMenuBuilder$$ExternalSyntheticOutline0.m(i3, "pending_widget_");
                VarHandle.storeStoreFence();
                widget = pendingWidget;
            }
            arrayList.add(widget);
        }
        return arrayList;
    }
}
