package com.example.attendanceoffline.data;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\nH\u0086@\u00a2\u0006\u0002\u0010\u0013J\u0016\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u000eH\u0086@\u00a2\u0006\u0002\u0010\u0016J\u001a\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b2\u0006\u0010\u0018\u001a\u00020\u0019J\u0016\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\nH\u0086@\u00a2\u0006\u0002\u0010\u0013J\u0016\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u000eH\u0086@\u00a2\u0006\u0002\u0010\u0016J\u0016\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\nH\u0086@\u00a2\u0006\u0002\u0010\u0013J\u0016\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u000eH\u0086@\u00a2\u0006\u0002\u0010\u0016R\u001d\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\t0\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001e"}, d2 = {"Lcom/example/attendanceoffline/data/Repository;", "", "employeeDao", "Lcom/example/attendanceoffline/data/EmployeeDao;", "attendanceDao", "Lcom/example/attendanceoffline/data/AttendanceDao;", "(Lcom/example/attendanceoffline/data/EmployeeDao;Lcom/example/attendanceoffline/data/AttendanceDao;)V", "allAttendance", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/example/attendanceoffline/data/Attendance;", "getAllAttendance", "()Lkotlinx/coroutines/flow/Flow;", "allEmployees", "Lcom/example/attendanceoffline/data/Employee;", "getAllEmployees", "deleteAttendance", "", "attendance", "(Lcom/example/attendanceoffline/data/Attendance;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteEmployee", "employee", "(Lcom/example/attendanceoffline/data/Employee;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAttendanceForDate", "date", "Ljava/util/Date;", "insertAttendance", "insertEmployee", "updateAttendance", "updateEmployee", "app_debug"})
public final class Repository {
    @org.jetbrains.annotations.NotNull()
    private final com.example.attendanceoffline.data.EmployeeDao employeeDao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.example.attendanceoffline.data.AttendanceDao attendanceDao = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.Flow<java.util.List<com.example.attendanceoffline.data.Employee>> allEmployees = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.Flow<java.util.List<com.example.attendanceoffline.data.Attendance>> allAttendance = null;
    
    public Repository(@org.jetbrains.annotations.NotNull()
    com.example.attendanceoffline.data.EmployeeDao employeeDao, @org.jetbrains.annotations.NotNull()
    com.example.attendanceoffline.data.AttendanceDao attendanceDao) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.example.attendanceoffline.data.Employee>> getAllEmployees() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.example.attendanceoffline.data.Attendance>> getAllAttendance() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object insertEmployee(@org.jetbrains.annotations.NotNull()
    com.example.attendanceoffline.data.Employee employee, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object updateEmployee(@org.jetbrains.annotations.NotNull()
    com.example.attendanceoffline.data.Employee employee, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object deleteEmployee(@org.jetbrains.annotations.NotNull()
    com.example.attendanceoffline.data.Employee employee, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object insertAttendance(@org.jetbrains.annotations.NotNull()
    com.example.attendanceoffline.data.Attendance attendance, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object updateAttendance(@org.jetbrains.annotations.NotNull()
    com.example.attendanceoffline.data.Attendance attendance, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object deleteAttendance(@org.jetbrains.annotations.NotNull()
    com.example.attendanceoffline.data.Attendance attendance, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.example.attendanceoffline.data.Attendance>> getAttendanceForDate(@org.jetbrains.annotations.NotNull()
    java.util.Date date) {
        return null;
    }
}