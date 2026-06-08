package androidx.room.util;

import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.builders.MapBuilder;
import kotlin.collections.builders.SetBuilder;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__IndentKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TableInfo {
    public final Map columns;
    public final Set foreignKeys;
    public final Set indices;
    public final String name;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Column {
        public final int affinity;
        public final int createdFrom;
        public final String defaultValue;
        public final String name;
        public final boolean notNull;
        public final int primaryKeyPosition;
        public final String type;

        public Column(String str, String str2, boolean z, int i, String str3, int i2) {
            this.name = str;
            this.type = str2;
            this.notNull = z;
            this.primaryKeyPosition = i;
            this.defaultValue = str3;
            this.createdFrom = i2;
            int i3 = 5;
            if (str2 != null) {
                String upperCase = str2.toUpperCase(Locale.ROOT);
                if (StringsKt.contains(upperCase, "INT", false)) {
                    i3 = 3;
                } else if (StringsKt.contains(upperCase, "CHAR", false) || StringsKt.contains(upperCase, "CLOB", false) || StringsKt.contains(upperCase, "TEXT", false)) {
                    i3 = 2;
                } else if (!StringsKt.contains(upperCase, "BLOB", false)) {
                    i3 = (StringsKt.contains(upperCase, "REAL", false) || StringsKt.contains(upperCase, "FLOA", false) || StringsKt.contains(upperCase, "DOUB", false)) ? 4 : 1;
                }
            }
            this.affinity = i3;
        }

        public final boolean equals(Object obj) {
            if (this != obj) {
                if (obj instanceof Column) {
                    boolean z = this.primaryKeyPosition > 0;
                    Column column = (Column) obj;
                    int i = column.createdFrom;
                    if (z == (column.primaryKeyPosition > 0) && Intrinsics.areEqual(this.name, column.name) && this.notNull == column.notNull) {
                        String str = column.defaultValue;
                        int i2 = this.createdFrom;
                        String str2 = this.defaultValue;
                        if ((i2 != 1 || i != 2 || str2 == null || TableInfoKt.defaultValueEqualsCommon(str2, str)) && ((i2 != 2 || i != 1 || str == null || TableInfoKt.defaultValueEqualsCommon(str, str2)) && ((i2 == 0 || i2 != i || (str2 == null ? str == null : TableInfoKt.defaultValueEqualsCommon(str2, str))) && this.affinity == column.affinity))) {
                        }
                    }
                }
                return false;
            }
            return true;
        }

        public final int hashCode() {
            return (((((this.name.hashCode() * 31) + this.affinity) * 31) + (this.notNull ? 1231 : 1237)) * 31) + this.primaryKeyPosition;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("\n            |Column {\n            |   name = '");
            sb.append(this.name);
            sb.append("',\n            |   type = '");
            sb.append(this.type);
            sb.append("',\n            |   affinity = '");
            sb.append(this.affinity);
            sb.append("',\n            |   notNull = '");
            sb.append(this.notNull);
            sb.append("',\n            |   primaryKeyPosition = '");
            sb.append(this.primaryKeyPosition);
            sb.append("',\n            |   defaultValue = '");
            String str = this.defaultValue;
            if (str == null) {
                str = "undefined";
            }
            sb.append(str);
            sb.append("'\n            |}\n        ");
            return StringsKt__IndentKt.prependIndent(StringsKt__IndentKt.trimMargin$default(sb.toString()), "    ");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ForeignKey {
        public List columnNames;
        public String onDelete;
        public String onUpdate;
        public List referenceColumnNames;
        public String referenceTable;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ForeignKey)) {
                return false;
            }
            ForeignKey foreignKey = (ForeignKey) obj;
            if (Intrinsics.areEqual(this.referenceTable, foreignKey.referenceTable) && Intrinsics.areEqual(this.onDelete, foreignKey.onDelete) && Intrinsics.areEqual(this.onUpdate, foreignKey.onUpdate) && Intrinsics.areEqual(this.columnNames, foreignKey.columnNames)) {
                return Intrinsics.areEqual(this.referenceColumnNames, foreignKey.referenceColumnNames);
            }
            return false;
        }

        public final int hashCode() {
            return this.referenceColumnNames.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.columnNames, PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.referenceTable.hashCode() * 31, this.onDelete, 31), this.onUpdate, 31), 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("\n            |ForeignKey {\n            |   referenceTable = '");
            sb.append(this.referenceTable);
            sb.append("',\n            |   onDelete = '");
            sb.append(this.onDelete);
            sb.append("',\n            |   onUpdate = '");
            sb.append(this.onUpdate);
            sb.append("',\n            |   columnNames = {");
            StringsKt__IndentKt.prependIndent(CollectionsKt.joinToString$default(CollectionsKt.sorted(this.columnNames), ",", null, null, null, 62), "    ");
            StringsKt__IndentKt.prependIndent("},", "    ");
            Unit unit = Unit.INSTANCE;
            sb.append(unit);
            sb.append("\n            |   referenceColumnNames = {");
            StringsKt__IndentKt.prependIndent(CollectionsKt.joinToString$default(CollectionsKt.sorted(this.referenceColumnNames), ",", null, null, null, 62), "    ");
            StringsKt__IndentKt.prependIndent(" }", "    ");
            sb.append(unit);
            sb.append("\n            |}\n        ");
            return StringsKt__IndentKt.prependIndent(StringsKt__IndentKt.trimMargin$default(sb.toString()), "    ");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Index {
        public final List columns;
        public final String name;
        public final List orders;
        public final boolean unique;

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v0, types: [java.util.Collection, java.util.List] */
        /* JADX WARN: Type inference failed for: r4v1, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r4v2, types: [java.util.ArrayList] */
        public Index(String str, boolean z, List list, List list2) {
            this.name = str;
            this.unique = z;
            this.columns = list;
            this.orders = list2;
            if (list2.isEmpty()) {
                int size = list.size();
                list2 = new ArrayList(size);
                for (int i = 0; i < size; i++) {
                    list2.add("ASC");
                }
            }
            this.orders = list2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Index)) {
                return false;
            }
            Index index = (Index) obj;
            String str = index.name;
            if (this.unique != index.unique || !Intrinsics.areEqual(this.columns, index.columns) || !Intrinsics.areEqual(this.orders, index.orders)) {
                return false;
            }
            String str2 = this.name;
            return str2.startsWith("index_") ? str.startsWith("index_") : str2.equals(str);
        }

        public final int hashCode() {
            String str = this.name;
            return this.orders.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.columns, (((str.startsWith("index_") ? "index_".hashCode() : str.hashCode()) * 31) + (this.unique ? 1 : 0)) * 31, 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("\n            |Index {\n            |   name = '");
            sb.append(this.name);
            sb.append("',\n            |   unique = '");
            sb.append(this.unique);
            sb.append("',\n            |   columns = {");
            StringsKt__IndentKt.prependIndent(CollectionsKt.joinToString$default(this.columns, ",", null, null, null, 62), "    ");
            StringsKt__IndentKt.prependIndent("},", "    ");
            Unit unit = Unit.INSTANCE;
            sb.append(unit);
            sb.append("\n            |   orders = {");
            StringsKt__IndentKt.prependIndent(CollectionsKt.joinToString$default(this.orders, ",", null, null, null, 62), "    ");
            StringsKt__IndentKt.prependIndent(" }", "    ");
            sb.append(unit);
            sb.append("\n            |}\n        ");
            return StringsKt__IndentKt.prependIndent(StringsKt__IndentKt.trimMargin$default(sb.toString()), "    ");
        }
    }

    public TableInfo(String str, Map map, Set set, Set set2) {
        this.name = str;
        this.columns = map;
        this.foreignKeys = set;
        this.indices = set2;
    }

    /* JADX WARN: Finally extract failed */
    public static final TableInfo read(SQLiteConnection sQLiteConnection, String str) throws Exception {
        long j;
        Map mapBuild;
        SetBuilder setBuilderBuild;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("PRAGMA table_info(`" + str + "`)");
        try {
            long j2 = 0;
            if (sQLiteStatementPrepare.step()) {
                int iColumnIndexOf = SQLiteStatementUtil.columnIndexOf(sQLiteStatementPrepare, "name");
                int iColumnIndexOf2 = SQLiteStatementUtil.columnIndexOf(sQLiteStatementPrepare, "type");
                int iColumnIndexOf3 = SQLiteStatementUtil.columnIndexOf(sQLiteStatementPrepare, "notnull");
                int iColumnIndexOf4 = SQLiteStatementUtil.columnIndexOf(sQLiteStatementPrepare, "pk");
                int iColumnIndexOf5 = SQLiteStatementUtil.columnIndexOf(sQLiteStatementPrepare, "dflt_value");
                MapBuilder mapBuilder = new MapBuilder();
                while (true) {
                    String text = sQLiteStatementPrepare.getText(iColumnIndexOf);
                    j = j2;
                    mapBuilder.put(text, new Column(text, sQLiteStatementPrepare.getText(iColumnIndexOf2), sQLiteStatementPrepare.getLong(iColumnIndexOf3) != j2, (int) sQLiteStatementPrepare.getLong(iColumnIndexOf4), sQLiteStatementPrepare.isNull(iColumnIndexOf5) ? null : sQLiteStatementPrepare.getText(iColumnIndexOf5), 2));
                    if (!sQLiteStatementPrepare.step()) {
                        break;
                    }
                    j2 = j;
                }
                mapBuild = mapBuilder.build();
                sQLiteStatementPrepare.close();
            } else {
                mapBuild = MapsKt.emptyMap();
                sQLiteStatementPrepare.close();
                j = 0;
            }
            sQLiteStatementPrepare = sQLiteConnection.prepare("PRAGMA foreign_key_list(`" + str + "`)");
            try {
                int iColumnIndexOf6 = SQLiteStatementUtil.columnIndexOf(sQLiteStatementPrepare, "id");
                int iColumnIndexOf7 = SQLiteStatementUtil.columnIndexOf(sQLiteStatementPrepare, "seq");
                int iColumnIndexOf8 = SQLiteStatementUtil.columnIndexOf(sQLiteStatementPrepare, "table");
                int iColumnIndexOf9 = SQLiteStatementUtil.columnIndexOf(sQLiteStatementPrepare, "on_delete");
                int iColumnIndexOf10 = SQLiteStatementUtil.columnIndexOf(sQLiteStatementPrepare, "on_update");
                List foreignKeyFieldMappings = SchemaInfoUtilKt.readForeignKeyFieldMappings(sQLiteStatementPrepare);
                sQLiteStatementPrepare.reset();
                SetBuilder setBuilder = new SetBuilder();
                while (sQLiteStatementPrepare.step()) {
                    if (sQLiteStatementPrepare.getLong(iColumnIndexOf7) == j) {
                        int i = (int) sQLiteStatementPrepare.getLong(iColumnIndexOf6);
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        int i2 = iColumnIndexOf6;
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj : foreignKeyFieldMappings) {
                            int i3 = iColumnIndexOf7;
                            List list = foreignKeyFieldMappings;
                            if (((ForeignKeyWithSequence) obj).id == i) {
                                arrayList3.add(obj);
                            }
                            iColumnIndexOf7 = i3;
                            foreignKeyFieldMappings = list;
                        }
                        int i4 = iColumnIndexOf7;
                        List list2 = foreignKeyFieldMappings;
                        int size = arrayList3.size();
                        int i5 = 0;
                        while (i5 < size) {
                            Object obj2 = arrayList3.get(i5);
                            i5++;
                            ForeignKeyWithSequence foreignKeyWithSequence = (ForeignKeyWithSequence) obj2;
                            arrayList.add(foreignKeyWithSequence.from);
                            arrayList2.add(foreignKeyWithSequence.to);
                            arrayList3 = arrayList3;
                        }
                        String text2 = sQLiteStatementPrepare.getText(iColumnIndexOf8);
                        String text3 = sQLiteStatementPrepare.getText(iColumnIndexOf9);
                        String text4 = sQLiteStatementPrepare.getText(iColumnIndexOf10);
                        ForeignKey foreignKey = new ForeignKey();
                        foreignKey.referenceTable = text2;
                        foreignKey.onDelete = text3;
                        foreignKey.onUpdate = text4;
                        foreignKey.columnNames = arrayList;
                        foreignKey.referenceColumnNames = arrayList2;
                        VarHandle.storeStoreFence();
                        setBuilder.add(foreignKey);
                        iColumnIndexOf6 = i2;
                        iColumnIndexOf7 = i4;
                        foreignKeyFieldMappings = list2;
                    }
                }
                SetBuilder setBuilderBuild2 = setBuilder.build();
                sQLiteStatementPrepare.close();
                sQLiteStatementPrepare = sQLiteConnection.prepare("PRAGMA index_list(`" + str + "`)");
                try {
                    int iColumnIndexOf11 = SQLiteStatementUtil.columnIndexOf(sQLiteStatementPrepare, "name");
                    int iColumnIndexOf12 = SQLiteStatementUtil.columnIndexOf(sQLiteStatementPrepare, "origin");
                    int iColumnIndexOf13 = SQLiteStatementUtil.columnIndexOf(sQLiteStatementPrepare, "unique");
                    if (iColumnIndexOf11 != -1 && iColumnIndexOf12 != -1 && iColumnIndexOf13 != -1) {
                        SetBuilder setBuilder2 = new SetBuilder();
                        while (sQLiteStatementPrepare.step()) {
                            if ("c".equals(sQLiteStatementPrepare.getText(iColumnIndexOf12))) {
                                Index index = SchemaInfoUtilKt.readIndex(sQLiteConnection, sQLiteStatementPrepare.getText(iColumnIndexOf11), sQLiteStatementPrepare.getLong(iColumnIndexOf13) == 1);
                                if (index == null) {
                                    sQLiteStatementPrepare.close();
                                } else {
                                    setBuilder2.add(index);
                                }
                            }
                        }
                        setBuilderBuild = setBuilder2.build();
                        sQLiteStatementPrepare.close();
                        return new TableInfo(str, mapBuild, setBuilderBuild2, setBuilderBuild);
                    }
                    sQLiteStatementPrepare.close();
                    setBuilderBuild = null;
                    return new TableInfo(str, mapBuild, setBuilderBuild2, setBuilderBuild);
                } finally {
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } finally {
                }
            }
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    public final boolean equals(Object obj) {
        Set set;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TableInfo)) {
            return false;
        }
        TableInfo tableInfo = (TableInfo) obj;
        if (!Intrinsics.areEqual(this.name, tableInfo.name) || !Intrinsics.areEqual(this.columns, tableInfo.columns) || !Intrinsics.areEqual(this.foreignKeys, tableInfo.foreignKeys)) {
            return false;
        }
        Set set2 = this.indices;
        if (set2 == null || (set = tableInfo.indices) == null) {
            return true;
        }
        return Intrinsics.areEqual(set2, set);
    }

    public final int hashCode() {
        return this.foreignKeys.hashCode() + ((this.columns.hashCode() + (this.name.hashCode() * 31)) * 31);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String toString() {
        /*
            r4 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "\n            |TableInfo {\n            |    name = '"
            r0.<init>(r1)
            java.lang.String r1 = r4.name
            r0.append(r1)
            java.lang.String r1 = "',\n            |    columns = {"
            r0.append(r1)
            java.util.Map r1 = r4.columns
            java.util.Collection r1 = r1.values()
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            androidx.room.util.TableInfoKt$toStringCommon$$inlined$sortedBy$1 r2 = new androidx.room.util.TableInfoKt$toStringCommon$$inlined$sortedBy$1
            r3 = 0
            r2.<init>()
            java.util.List r1 = kotlin.collections.CollectionsKt.sortedWith(r1, r2)
            java.lang.String r1 = androidx.room.util.TableInfoKt.formatString(r1)
            r0.append(r1)
            java.lang.String r1 = "\n            |    foreignKeys = {"
            r0.append(r1)
            java.util.Set r1 = r4.foreignKeys
            java.util.Collection r1 = (java.util.Collection) r1
            java.lang.String r1 = androidx.room.util.TableInfoKt.formatString(r1)
            r0.append(r1)
            java.lang.String r1 = "\n            |    indices = {"
            r0.append(r1)
            java.util.Set r4 = r4.indices
            if (r4 == 0) goto L51
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            androidx.room.util.TableInfoKt$toStringCommon$$inlined$sortedBy$1 r1 = new androidx.room.util.TableInfoKt$toStringCommon$$inlined$sortedBy$1
            r2 = 1
            r1.<init>()
            java.util.List r4 = kotlin.collections.CollectionsKt.sortedWith(r4, r1)
            if (r4 != 0) goto L53
        L51:
            kotlin.collections.EmptyList r4 = kotlin.collections.EmptyList.INSTANCE
        L53:
            java.lang.String r4 = androidx.room.util.TableInfoKt.formatString(r4)
            r0.append(r4)
            java.lang.String r4 = "\n            |}\n        "
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            java.lang.String r4 = kotlin.text.StringsKt__IndentKt.trimMargin$default(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.util.TableInfo.toString():java.lang.String");
    }
}
