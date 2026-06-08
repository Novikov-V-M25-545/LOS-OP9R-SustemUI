package com.android.systemui.communal.data.db;

import androidx.room.AmbiguousColumnResolver;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CommunalWidgetDao_Impl$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ CommunalWidgetDao_Impl$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    /* JADX WARN: Finally extract failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Exception {
        SQLiteStatement sQLiteStatementPrepare;
        switch (this.$r8$classId) {
            case 0:
                sQLiteStatementPrepare = ((SQLiteConnection) obj).prepare("SELECT * FROM communal_widget_table JOIN communal_item_rank_table ON communal_item_rank_table.uid = communal_widget_table.item_id ORDER BY communal_item_rank_table.rank ASC");
                try {
                    int columnCount = sQLiteStatementPrepare.getColumnCount();
                    ArrayList arrayList = new ArrayList(columnCount);
                    char c = 0;
                    for (int i = 0; i < columnCount; i++) {
                        arrayList.add(sQLiteStatementPrepare.getColumnName(i));
                    }
                    int[][] iArrResolve = AmbiguousColumnResolver.resolve(arrayList, new String[][]{new String[]{"uid", "rank"}, new String[]{"uid", "widget_id", "component_name", "item_id", "user_serial_number", "span_y", "span_y_new"}});
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    while (sQLiteStatementPrepare.step()) {
                        CommunalItemRank communalItemRank = new CommunalItemRank((int) sQLiteStatementPrepare.getLong(iArrResolve[c][1]), sQLiteStatementPrepare.getLong(iArrResolve[c][c]));
                        if (sQLiteStatementPrepare.isNull(iArrResolve[1][c]) && sQLiteStatementPrepare.isNull(iArrResolve[1][1]) && sQLiteStatementPrepare.isNull(iArrResolve[1][2]) && sQLiteStatementPrepare.isNull(iArrResolve[1][3]) && sQLiteStatementPrepare.isNull(iArrResolve[1][4]) && sQLiteStatementPrepare.isNull(iArrResolve[1][5]) && sQLiteStatementPrepare.isNull(iArrResolve[1][6])) {
                            linkedHashMap.put(communalItemRank, null);
                        } else {
                            CommunalWidgetItem communalWidgetItem = new CommunalWidgetItem(sQLiteStatementPrepare.getLong(iArrResolve[1][c]), (int) sQLiteStatementPrepare.getLong(iArrResolve[1][1]), sQLiteStatementPrepare.isNull(iArrResolve[1][2]) ? null : sQLiteStatementPrepare.getText(iArrResolve[1][2]), sQLiteStatementPrepare.getLong(iArrResolve[1][3]), (int) sQLiteStatementPrepare.getLong(iArrResolve[1][4]), (int) sQLiteStatementPrepare.getLong(iArrResolve[1][5]), (int) sQLiteStatementPrepare.getLong(iArrResolve[1][6]));
                            if (!linkedHashMap.containsKey(communalItemRank)) {
                                linkedHashMap.put(communalItemRank, communalWidgetItem);
                            }
                            c = 0;
                        }
                        break;
                    }
                    return linkedHashMap;
                } catch (Throwable th) {
                    throw th;
                }
            case 1:
                try {
                    ((SQLiteConnection) obj).prepare("DELETE FROM communal_item_rank_table").step();
                    return null;
                } finally {
                }
            case 2:
                try {
                    ((SQLiteConnection) obj).prepare("DELETE FROM communal_widget_table").step();
                    return null;
                } finally {
                }
            default:
                sQLiteStatementPrepare = ((SQLiteConnection) obj).prepare("SELECT * FROM communal_widget_table JOIN communal_item_rank_table ON communal_item_rank_table.uid = communal_widget_table.item_id ORDER BY communal_item_rank_table.rank ASC");
                try {
                    int columnCount2 = sQLiteStatementPrepare.getColumnCount();
                    ArrayList arrayList2 = new ArrayList(columnCount2);
                    char c2 = 0;
                    for (int i2 = 0; i2 < columnCount2; i2++) {
                        arrayList2.add(sQLiteStatementPrepare.getColumnName(i2));
                    }
                    int[][] iArrResolve2 = AmbiguousColumnResolver.resolve(arrayList2, new String[][]{new String[]{"uid", "rank"}, new String[]{"uid", "widget_id", "component_name", "item_id", "user_serial_number", "span_y", "span_y_new"}});
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    while (sQLiteStatementPrepare.step()) {
                        CommunalItemRank communalItemRank2 = new CommunalItemRank((int) sQLiteStatementPrepare.getLong(iArrResolve2[c2][1]), sQLiteStatementPrepare.getLong(iArrResolve2[c2][c2]));
                        if (sQLiteStatementPrepare.isNull(iArrResolve2[1][c2]) && sQLiteStatementPrepare.isNull(iArrResolve2[1][1]) && sQLiteStatementPrepare.isNull(iArrResolve2[1][2]) && sQLiteStatementPrepare.isNull(iArrResolve2[1][3]) && sQLiteStatementPrepare.isNull(iArrResolve2[1][4]) && sQLiteStatementPrepare.isNull(iArrResolve2[1][5]) && sQLiteStatementPrepare.isNull(iArrResolve2[1][6])) {
                            linkedHashMap2.put(communalItemRank2, null);
                        } else {
                            CommunalWidgetItem communalWidgetItem2 = new CommunalWidgetItem(sQLiteStatementPrepare.getLong(iArrResolve2[1][c2]), (int) sQLiteStatementPrepare.getLong(iArrResolve2[1][1]), sQLiteStatementPrepare.isNull(iArrResolve2[1][2]) ? null : sQLiteStatementPrepare.getText(iArrResolve2[1][2]), sQLiteStatementPrepare.getLong(iArrResolve2[1][3]), (int) sQLiteStatementPrepare.getLong(iArrResolve2[1][4]), (int) sQLiteStatementPrepare.getLong(iArrResolve2[1][5]), (int) sQLiteStatementPrepare.getLong(iArrResolve2[1][6]));
                            if (!linkedHashMap2.containsKey(communalItemRank2)) {
                                linkedHashMap2.put(communalItemRank2, communalWidgetItem2);
                            }
                            c2 = 0;
                        }
                        break;
                    }
                    return linkedHashMap2;
                } catch (Throwable th2) {
                    throw th2;
                }
        }
    }
}
