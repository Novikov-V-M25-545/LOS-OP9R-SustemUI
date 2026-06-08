package com.android.systemui.statusbar.notification;

import android.util.FloatProperty;
import android.util.Property;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PhysicsProperty {
    public final PhysicsProperty$offsetProperty$1 offsetProperty;
    public final Property property;
    public final int tag;

    /* JADX WARN: Type inference failed for: r2v1, types: [com.android.systemui.statusbar.notification.PhysicsProperty$offsetProperty$1] */
    public PhysicsProperty(int i, Property property) {
        this.tag = i;
        this.property = property;
        final String name = property.getName();
        this.offsetProperty = new FloatProperty(name) { // from class: com.android.systemui.statusbar.notification.PhysicsProperty$offsetProperty$1
            @Override // android.util.Property
            public final Float get(Object obj) {
                return (Float) this.this$0.property.get((View) obj);
            }

            @Override // android.util.FloatProperty
            public final void setValue(Object obj, float f) {
                View view = (View) obj;
                PropertyData propertyData = (PropertyData) view.getTag(this.this$0.tag);
                if (propertyData == null) {
                    return;
                }
                propertyData.offset = f;
                this.this$0.property.set(view, Float.valueOf(propertyData.finalValue + f));
            }
        };
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PhysicsProperty)) {
            return false;
        }
        PhysicsProperty physicsProperty = (PhysicsProperty) obj;
        return this.tag == physicsProperty.tag && Intrinsics.areEqual(this.property, physicsProperty.property);
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + ((this.property.hashCode() + (Integer.hashCode(this.tag) * 31)) * 31);
    }

    public final void setFinalValue(View view, float f) {
        PropertyData propertyDataObtainPropertyData = PhysicsPropertyAnimatorKt.obtainPropertyData(view, this);
        propertyDataObtainPropertyData.finalValue = f;
        if (Intrinsics.areEqual(f + propertyDataObtainPropertyData.offset, (Float) this.property.get(view))) {
            return;
        }
        this.property.set(view, Float.valueOf(propertyDataObtainPropertyData.finalValue + propertyDataObtainPropertyData.offset));
    }

    public final String toString() {
        return "PhysicsProperty(tag=" + this.tag + ", property=" + this.property + ", avoidDoubleOvershoot=true)";
    }
}
