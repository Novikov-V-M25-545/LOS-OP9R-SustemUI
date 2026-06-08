package androidx.room;

import androidx.sqlite.SQLiteStatement;
import kotlin.collections.builders.SetBuilder;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TriggerBasedInvalidationTracker$$ExternalSyntheticLambda1 implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        SQLiteStatement sQLiteStatement = (SQLiteStatement) obj;
        SetBuilder setBuilder = new SetBuilder();
        while (sQLiteStatement.step()) {
            setBuilder.add(Integer.valueOf((int) sQLiteStatement.getLong(0)));
        }
        return setBuilder.build();
    }
}
