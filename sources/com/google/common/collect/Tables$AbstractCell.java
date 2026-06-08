package com.google.common.collect;

import com.google.common.base.Objects;
import java.util.Arrays;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class Tables$AbstractCell {
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Tables$AbstractCell)) {
            return false;
        }
        Tables$AbstractCell tables$AbstractCell = (Tables$AbstractCell) obj;
        return Objects.equal(getRowKey(), tables$AbstractCell.getRowKey()) && Objects.equal(getColumnKey(), tables$AbstractCell.getColumnKey()) && Objects.equal(getValue(), tables$AbstractCell.getValue());
    }

    public abstract Object getColumnKey();

    public abstract Object getRowKey();

    public abstract Object getValue();

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{getRowKey(), getColumnKey(), getValue()});
    }

    public final String toString() {
        return "(" + getRowKey() + "," + getColumnKey() + ")=" + getValue();
    }
}
