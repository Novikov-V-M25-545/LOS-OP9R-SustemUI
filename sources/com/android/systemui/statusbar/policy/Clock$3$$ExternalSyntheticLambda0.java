package com.android.systemui.statusbar.policy;

import com.android.systemui.statusbar.policy.Clock;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class Clock$3$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Clock.AnonymousClass3 f$0;
    public /* synthetic */ Object f$1;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                Clock.AnonymousClass3 anonymousClass3 = this.f$0;
                String str = (String) this.f$1;
                anonymousClass3.this$0.mCalendar = Calendar.getInstance(TimeZone.getTimeZone(str));
                Clock clock = anonymousClass3.this$0;
                SimpleDateFormat simpleDateFormat = clock.mClockFormat;
                if (simpleDateFormat != null) {
                    simpleDateFormat.setTimeZone(clock.mCalendar.getTimeZone());
                }
                Clock clock2 = anonymousClass3.this$0;
                SimpleDateFormat simpleDateFormat2 = clock2.mContentDescriptionFormat;
                if (simpleDateFormat2 != null) {
                    simpleDateFormat2.setTimeZone(clock2.mCalendar.getTimeZone());
                }
                break;
            default:
                Clock.AnonymousClass3 anonymousClass32 = this.f$0;
                Locale locale = (Locale) this.f$1;
                if (!locale.equals(anonymousClass32.this$0.mLocale)) {
                    Clock clock3 = anonymousClass32.this$0;
                    clock3.mLocale = locale;
                    clock3.mContentDescriptionFormatString = "";
                    clock3.mDateTimePatternGenerator = null;
                }
                break;
        }
    }
}
