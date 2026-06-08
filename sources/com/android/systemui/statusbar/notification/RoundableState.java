package com.android.systemui.statusbar.notification;

import android.util.FloatProperty;
import android.view.View;
import com.android.systemui.statusbar.notification.AnimatableProperty;
import com.android.systemui.statusbar.notification.stack.AnimationProperties;
import com.android.wm.shell.R;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RoundableState {
    public static final AnimationProperties DURATION;
    public final AnimatableProperty.AnonymousClass7 bottomAnimatable;
    public float bottomRoundness;
    public float maxRadius;
    public final Roundable roundable;
    public final View targetView;
    public final AnimatableProperty.AnonymousClass7 topAnimatable;
    public float topRoundness;
    public final Map topRoundnessMap = new LinkedHashMap();
    public final Map bottomRoundnessMap = new LinkedHashMap();
    public final float[] radiiBuffer = new float[8];

    static {
        AnimationProperties animationProperties = new AnimationProperties();
        animationProperties.duration = 200L;
        DURATION = animationProperties;
    }

    public RoundableState(View view, final Roundable roundable, float f) {
        this.targetView = view;
        this.roundable = roundable;
        this.maxRadius = f;
        final int i = 0;
        this.topAnimatable = AnimatableProperty.from(new FloatProperty(roundable, i) { // from class: com.android.systemui.statusbar.notification.RoundableState$Companion$topAnimatable$1
            public final /* synthetic */ int $r8$classId;
            public final /* synthetic */ Roundable $roundable;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super("topRoundness");
                this.$r8$classId = i;
                switch (i) {
                    case 1:
                        super("bottomRoundness");
                        break;
                    default:
                        break;
                }
            }

            @Override // android.util.Property
            public final Float get(Object obj) {
                switch (this.$r8$classId) {
                    case 0:
                        return Float.valueOf(this.$roundable.getRoundableState().topRoundness);
                    default:
                        return Float.valueOf(this.$roundable.getRoundableState().bottomRoundness);
                }
            }

            @Override // android.util.FloatProperty
            public final void setValue(Object obj, float f2) {
                switch (this.$r8$classId) {
                    case 0:
                        this.$roundable.getRoundableState().topRoundness = f2;
                        this.$roundable.applyRoundnessAndInvalidate();
                        break;
                    default:
                        this.$roundable.getRoundableState().bottomRoundness = f2;
                        this.$roundable.applyRoundnessAndInvalidate();
                        break;
                }
            }
        }, R.id.top_roundess_animator_tag, R.id.top_roundess_animator_end_tag, R.id.top_roundess_animator_start_tag);
        final int i2 = 1;
        this.bottomAnimatable = AnimatableProperty.from(new FloatProperty(roundable, i2) { // from class: com.android.systemui.statusbar.notification.RoundableState$Companion$topAnimatable$1
            public final /* synthetic */ int $r8$classId;
            public final /* synthetic */ Roundable $roundable;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super("topRoundness");
                this.$r8$classId = i2;
                switch (i2) {
                    case 1:
                        super("bottomRoundness");
                        break;
                    default:
                        break;
                }
            }

            @Override // android.util.Property
            public final Float get(Object obj) {
                switch (this.$r8$classId) {
                    case 0:
                        return Float.valueOf(this.$roundable.getRoundableState().topRoundness);
                    default:
                        return Float.valueOf(this.$roundable.getRoundableState().bottomRoundness);
                }
            }

            @Override // android.util.FloatProperty
            public final void setValue(Object obj, float f2) {
                switch (this.$r8$classId) {
                    case 0:
                        this.$roundable.getRoundableState().topRoundness = f2;
                        this.$roundable.applyRoundnessAndInvalidate();
                        break;
                    default:
                        this.$roundable.getRoundableState().bottomRoundness = f2;
                        this.$roundable.applyRoundnessAndInvalidate();
                        break;
                }
            }
        }, R.id.bottom_roundess_animator_tag, R.id.bottom_roundess_animator_end_tag, R.id.bottom_roundess_animator_start_tag);
    }

    public final String debugString() {
        StringBuilder sb = new StringBuilder("Roundable { ");
        sb.append("top: { value: " + this.topRoundness + ", requests: " + this.topRoundnessMap + "}");
        sb.append(", ");
        sb.append("bottom: { value: " + this.bottomRoundness + ", requests: " + this.bottomRoundnessMap + "}");
        sb.append(", ");
        float f = this.maxRadius;
        StringBuilder sb2 = new StringBuilder("maxRadius: ");
        sb2.append(f);
        sb.append(sb2.toString());
        sb.append("}");
        return sb.toString();
    }
}
