package com.android.systemui.qs.tiles.impl.internet.ui.mapper;

import android.content.Context;
import android.content.res.Resources;
import android.widget.Switch;
import com.android.settingslib.graph.SignalDrawable;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.common.shared.model.Text;
import com.android.systemui.qs.tiles.base.shared.model.QSTileState;
import com.android.systemui.qs.tiles.impl.internet.domain.model.InternetTileModel;
import com.android.systemui.statusbar.pipeline.shared.ui.model.InternetTileIconModel;
import com.android.wm.shell.R;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class InternetTileMapper$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ InternetTileMapper f$0;
    public /* synthetic */ InternetTileModel f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        CharSequence secondaryTitle;
        String string;
        String string2;
        InternetTileMapper internetTileMapper = this.f$0;
        InternetTileModel internetTileModel = this.f$1;
        QSTileState.Builder builder = (QSTileState.Builder) obj;
        builder.label = internetTileMapper.resources.getString(R.string.quick_settings_internet_label);
        builder.expandedAccessibilityClass = Reflection.getOrCreateKotlinClass(Switch.class);
        if (internetTileModel.getSecondaryLabel() != null) {
            Text secondaryLabel = internetTileModel.getSecondaryLabel();
            Context context = internetTileMapper.context;
            if (secondaryLabel == null) {
                secondaryTitle = null;
            } else if (secondaryLabel instanceof Text.Loaded) {
                secondaryTitle = ((Text.Loaded) secondaryLabel).text;
            } else {
                if (!(secondaryLabel instanceof Text.Resource)) {
                    throw new NoWhenBranchMatchedException();
                }
                secondaryTitle = context.getString(((Text.Resource) secondaryLabel).res);
            }
        } else {
            secondaryTitle = internetTileModel.getSecondaryTitle();
        }
        builder.secondaryLabel = secondaryTitle;
        ContentDescription stateDescription = internetTileModel.getStateDescription();
        Context context2 = internetTileMapper.context;
        if (stateDescription == null) {
            string = null;
        } else if (stateDescription instanceof ContentDescription.Loaded) {
            string = ((ContentDescription.Loaded) stateDescription).description;
        } else {
            if (!(stateDescription instanceof ContentDescription.Resource)) {
                throw new NoWhenBranchMatchedException();
            }
            string = context2.getString(((ContentDescription.Resource) stateDescription).res);
        }
        builder.stateDescription = string;
        ContentDescription contentDescription = internetTileModel.getContentDescription();
        Context context3 = internetTileMapper.context;
        if (contentDescription == null) {
            string2 = null;
        } else if (contentDescription instanceof ContentDescription.Loaded) {
            string2 = ((ContentDescription.Loaded) contentDescription).description;
        } else {
            if (!(contentDescription instanceof ContentDescription.Resource)) {
                throw new NoWhenBranchMatchedException();
            }
            string2 = context3.getString(((ContentDescription.Resource) contentDescription).res);
        }
        builder.contentDescription = string2;
        InternetTileIconModel icon = internetTileModel.getIcon();
        if (icon instanceof InternetTileIconModel.ResourceId) {
            Resources resources = internetTileMapper.resources;
            int i = ((InternetTileIconModel.ResourceId) icon).resId;
            builder.icon = new Icon.Loaded(resources.getDrawable(i, internetTileMapper.theme), (ContentDescription) null, Integer.valueOf(i), 8);
        } else if (icon instanceof InternetTileIconModel.Cellular) {
            SignalDrawable signalDrawable = new SignalDrawable(internetTileMapper.context, internetTileMapper.handler);
            signalDrawable.setLevel(((InternetTileIconModel.Cellular) icon).level);
            builder.icon = new Icon.Loaded(signalDrawable, (ContentDescription) null, (Integer) null, 12);
        } else {
            if (!(icon instanceof InternetTileIconModel.Satellite)) {
                throw new NoWhenBranchMatchedException();
            }
            Resources resources2 = internetTileMapper.resources;
            int i2 = ((InternetTileIconModel.Satellite) icon).resourceIcon.resId;
            builder.icon = new Icon.Loaded(resources2.getDrawable(i2, internetTileMapper.theme), (ContentDescription) null, Integer.valueOf(i2), 8);
        }
        builder.sideViewIcon = QSTileState.SideViewIcon.Chevron.INSTANCE;
        builder.activationState = internetTileModel instanceof InternetTileModel.Active ? QSTileState.ActivationState.ACTIVE : QSTileState.ActivationState.INACTIVE;
        builder.supportedActions = ArraysKt.toSet(new QSTileState.UserAction[]{QSTileState.UserAction.CLICK, QSTileState.UserAction.LONG_CLICK});
        return Unit.INSTANCE;
    }
}
