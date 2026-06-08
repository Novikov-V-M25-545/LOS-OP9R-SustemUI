package com.android.wm.shell.desktopmode.education.data;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MapEntryLite;
import com.google.protobuf.MapFieldLite;
import com.google.protobuf.Parser;
import com.google.protobuf.WireFormat$FieldType;
import java.io.InputStream;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class WindowingEducationProto extends GeneratedMessageLite {
    public static final int APP_HANDLE_EDUCATION_FIELD_NUMBER = 3;
    public static final int APP_HANDLE_HINT_USED_TIMESTAMP_MILLIS_FIELD_NUMBER = 6;
    public static final int APP_HANDLE_HINT_VIEWED_TIMESTAMP_MILLIS_FIELD_NUMBER = 5;
    public static final int APP_TO_WEB_EDUCATION_FIELD_NUMBER = 4;
    private static final WindowingEducationProto DEFAULT_INSTANCE;
    public static final int EDUCATION_VIEWED_TIMESTAMP_MILLIS_FIELD_NUMBER = 1;
    public static final int ENTER_DESKTOP_MODE_HINT_VIEWED_TIMESTAMP_MILLIS_FIELD_NUMBER = 7;
    public static final int EXIT_DESKTOP_MODE_HINT_VIEWED_TIMESTAMP_MILLIS_FIELD_NUMBER = 8;
    public static final int FEATURE_USED_TIMESTAMP_MILLIS_FIELD_NUMBER = 2;
    private static volatile Parser PARSER;
    private long appHandleHintUsedTimestampMillis_;
    private long appHandleHintViewedTimestampMillis_;
    private int bitField0_;
    private int educationDataCase_ = 0;
    private Object educationData_;
    private long educationViewedTimestampMillis_;
    private long enterDesktopModeHintViewedTimestampMillis_;
    private long exitDesktopModeHintViewedTimestampMillis_;
    private long featureUsedTimestampMillis_;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AppHandleEducation extends GeneratedMessageLite {
        public static final int APP_USAGE_STATS_FIELD_NUMBER = 1;
        public static final int APP_USAGE_STATS_LAST_UPDATE_TIMESTAMP_MILLIS_FIELD_NUMBER = 2;
        private static final AppHandleEducation DEFAULT_INSTANCE;
        private static volatile Parser PARSER;
        private long appUsageStatsLastUpdateTimestampMillis_;
        private MapFieldLite appUsageStats_ = MapFieldLite.EMPTY_MAP_FIELD;
        private int bitField0_;

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public abstract class AppUsageStatsDefaultEntryHolder {
            public static final MapEntryLite defaultEntry = MapEntryLite.newDefaultInstance(WireFormat$FieldType.STRING, "", WireFormat$FieldType.INT32, 0);
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class Builder extends GeneratedMessageLite.Builder {
        }

        static {
            AppHandleEducation appHandleEducation = new AppHandleEducation();
            DEFAULT_INSTANCE = appHandleEducation;
            GeneratedMessageLite.registerDefaultInstance(AppHandleEducation.class, appHandleEducation);
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke) {
            Parser defaultInstanceBasedParser;
            switch (methodToInvoke.ordinal()) {
                case 0:
                    return (byte) 1;
                case 1:
                    return null;
                case 2:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0001\u0000\u0000\u00012\u0002ဂ\u0000", new Object[]{"bitField0_", "appUsageStats_", AppUsageStatsDefaultEntryHolder.defaultEntry, "appUsageStatsLastUpdateTimestampMillis_"});
                case 3:
                    return new AppHandleEducation();
                case 4:
                    return new Builder(DEFAULT_INSTANCE);
                case 5:
                    return DEFAULT_INSTANCE;
                case 6:
                    Parser parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (AppHandleEducation.class) {
                        try {
                            defaultInstanceBasedParser = PARSER;
                            if (defaultInstanceBasedParser == null) {
                                defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser();
                                PARSER = defaultInstanceBasedParser;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                    return defaultInstanceBasedParser;
                default:
                    throw new UnsupportedOperationException();
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AppToWebEducation extends GeneratedMessageLite {
        private static final AppToWebEducation DEFAULT_INSTANCE;
        public static final int EDUCATION_SHOWN_COUNT_FIELD_NUMBER = 1;
        private static volatile Parser PARSER;
        private int bitField0_;
        private long educationShownCount_;

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class Builder extends GeneratedMessageLite.Builder {
        }

        /* JADX INFO: renamed from: -$$Nest$msetEducationShownCount, reason: not valid java name */
        public static void m2636$$Nest$msetEducationShownCount(AppToWebEducation appToWebEducation, long j) {
            appToWebEducation.bitField0_ |= 1;
            appToWebEducation.educationShownCount_ = j;
        }

        static {
            AppToWebEducation appToWebEducation = new AppToWebEducation();
            DEFAULT_INSTANCE = appToWebEducation;
            GeneratedMessageLite.registerDefaultInstance(AppToWebEducation.class, appToWebEducation);
        }

        public static AppToWebEducation getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke) {
            Parser defaultInstanceBasedParser;
            switch (methodToInvoke.ordinal()) {
                case 0:
                    return (byte) 1;
                case 1:
                    return null;
                case 2:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဂ\u0000", new Object[]{"bitField0_", "educationShownCount_"});
                case 3:
                    return new AppToWebEducation();
                case 4:
                    return new Builder(DEFAULT_INSTANCE);
                case 5:
                    return DEFAULT_INSTANCE;
                case 6:
                    Parser parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (AppToWebEducation.class) {
                        try {
                            defaultInstanceBasedParser = PARSER;
                            if (defaultInstanceBasedParser == null) {
                                defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser();
                                PARSER = defaultInstanceBasedParser;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                    return defaultInstanceBasedParser;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        public final long getEducationShownCount() {
            return this.educationShownCount_;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Builder extends GeneratedMessageLite.Builder {
    }

    /* JADX INFO: renamed from: -$$Nest$mclearFeatureUsedTimestampMillis, reason: not valid java name */
    public static void m2633$$Nest$mclearFeatureUsedTimestampMillis(WindowingEducationProto windowingEducationProto) {
        windowingEducationProto.bitField0_ &= -3;
        windowingEducationProto.featureUsedTimestampMillis_ = 0L;
    }

    /* JADX INFO: renamed from: -$$Nest$msetAppToWebEducation, reason: not valid java name */
    public static void m2634$$Nest$msetAppToWebEducation(WindowingEducationProto windowingEducationProto, AppToWebEducation appToWebEducation) {
        windowingEducationProto.getClass();
        windowingEducationProto.educationData_ = appToWebEducation;
        windowingEducationProto.educationDataCase_ = 4;
    }

    /* JADX INFO: renamed from: -$$Nest$msetFeatureUsedTimestampMillis, reason: not valid java name */
    public static void m2635$$Nest$msetFeatureUsedTimestampMillis(WindowingEducationProto windowingEducationProto, long j) {
        windowingEducationProto.bitField0_ |= 2;
        windowingEducationProto.featureUsedTimestampMillis_ = j;
    }

    static {
        WindowingEducationProto windowingEducationProto = new WindowingEducationProto();
        DEFAULT_INSTANCE = windowingEducationProto;
        GeneratedMessageLite.registerDefaultInstance(WindowingEducationProto.class, windowingEducationProto);
    }

    public static WindowingEducationProto getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static WindowingEducationProto parseFrom(InputStream inputStream) {
        return (WindowingEducationProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke) {
        Parser defaultInstanceBasedParser;
        switch (methodToInvoke.ordinal()) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0001\b\u0001\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001\u0003<\u0000\u0004<\u0000\u0005ဂ\u0002\u0006ဂ\u0003\u0007ဂ\u0004\bဂ\u0005", new Object[]{"educationData_", "educationDataCase_", "bitField0_", "educationViewedTimestampMillis_", "featureUsedTimestampMillis_", AppHandleEducation.class, AppToWebEducation.class, "appHandleHintViewedTimestampMillis_", "appHandleHintUsedTimestampMillis_", "enterDesktopModeHintViewedTimestampMillis_", "exitDesktopModeHintViewedTimestampMillis_"});
            case 3:
                return new WindowingEducationProto();
            case 4:
                return new Builder(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                Parser parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (WindowingEducationProto.class) {
                    try {
                        defaultInstanceBasedParser = PARSER;
                        if (defaultInstanceBasedParser == null) {
                            defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser();
                            PARSER = defaultInstanceBasedParser;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return defaultInstanceBasedParser;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public final AppToWebEducation getAppToWebEducation() {
        return this.educationDataCase_ == 4 ? (AppToWebEducation) this.educationData_ : AppToWebEducation.getDefaultInstance();
    }

    public final boolean hasFeatureUsedTimestampMillis() {
        return (this.bitField0_ & 2) != 0;
    }
}
