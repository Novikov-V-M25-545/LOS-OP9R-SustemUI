package com.android.systemui.qs.tiles.impl.qr.ui.mapper;

import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.qs.tiles.base.shared.model.QSTileState;
import com.android.systemui.qs.tiles.impl.qr.domain.model.QRCodeScannerTileModel;
import com.android.wm.shell.R;
import java.util.Collections;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class QRCodeScannerTileMapper$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ QRCodeScannerTileMapper f$0;
    public /* synthetic */ QRCodeScannerTileModel f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        QRCodeScannerTileMapper qRCodeScannerTileMapper = this.f$0;
        QRCodeScannerTileModel qRCodeScannerTileModel = this.f$1;
        QSTileState.Builder builder = (QSTileState.Builder) obj;
        String string = qRCodeScannerTileMapper.resources.getString(R.string.qr_code_scanner_title);
        builder.label = string;
        builder.contentDescription = string;
        builder.icon = new Icon.Loaded(qRCodeScannerTileMapper.resources.getDrawable(R.drawable.ic_qr_code_scanner, qRCodeScannerTileMapper.theme), (ContentDescription) null, Integer.valueOf(R.drawable.ic_qr_code_scanner), 8);
        builder.sideViewIcon = QSTileState.SideViewIcon.Chevron.INSTANCE;
        builder.supportedActions = Collections.singleton(QSTileState.UserAction.CLICK);
        if (qRCodeScannerTileModel instanceof QRCodeScannerTileModel.Available) {
            builder.activationState = QSTileState.ActivationState.INACTIVE;
            builder.secondaryLabel = null;
        } else {
            if (!(qRCodeScannerTileModel instanceof QRCodeScannerTileModel.TemporarilyUnavailable)) {
                throw new NoWhenBranchMatchedException();
            }
            builder.activationState = QSTileState.ActivationState.UNAVAILABLE;
            builder.secondaryLabel = qRCodeScannerTileMapper.resources.getString(R.string.qr_code_scanner_updating_secondary_label);
        }
        return Unit.INSTANCE;
    }
}
