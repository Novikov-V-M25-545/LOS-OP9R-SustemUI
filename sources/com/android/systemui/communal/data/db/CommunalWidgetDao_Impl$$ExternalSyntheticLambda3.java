package com.android.systemui.communal.data.db;

import androidx.room.util.DBUtil;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CommunalWidgetDao_Impl$$ExternalSyntheticLambda3 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ CommunalWidgetDao_Impl f$0;
    public /* synthetic */ int f$1;

    public /* synthetic */ CommunalWidgetDao_Impl$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        CommunalDatabase communalDatabase;
        CommunalWidgetDao_Impl$$ExternalSyntheticLambda3 communalWidgetDao_Impl$$ExternalSyntheticLambda3;
        boolean z = true;
        int i = 0;
        switch (this.$r8$classId) {
            case 0:
                CommunalWidgetDao_Impl communalWidgetDao_Impl = this.f$0;
                CommunalWidgetItem widgetByIdNow = communalWidgetDao_Impl.getWidgetByIdNow(this.f$1);
                CommunalDatabase communalDatabase2 = communalWidgetDao_Impl.__db;
                if (widgetByIdNow == null) {
                    z = false;
                } else {
                    long j = widgetByIdNow.itemId;
                    CommunalWidgetDao_Impl$$ExternalSyntheticLambda11 communalWidgetDao_Impl$$ExternalSyntheticLambda11 = new CommunalWidgetDao_Impl$$ExternalSyntheticLambda11();
                    communalWidgetDao_Impl$$ExternalSyntheticLambda11.f$0 = j;
                    VarHandle.storeStoreFence();
                    DBUtil.performBlocking(communalDatabase2, false, true, communalWidgetDao_Impl$$ExternalSyntheticLambda11);
                    CommunalWidgetDao_Impl$$ExternalSyntheticLambda1 communalWidgetDao_Impl$$ExternalSyntheticLambda1 = new CommunalWidgetDao_Impl$$ExternalSyntheticLambda1(2);
                    communalWidgetDao_Impl$$ExternalSyntheticLambda1.f$0 = communalWidgetDao_Impl;
                    communalWidgetDao_Impl$$ExternalSyntheticLambda1.f$1 = new CommunalWidgetItem[]{widgetByIdNow};
                    VarHandle.storeStoreFence();
                    DBUtil.performBlocking(communalDatabase2, false, true, communalWidgetDao_Impl$$ExternalSyntheticLambda1);
                }
                return Boolean.valueOf(z);
            default:
                CommunalWidgetDao_Impl communalWidgetDao_Impl2 = this.f$0;
                int i2 = this.f$1;
                do {
                    communalDatabase = communalWidgetDao_Impl2.__db;
                    communalWidgetDao_Impl$$ExternalSyntheticLambda3 = new CommunalWidgetDao_Impl$$ExternalSyntheticLambda3(i);
                    communalWidgetDao_Impl$$ExternalSyntheticLambda3.f$0 = communalWidgetDao_Impl2;
                    communalWidgetDao_Impl$$ExternalSyntheticLambda3.f$1 = i2;
                    VarHandle.storeStoreFence();
                } while (((Boolean) DBUtil.performBlocking(communalDatabase, false, true, communalWidgetDao_Impl$$ExternalSyntheticLambda3)).booleanValue());
                return Unit.INSTANCE;
        }
    }
}
