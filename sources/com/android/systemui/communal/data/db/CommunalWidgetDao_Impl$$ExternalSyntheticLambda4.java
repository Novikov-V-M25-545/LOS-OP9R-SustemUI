package com.android.systemui.communal.data.db;

import androidx.room.util.DBUtil;
import com.android.systemui.communal.shared.model.SpanValue;
import com.android.systemui.communal.shared.model.SpanValueKt;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CommunalWidgetDao_Impl$$ExternalSyntheticLambda4 implements Function1 {
    public /* synthetic */ CommunalWidgetDao_Impl f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ SpanValue f$2;
    public /* synthetic */ Map f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        CommunalWidgetDao_Impl communalWidgetDao_Impl = this.f$0;
        int i = this.f$1;
        SpanValue spanValue = this.f$2;
        Map map = this.f$3;
        CommunalWidgetItem widgetByIdNow = communalWidgetDao_Impl.getWidgetByIdNow(i);
        CommunalDatabase communalDatabase = communalWidgetDao_Impl.__db;
        int i2 = 0;
        if (widgetByIdNow != null) {
            CommunalWidgetItem communalWidgetItem = new CommunalWidgetItem(widgetByIdNow.uid, widgetByIdNow.widgetId, widgetByIdNow.componentName, widgetByIdNow.itemId, widgetByIdNow.userSerialNumber, SpanValueKt.toFixed(spanValue), SpanValueKt.toResponsive(spanValue));
            CommunalWidgetDao_Impl$$ExternalSyntheticLambda1 communalWidgetDao_Impl$$ExternalSyntheticLambda1 = new CommunalWidgetDao_Impl$$ExternalSyntheticLambda1(3);
            communalWidgetDao_Impl$$ExternalSyntheticLambda1.f$0 = communalWidgetDao_Impl;
            communalWidgetDao_Impl$$ExternalSyntheticLambda1.f$1 = communalWidgetItem;
            VarHandle.storeStoreFence();
            DBUtil.performBlocking(communalDatabase, false, true, communalWidgetDao_Impl$$ExternalSyntheticLambda1);
        }
        CommunalWidgetDao_Impl$$ExternalSyntheticLambda1 communalWidgetDao_Impl$$ExternalSyntheticLambda12 = new CommunalWidgetDao_Impl$$ExternalSyntheticLambda1(i2);
        communalWidgetDao_Impl$$ExternalSyntheticLambda12.f$0 = communalWidgetDao_Impl;
        communalWidgetDao_Impl$$ExternalSyntheticLambda12.f$1 = map;
        VarHandle.storeStoreFence();
        DBUtil.performBlocking(communalDatabase, false, true, communalWidgetDao_Impl$$ExternalSyntheticLambda12);
        return Unit.INSTANCE;
    }
}
