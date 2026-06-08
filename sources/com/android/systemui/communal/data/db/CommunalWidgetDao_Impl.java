package com.android.systemui.communal.data.db;

import androidx.room.InvalidationTracker;
import androidx.room.coroutines.FlowUtil$createFlow$$inlined$map$1;
import androidx.room.util.DBUtil;
import androidx.sqlite.SQLiteStatement;
import com.android.systemui.communal.shared.model.SpanValue;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CommunalWidgetDao_Impl {
    public CommunalDatabase __db;
    public AnonymousClass1 __deleteAdapterOfCommunalWidgetItem;
    public AnonymousClass1 __updateAdapterOfCommunalWidgetItem;

    /* JADX INFO: renamed from: com.android.systemui.communal.data.db.CommunalWidgetDao_Impl$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 {
        public final /* synthetic */ int $r8$classId;

        public final void bind(SQLiteStatement sQLiteStatement, Object obj) {
            switch (this.$r8$classId) {
                case 0:
                    sQLiteStatement.bindLong(1, ((CommunalWidgetItem) obj).uid);
                    break;
                default:
                    CommunalWidgetItem communalWidgetItem = (CommunalWidgetItem) obj;
                    long j = communalWidgetItem.uid;
                    sQLiteStatement.bindLong(1, j);
                    sQLiteStatement.bindLong(2, communalWidgetItem.widgetId);
                    String str = communalWidgetItem.componentName;
                    if (str == null) {
                        sQLiteStatement.bindNull(3);
                    } else {
                        sQLiteStatement.bindText(3, str);
                    }
                    sQLiteStatement.bindLong(4, communalWidgetItem.itemId);
                    sQLiteStatement.bindLong(5, communalWidgetItem.userSerialNumber);
                    sQLiteStatement.bindLong(6, communalWidgetItem.spanY);
                    sQLiteStatement.bindLong(7, communalWidgetItem.spanYNew);
                    sQLiteStatement.bindLong(8, j);
                    break;
            }
        }
    }

    public final long addWidget(int i, String str, Integer num, int i2, SpanValue spanValue) {
        CommunalDatabase communalDatabase = this.__db;
        CommunalWidgetDao_Impl$$ExternalSyntheticLambda2 communalWidgetDao_Impl$$ExternalSyntheticLambda2 = new CommunalWidgetDao_Impl$$ExternalSyntheticLambda2(1);
        communalWidgetDao_Impl$$ExternalSyntheticLambda2.f$0 = this;
        communalWidgetDao_Impl$$ExternalSyntheticLambda2.f$1 = i;
        communalWidgetDao_Impl$$ExternalSyntheticLambda2.f$2 = str;
        communalWidgetDao_Impl$$ExternalSyntheticLambda2.f$3 = num;
        communalWidgetDao_Impl$$ExternalSyntheticLambda2.f$4 = i2;
        communalWidgetDao_Impl$$ExternalSyntheticLambda2.f$5 = spanValue;
        VarHandle.storeStoreFence();
        return ((Long) DBUtil.performBlocking(communalDatabase, false, true, communalWidgetDao_Impl$$ExternalSyntheticLambda2)).longValue();
    }

    public final CommunalWidgetItem getWidgetByIdNow(int i) {
        CommunalDatabase communalDatabase = this.__db;
        CommunalWidgetDao_Impl$$ExternalSyntheticLambda8 communalWidgetDao_Impl$$ExternalSyntheticLambda8 = new CommunalWidgetDao_Impl$$ExternalSyntheticLambda8(0);
        communalWidgetDao_Impl$$ExternalSyntheticLambda8.f$0 = i;
        VarHandle.storeStoreFence();
        return (CommunalWidgetItem) DBUtil.performBlocking(communalDatabase, true, false, communalWidgetDao_Impl$$ExternalSyntheticLambda8);
    }

    public final FlowUtil$createFlow$$inlined$map$1 getWidgets() {
        CommunalDatabase communalDatabase = this.__db;
        String[] strArr = {"communal_widget_table", "communal_item_rank_table"};
        CommunalWidgetDao_Impl$$ExternalSyntheticLambda0 communalWidgetDao_Impl$$ExternalSyntheticLambda0 = new CommunalWidgetDao_Impl$$ExternalSyntheticLambda0(0);
        InvalidationTracker invalidationTracker = communalDatabase.internalTracker;
        if (invalidationTracker == null) {
            invalidationTracker = null;
        }
        Flow flowBuffer$default = FlowKt.buffer$default(invalidationTracker.createFlow((String[]) Arrays.copyOf(strArr, 2)), -1, 2);
        FlowUtil$createFlow$$inlined$map$1 flowUtil$createFlow$$inlined$map$1 = new FlowUtil$createFlow$$inlined$map$1();
        flowUtil$createFlow$$inlined$map$1.$this_unsafeTransform$inlined = flowBuffer$default;
        flowUtil$createFlow$$inlined$map$1.$db$inlined = communalDatabase;
        flowUtil$createFlow$$inlined$map$1.$block$inlined = communalWidgetDao_Impl$$ExternalSyntheticLambda0;
        VarHandle.storeStoreFence();
        return flowUtil$createFlow$$inlined$map$1;
    }
}
