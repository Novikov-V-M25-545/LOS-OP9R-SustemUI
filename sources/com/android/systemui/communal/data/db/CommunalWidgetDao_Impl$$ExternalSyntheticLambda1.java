package com.android.systemui.communal.data.db;

import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteConnectionUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import com.android.systemui.communal.data.db.CommunalWidgetDao_Impl;
import com.android.systemui.communal.nano.CommunalHubState;
import com.android.systemui.communal.shared.model.SpanValue;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ArrayIterator;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CommunalWidgetDao_Impl$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ CommunalWidgetDao_Impl f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ CommunalWidgetDao_Impl$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [com.android.systemui.communal.shared.model.SpanValue] */
    /* JADX WARN: Type inference failed for: r5v0, types: [com.android.systemui.communal.data.db.CommunalWidgetDao_Impl] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v5, types: [com.android.systemui.communal.shared.model.SpanValue$Fixed, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Exception {
        ?? fixed;
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (i) {
            case 0:
                CommunalWidgetDao_Impl communalWidgetDao_Impl = this.f$0;
                for (Map.Entry entry : ((Map) this.f$1).entrySet()) {
                    int iIntValue = ((Number) entry.getKey()).intValue();
                    int iIntValue2 = ((Number) entry.getValue()).intValue();
                    CommunalWidgetItem widgetByIdNow = communalWidgetDao_Impl.getWidgetByIdNow(iIntValue);
                    if (widgetByIdNow != null) {
                        long j = widgetByIdNow.itemId;
                        CommunalDatabase communalDatabase = communalWidgetDao_Impl.__db;
                        CommunalWidgetDao_Impl$$ExternalSyntheticLambda10 communalWidgetDao_Impl$$ExternalSyntheticLambda10 = new CommunalWidgetDao_Impl$$ExternalSyntheticLambda10();
                        communalWidgetDao_Impl$$ExternalSyntheticLambda10.f$0 = iIntValue2;
                        communalWidgetDao_Impl$$ExternalSyntheticLambda10.f$1 = j;
                        VarHandle.storeStoreFence();
                        DBUtil.performBlocking(communalDatabase, false, true, communalWidgetDao_Impl$$ExternalSyntheticLambda10);
                    }
                }
                return unit;
            case 1:
                ?? r5 = this.f$0;
                CommunalHubState communalHubState = (CommunalHubState) this.f$1;
                CommunalDatabase communalDatabase2 = r5.__db;
                DBUtil.performBlocking(communalDatabase2, false, true, new CommunalWidgetDao_Impl$$ExternalSyntheticLambda0(2));
                DBUtil.performBlocking(communalDatabase2, false, true, new CommunalWidgetDao_Impl$$ExternalSyntheticLambda0(1));
                for (CommunalHubState.CommunalWidgetItem communalWidgetItem : communalHubState.widgets) {
                    int i2 = communalWidgetItem.spanYNew;
                    if (i2 != 0) {
                        SpanValue.Responsive responsive = new SpanValue.Responsive();
                        responsive.value = i2;
                        VarHandle.storeStoreFence();
                        fixed = responsive;
                    } else {
                        fixed = 0;
                    }
                    if (fixed == 0) {
                        int iCoerceIn = RangesKt.coerceIn(communalWidgetItem.spanY, 3, 6);
                        fixed = new SpanValue.Fixed();
                        fixed.value = iCoerceIn;
                        VarHandle.storeStoreFence();
                    }
                    r5.addWidget(communalWidgetItem.widgetId, communalWidgetItem.componentName, Integer.valueOf(communalWidgetItem.rank), communalWidgetItem.userSerialNumber, fixed);
                }
                return unit;
            case 2:
                CommunalWidgetDao_Impl communalWidgetDao_Impl2 = this.f$0;
                CommunalWidgetItem[] communalWidgetItemArr = (CommunalWidgetItem[]) this.f$1;
                SQLiteConnection sQLiteConnection = (SQLiteConnection) obj;
                CommunalWidgetDao_Impl.AnonymousClass1 anonymousClass1 = communalWidgetDao_Impl2.__deleteAdapterOfCommunalWidgetItem;
                anonymousClass1.getClass();
                SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("DELETE FROM `communal_widget_table` WHERE `uid` = ?");
                try {
                    ArrayIterator it = ArrayIteratorKt.iterator(communalWidgetItemArr);
                    while (it.hasNext()) {
                        Object next = it.next();
                        if (next != null) {
                            anonymousClass1.bind(sQLiteStatementPrepare, next);
                            sQLiteStatementPrepare.step();
                            sQLiteStatementPrepare.reset();
                            SQLiteConnectionUtil.getTotalChangedRows(sQLiteConnection);
                        }
                        break;
                    }
                    AutoCloseableKt.closeFinally(sQLiteStatementPrepare, null);
                    return null;
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            default:
                CommunalWidgetDao_Impl communalWidgetDao_Impl3 = this.f$0;
                CommunalWidgetItem communalWidgetItem2 = (CommunalWidgetItem) this.f$1;
                SQLiteConnection sQLiteConnection2 = (SQLiteConnection) obj;
                CommunalWidgetDao_Impl.AnonymousClass1 anonymousClass12 = communalWidgetDao_Impl3.__updateAdapterOfCommunalWidgetItem;
                anonymousClass12.getClass();
                SQLiteStatement sQLiteStatementPrepare2 = sQLiteConnection2.prepare("UPDATE OR ABORT `communal_widget_table` SET `uid` = ?,`widget_id` = ?,`component_name` = ?,`item_id` = ?,`user_serial_number` = ?,`span_y` = ?,`span_y_new` = ? WHERE `uid` = ?");
                try {
                    anonymousClass12.bind(sQLiteStatementPrepare2, communalWidgetItem2);
                    sQLiteStatementPrepare2.step();
                    sQLiteStatementPrepare2.close();
                    SQLiteConnectionUtil.getTotalChangedRows(sQLiteConnection2);
                    return null;
                } finally {
                }
        }
    }
}
