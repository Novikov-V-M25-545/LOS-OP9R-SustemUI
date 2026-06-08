package com.android.systemui.qs.tiles.impl.alarm.ui.mapper;

import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.qs.tiles.base.shared.model.QSTileState;
import com.android.systemui.qs.tiles.impl.alarm.domain.model.AlarmTileModel;
import com.android.systemui.util.time.impl.SystemClockImpl;
import com.android.wm.shell.R;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.chrono.ChronoLocalDateTime;
import java.util.Collections;
import java.util.TimeZone;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class AlarmTileMapper$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ AlarmTileModel f$0;
    public /* synthetic */ AlarmTileMapper f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        AlarmTileModel alarmTileModel = this.f$0;
        AlarmTileMapper alarmTileMapper = this.f$1;
        QSTileState.Builder builder = (QSTileState.Builder) obj;
        if (alarmTileModel instanceof AlarmTileModel.NextAlarmSet) {
            builder.activationState = QSTileState.ActivationState.ACTIVE;
            AlarmTileModel.NextAlarmSet nextAlarmSet = (AlarmTileModel.NextAlarmSet) alarmTileModel;
            LocalDateTime localDateTimeOfInstant = LocalDateTime.ofInstant(Instant.ofEpochMilli(nextAlarmSet.alarmClockInfo.getTriggerTime()), TimeZone.getDefault().toZoneId());
            ((SystemClockImpl) alarmTileMapper.clock).getClass();
            if (localDateTimeOfInstant.compareTo((ChronoLocalDateTime<?>) LocalDateTime.ofInstant(Instant.ofEpochMilli(System.currentTimeMillis()), TimeZone.getDefault().toZoneId()).plusWeeks(1L).withSecond(0).withNano(0)) >= 0) {
                builder.secondaryLabel = AlarmTileMapper.formatterDateOnly.format(localDateTimeOfInstant);
            } else {
                builder.secondaryLabel = nextAlarmSet.is24HourFormat ? AlarmTileMapper.formatter24Hour.format(localDateTimeOfInstant) : AlarmTileMapper.formatter12Hour.format(localDateTimeOfInstant);
            }
        } else {
            if (!(alarmTileModel instanceof AlarmTileModel.NoAlarmSet)) {
                throw new NoWhenBranchMatchedException();
            }
            builder.activationState = QSTileState.ActivationState.INACTIVE;
            builder.secondaryLabel = alarmTileMapper.resources.getString(R.string.qs_alarm_tile_no_alarm);
        }
        builder.icon = new Icon.Loaded(alarmTileMapper.resources.getDrawable(R.drawable.ic_alarm, alarmTileMapper.theme), (ContentDescription) null, Integer.valueOf(R.drawable.ic_alarm), 8);
        builder.sideViewIcon = QSTileState.SideViewIcon.Chevron.INSTANCE;
        builder.contentDescription = builder.label;
        builder.supportedActions = Collections.singleton(QSTileState.UserAction.CLICK);
        return Unit.INSTANCE;
    }
}
