package com.example.attendanceoffline.utils;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004J\u0016\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u0016\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0011J\u0010\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0004H\u0002J\u001e\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0018\u00a8\u0006\u0019"}, d2 = {"Lcom/example/attendanceoffline/utils/AttendanceLogic;", "", "()V", "calculateDistance", "", "lat1", "lon1", "lat2", "lon2", "calculateOT", "checkOutTime", "", "officeEndTimeStr", "", "calculateTA", "distanceKm", "rate", "", "deg2rad", "deg", "determineStatus", "checkInTime", "officeStartTimeStr", "gracePeriodMin", "", "app_debug"})
public final class AttendanceLogic {
    @org.jetbrains.annotations.NotNull()
    public static final com.example.attendanceoffline.utils.AttendanceLogic INSTANCE = null;
    
    private AttendanceLogic() {
        super();
    }
    
    public final double calculateDistance(double lat1, double lon1, double lat2, double lon2) {
        return 0.0;
    }
    
    private final double deg2rad(double deg) {
        return 0.0;
    }
    
    public final double calculateTA(double distanceKm, float rate) {
        return 0.0;
    }
    
    public final double calculateOT(long checkOutTime, @org.jetbrains.annotations.NotNull()
    java.lang.String officeEndTimeStr) {
        return 0.0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String determineStatus(long checkInTime, @org.jetbrains.annotations.NotNull()
    java.lang.String officeStartTimeStr, int gracePeriodMin) {
        return null;
    }
}