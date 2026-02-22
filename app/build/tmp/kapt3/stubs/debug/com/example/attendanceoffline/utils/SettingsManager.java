package com.example.attendanceoffline.utils;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 02\u00020\u0001:\u00010B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\f2\u0006\u0010,\u001a\u00020\fJ\u000e\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\fR$\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068F@FX\u0086\u000e\u00a2\u0006\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR$\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\f8F@FX\u0086\u000e\u00a2\u0006\f\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00128F@FX\u0086\u000e\u00a2\u0006\f\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00128F@FX\u0086\u000e\u00a2\u0006\f\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0017R$\u0010\u001b\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\f8F@FX\u0086\u000e\u00a2\u0006\f\u001a\u0004\b\u001c\u0010\u000f\"\u0004\b\u001d\u0010\u0011R$\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020\u001e8F@FX\u0086\u000e\u00a2\u0006\f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u000e\u0010$\u001a\u00020%X\u0082\u0004\u00a2\u0006\u0002\n\u0000R$\u0010&\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020\u001e8F@FX\u0086\u000e\u00a2\u0006\f\u001a\u0004\b\'\u0010!\"\u0004\b(\u0010#\u00a8\u00061"}, d2 = {"Lcom/example/attendanceoffline/utils/SettingsManager;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "value", "", "gracePeriodMinutes", "getGracePeriodMinutes", "()I", "setGracePeriodMinutes", "(I)V", "", "officeEndTime", "getOfficeEndTime", "()Ljava/lang/String;", "setOfficeEndTime", "(Ljava/lang/String;)V", "", "officeLat", "getOfficeLat", "()D", "setOfficeLat", "(D)V", "officeLon", "getOfficeLon", "setOfficeLon", "officeStartTime", "getOfficeStartTime", "setOfficeStartTime", "", "otRatePerHour", "getOtRatePerHour", "()F", "setOtRatePerHour", "(F)V", "prefs", "Landroid/content/SharedPreferences;", "taRatePerKm", "getTaRatePerKm", "setTaRatePerKm", "checkLogin", "", "user", "pass", "setAdminPassword", "", "newPass", "Companion", "app_debug"})
public final class SettingsManager {
    @org.jetbrains.annotations.NotNull()
    private final android.content.SharedPreferences prefs = null;
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String ADMIN_USERNAME = "admin";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String ADMIN_DEFAULT_PASS = "admin123";
    @org.jetbrains.annotations.NotNull()
    public static final com.example.attendanceoffline.utils.SettingsManager.Companion Companion = null;
    
    public SettingsManager(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getOfficeStartTime() {
        return null;
    }
    
    public final void setOfficeStartTime(@org.jetbrains.annotations.NotNull()
    java.lang.String value) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getOfficeEndTime() {
        return null;
    }
    
    public final void setOfficeEndTime(@org.jetbrains.annotations.NotNull()
    java.lang.String value) {
    }
    
    public final int getGracePeriodMinutes() {
        return 0;
    }
    
    public final void setGracePeriodMinutes(int value) {
    }
    
    public final float getTaRatePerKm() {
        return 0.0F;
    }
    
    public final void setTaRatePerKm(float value) {
    }
    
    public final float getOtRatePerHour() {
        return 0.0F;
    }
    
    public final void setOtRatePerHour(float value) {
    }
    
    public final double getOfficeLat() {
        return 0.0;
    }
    
    public final void setOfficeLat(double value) {
    }
    
    public final double getOfficeLon() {
        return 0.0;
    }
    
    public final void setOfficeLon(double value) {
    }
    
    public final boolean checkLogin(@org.jetbrains.annotations.NotNull()
    java.lang.String user, @org.jetbrains.annotations.NotNull()
    java.lang.String pass) {
        return false;
    }
    
    public final void setAdminPassword(@org.jetbrains.annotations.NotNull()
    java.lang.String newPass) {
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006"}, d2 = {"Lcom/example/attendanceoffline/utils/SettingsManager$Companion;", "", "()V", "ADMIN_DEFAULT_PASS", "", "ADMIN_USERNAME", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
}