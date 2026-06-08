package com.android.settingslib.datetime;

import com.android.i18n.timezone.CountryTimeZones;
import com.android.i18n.timezone.TimeZoneFinder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ZoneGetter$ZoneGetterData {
    public List lookupTimeZoneIdsByCountry(String str) {
        CountryTimeZones countryTimeZonesLookupCountryTimeZones = TimeZoneFinder.getInstance().lookupCountryTimeZones(str);
        if (countryTimeZonesLookupCountryTimeZones == null) {
            return null;
        }
        List timeZoneMappings = countryTimeZonesLookupCountryTimeZones.getTimeZoneMappings();
        ArrayList arrayList = new ArrayList(timeZoneMappings.size());
        Iterator it = timeZoneMappings.iterator();
        while (it.hasNext()) {
            arrayList.add(((CountryTimeZones.TimeZoneMapping) it.next()).getTimeZoneId());
        }
        return Collections.unmodifiableList(arrayList);
    }
}
