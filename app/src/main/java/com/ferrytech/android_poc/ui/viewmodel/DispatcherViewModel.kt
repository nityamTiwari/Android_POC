package com.ferrytech.android_poc.ui.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ferrytech.android_poc.ui.data.AttendanceUiState
import com.ferrytech.android_poc.ui.model.Attendance
import com.ferrytech.android_poc.ui.repository.FakeAttendanceRepository
import com.ferrytech.android_poc.ui.repository.FakeEmployeeRepository
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.joinAll
import kotlinx.coroutines.launch
import kotlinx.coroutines.supervisorScope
import kotlinx.coroutines.withContext
import kotlin.concurrent.thread
import kotlin.math.log

class DispatcherViewModel: ViewModel() {

    private val TAG : String = "DispatcherPOC"
    private val repository = FakeAttendanceRepository()
    private val _uiState = MutableStateFlow(AttendanceUiState())
    val uiState : StateFlow<AttendanceUiState> = _uiState.asStateFlow()

    fun testDispatcher(){

        viewModelScope.launch {

            Log.d(TAG,
                "Main : ${Thread.currentThread().name}")

            withContext(Dispatchers.IO){
                Log.d(TAG,
                    "IO : ${Thread.currentThread().name}")
                Thread.sleep(3000)
            }

            withContext(Dispatchers.Default){
                Log.d(TAG,
                    "Default : ${Thread.currentThread().name}")
            }

            withContext(Dispatchers.Unconfined){
                Log.d(TAG,
                    "UnConfined : ${Thread.currentThread().name}")
            }
        }
    }

    // withContext switching
    fun testSwitchDispatcher(){

        viewModelScope.launch {
            Log.d(TAG, "Before IO")

            val result = withContext(Dispatchers.IO){
                Log.d(TAG, "Inside IO Before Delay")
                delay(3000)
                Log.d(TAG, "Inside IO After Delay")
                "Attendance Loaded"
            }

            Log.d(TAG, "After IO: $result")
        }
    }

    // withContext Test
    // here we test withContext and parent coroutine work.

    fun getTotalAttendance(){
        viewModelScope.launch {
            Log.d(TAG, "Loading on Main")
            Log.d(TAG, "Inside Coroutine Thread: ${Thread.currentThread().name}")


            val totalWorkingHours = repository.getTotalWorkingHours()

            Log.d(TAG, "Back to Main")

            _uiState.update {
                it.copy(
                    totalWorkingHours =totalWorkingHours
                )
            }
        }
        Log.d(TAG, "OUTSIDE COROUTINE")
    }

    /*
   * ------ Structured Concurrency ------
   * Here, when the IO thread starts,
   * execution continues in the function.
   * The function prints its outside logs,
   * then returns to the main thread.
   * All threads run concurrently according to their assigned work.
   * this all happend cause of delay inside launch side thread
   * but their is no delay then it works sequentially
   */
    fun loadDashboard(){
        //parent-child relation
        viewModelScope.launch {
            Log.d(TAG, "Parent started")
            launch {
                delay(2000)
                Log.d(TAG, "Profile Loaded")
            }
            launch {
                delay(3000)
                Log.d(TAG, "Attendance Loaded")
            }
//            withContext(Dispatchers.IO){
//                Log.d(TAG, "Inside IO thread")
//            }
            launch {
                delay(4000)
                Log.d(TAG, "History Loaded")
            }

            Log.d(TAG, "Parent coroutine body finished")
        }
        Log.d(TAG, "Outside parent thread")
    }

    /* ------- Cancellation and Exception Propagation---------
    *
    *
    *
    * */

    fun testPropagation(){
        viewModelScope.launch {
            launch {
                delay(2000)
                Log.d(TAG, "Child 1 Completed")
            }
            launch {
                delay(3000)
                Log.d(TAG, "Child 2 completed")
            }
            Log.d(TAG, "Inside parent Before delay")

            delay(1000)
            Log.d(TAG, "Inside parent")
            cancel()
        }
        Log.d(TAG, "Outside parent ")
    }

    fun testExceptionPropagation(){
        viewModelScope.launch {
            launch {
                Log.d(TAG, "CHILD 1 COMPLETE")
                throw RuntimeException("Profile API Failed")
            }
            launch {
                Log.d(TAG, "CHILD 2 COMPLETE ")
            }
        }
    }

    fun testSupervisorScope(){
        viewModelScope.launch {
            supervisorScope {
                launch {
//                    delay(2000)
//                    cancel()
                    try {
                        delay(2000)
                        throw RuntimeException("Profile not loaded")
                    }catch (e : Exception){
                        Log.e(TAG, "Child 1 failed: ${e.message}")
                    }
                }
                launch {
                    delay(3000)
                    Log.d(TAG, "CHILD 2 COMPLETE")
                }
            }
        }
    }

    fun testChildCoroutineScope(){
        viewModelScope.launch {
            coroutineScope {
                launch {
                    delay(2000)
//                    cancel(
                    throw RuntimeException("Profile not loaded")
                }
                launch {
                    delay(3000)
                    Log.d(TAG, "CHILD 2 COMPLETE")
                }
            }
        }
    }

    /* --- Exception Handler ---
    *    handle coroutine exception and after exception
    *    use supervisor-scope so other child can-not failed by
    *    throwing a exception with one child
    *
    * */
    /* --- POC OverView ---
    * exception handler.
    * structured concurrency,
    * parent child relation,
    * supervisor-scope,
    * coroutine Exception handler
    *
    * */
    fun testExceptionHandler(){
        val exceptionHandler = CoroutineExceptionHandler {_, exception ->
            Log.e(TAG, "Coroutine failed: ${exception.message}")
        }

        viewModelScope.launch(exceptionHandler) {
           supervisorScope {
               launch {
                   delay(2000)
                   throw RuntimeException("Something Went Wrong")
               }
               launch {
//                   delay(1000)
                   Log.d(TAG, "Child 2 started on ${Thread.currentThread().name}")
               }
           }
        }
    }

    /* ---Run Child On Different Scope---
    *     Thread Scheduling - means which ready thread gets
    *                         CPU Time, CPU core, for how long
    *     Race Condition - when two thread try to access and change the
    *                      same state(data) without synchronization.
    * */
    fun runTwoChildren(){
        viewModelScope.launch {
            launch(Dispatchers.IO) {
                Log.d(TAG, "Child 1 (IO) started on \${Thread.currentThread().name}")
                delay(2000)
                Log.d(TAG, "Child 1 (IO) finished")
            }

            launch {
                Log.d(TAG, "Child 2 (Main) started on ${Thread.currentThread().name}")
                delay(1000)
                Log.d(TAG, "Child 2 (Main) finished")
            }
            Log.d(TAG, "Parent reached end of block")
        }
    }

    /* --- TEST RACE CONDITION HERE ---
    *
    * */
    fun testRaceCondition(){
        var counter =0

        viewModelScope.launch {
            val job1 = launch(Dispatchers.IO) {
                repeat(10_000){ counter++}
            }
            val job2 = launch(Dispatchers.IO) {
                repeat(10_000){ counter++ }
            }

            joinAll(job1, job2 )
            Log.d(TAG, "Expected: 20000, Actual: $counter")
        }
    }



}