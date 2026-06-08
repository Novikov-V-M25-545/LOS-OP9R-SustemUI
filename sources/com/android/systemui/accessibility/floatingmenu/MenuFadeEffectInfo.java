package com.android.systemui.accessibility.floatingmenu;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class MenuFadeEffectInfo {
    public boolean isFadeEffectEnabled;
    public float opacity;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MenuFadeEffectInfo)) {
            return false;
        }
        MenuFadeEffectInfo menuFadeEffectInfo = (MenuFadeEffectInfo) obj;
        return this.isFadeEffectEnabled == menuFadeEffectInfo.isFadeEffectEnabled && Float.compare(this.opacity, menuFadeEffectInfo.opacity) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.opacity) + (Boolean.hashCode(this.isFadeEffectEnabled) * 31);
    }

    public final String toString() {
        return "MenuFadeEffectInfo(isFadeEffectEnabled=" + this.isFadeEffectEnabled + ", opacity=" + this.opacity + ")";
    }
}
