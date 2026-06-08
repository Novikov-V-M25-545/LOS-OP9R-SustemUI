package com.android.systemui.customization.clocks.view;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DigitalAlignment {
    public final HorizontalAlignment horizontalAlignment;

    public DigitalAlignment(HorizontalAlignment horizontalAlignment) {
        VerticalAlignment verticalAlignment = VerticalAlignment.BASELINE;
        this.horizontalAlignment = horizontalAlignment;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DigitalAlignment) || this.horizontalAlignment != ((DigitalAlignment) obj).horizontalAlignment) {
            return false;
        }
        VerticalAlignment verticalAlignment = VerticalAlignment.BASELINE;
        return true;
    }

    public final int hashCode() {
        return VerticalAlignment.CENTER.hashCode() + (this.horizontalAlignment.hashCode() * 31);
    }

    public final String toString() {
        return "DigitalAlignment(horizontalAlignment=" + this.horizontalAlignment + ", verticalAlignment=" + VerticalAlignment.CENTER + ")";
    }
}
