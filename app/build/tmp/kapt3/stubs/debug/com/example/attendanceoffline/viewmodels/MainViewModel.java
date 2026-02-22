package com.example.attendanceoffline.viewmodels;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\bJ\u000e\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\fJ\u001a\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00142\u0006\u0010\u0015\u001a\u00020\u0016J\u000e\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\bJ\u000e\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\fJ\u000e\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\bJ\u000e\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\fR\u001d\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001d\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001b"}, d2 = {"Lcom/example/attendanceoffline/viewmodels/MainViewModel;", "Landroidx/lifecycle/ViewModel;", "repository", "Lcom/example/attendanceoffline/data/Repository;", "(Lcom/example/attendanceoffline/data/Repository;)V", "allAttendance", "Lkotlinx/coroutines/flow/StateFlow;", "", "Lcom/example/attendanceoffline/data/Attendance;", "getAllAttendance", "()Lkotlinx/coroutines/flow/StateFlow;", "allEmployees", "Lcom/example/attendanceoffline/data/Employee;", "getAllEmployees", "deleteAttendance", "Lkotlinx/coroutines/Job;", "attendance", "deleteEmployee", "employee", "getAttendanceForDate", "Lkotlinx/coroutines/flow/Flow;", "date", "Ljava/util/Date;", "insertAttendance", "insertEmployee", "updateAttendance", "updateEmployee", "app_debug"})
public final class MainViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.example.attendanceoffline.data.Repository repository = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<com.example.attendanceoffline.data.Employee>> allEmployees = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<com.example.attendanceoffline.data.Attendance>> allAttendance = null;
    
    public MainViewModel(@org.jetbrains.annotations.NotNull()
    com.example.attendanceoffline.data.Repository repository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<com.example.attendanceoffline.data.Employee>> getAllEmployees() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<com.example.attendanceoffline.data.Attendance>> getAllAttendance() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.Job insertEmployee(@org.jetbrains.annotations.NotNull()
    com.example.attendanceoffline.data.Employee employee) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.Job updateEmployee(@org.jetbrains.annotations.NotNull()
    com.example.attendanceoffline.data.Employee employee) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.Job deleteEmployee(@org.jetbrains.annotations.NotNull()
    com.example.attendanceoffline.data.Employee employee) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.Job insertAttendance(@org.jetbrains.annotations.NotNull()
    com.example.attendanceoffline.data.Attendance attendance) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.Job updateAttendance(@org.jetbrains.annotations.NotNull()
    com.example.attendanceoffline.data.Attendance attendance) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.Job deleteAttendance(@org.jetbrains.annotations.NotNull()
    com.example.attendanceoffline.data.Attendance attendance) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.example.attendanceoffline.data.Attendance>> getAttendanceForDate(@org.jetbrains.annotations.NotNull()
    java.util.Date date) {
        return null;
    }
}